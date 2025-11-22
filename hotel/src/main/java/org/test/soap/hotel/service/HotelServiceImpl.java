package org.test.soap.hotel.service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.test.soap.common.classes.getter.PartnerHotelDetailsRecord;
import org.test.soap.common.classes.getter.HotelReservationSnapshot;
import org.test.soap.common.classes.offre.HotelOfferSearchRequest;
import org.test.soap.common.classes.offre.HotelOfferSearchResult;
import org.test.soap.common.classes.reservation.HotelPreReservationRequest;
import org.test.soap.common.classes.reservation.HotelReservationCommand;
import org.test.soap.common.classes.reservation.HotelPreReservationQuote;
import org.test.soap.common.classes.update.HotelReservationUpdateInquiry;
import org.test.soap.common.classes.update.HotelReservationUpdateCommand;
import org.test.soap.common.classes.update.HotelReservationUpdateQuote;
import org.test.soap.common.exceptions.PartnerAuthenticationException;
import org.test.soap.common.exceptions.RoomAvailabilityException;
import org.test.soap.common.exceptions.InvalidStayPeriodException;
import org.test.soap.common.exceptions.ReservationOperationException;
import org.test.soap.common.interfaces.PartnerHotelSoapService;
import org.test.soap.common.utils.StayPeriodValidator;
import org.test.soap.common.utils.StayPeriodValidator.DatesValide;
import org.test.soap.hotel.model.AgencePartenaire;
import org.test.soap.hotel.model.Chambre;
import org.test.soap.hotel.model.PreReservation;
import org.test.soap.hotel.model.Reservation;
import org.test.soap.hotel.model.StatutPreReservation;
import org.test.soap.hotel.repository.AgencePartenaireRepository;
import org.test.soap.hotel.repository.ChambreRepository;
import org.test.soap.hotel.repository.PreReservationRepository;
import org.test.soap.hotel.repository.ReservationRepository;
import org.test.soap.hotel.service.ReductionService.PrixAvecReduction;
import javax.jws.WebService;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@WebService(endpointInterface = "org.test.soap.common.interfaces.PartnerHotelSoapService")
public class HotelServiceImpl implements PartnerHotelSoapService {

    private final Logger logger = LoggerFactory.getLogger(HotelServiceImpl.class);
    private final AgencePartenaireRepository agencePartenaireRepository;
    private final ChambreRepository chambreRepository;
    private final PreReservationRepository preReservationRepository;
    private final ReservationRepository reservationRepository;
    private final ReductionService reductionService;
    private final Hotel currentHotel;

    @Autowired
    public HotelServiceImpl(AgencePartenaireRepository agencePartenaireRepository,
                            ChambreRepository chambreRepository,
                            PreReservationRepository preReservationRepository,
                            ReservationRepository reservationRepository,
                            ReductionService reductionService,
                            Hotel currentHotel) {
        this.agencePartenaireRepository = agencePartenaireRepository;
        this.chambreRepository = chambreRepository;
        this.preReservationRepository = preReservationRepository;
        this.reservationRepository = reservationRepository;
        this.reductionService = reductionService;
        this.currentHotel = currentHotel;
    }

    @Override
    public PartnerHotelDetailsRecord retrievePartnerHotelInfo(String nomAgence, String motDePasse) throws PartnerAuthenticationException {
        AgencePartenaire partenaire = agencePartenaireRepository.findAuthorized(nomAgence, motDePasse)
                .orElseThrow(() -> new PartnerAuthenticationException("Identifiants d'authentification invalides pour l'agence partenaire"));

        return new PartnerHotelDetailsRecord(currentHotel.getNom(), currentHotel.getVille(), currentHotel.getMarque(),
                currentHotel.getPays(), currentHotel.getAdresse(), currentHotel.getCoordonneesGps(),
                currentHotel.getEtoile(), partenaire.getToken());
    }

    @Override
    public List<HotelOfferSearchResult> searchAvailableRooms(HotelOfferSearchRequest demandeOffre) throws InvalidStayPeriodException, PartnerAuthenticationException {
        DatesValide periode = parseDates(demandeOffre.getDateDebut(), demandeOffre.getDateFin());
        return chambreRepository.findAvailableChambres(periode.getDateDebut(), periode.getDateFin(),
                        demandeOffre.getPrixMin(), demandeOffre.getPrixMax(), demandeOffre.getNbrPersonnes())
                .stream()
                .map(chambre -> toOffre(chambre, periode.getNombreNuits(), demandeOffre.getToken()))
                .collect(Collectors.toList());
    }

    @Override
    public HotelPreReservationQuote createReservationQuote(HotelPreReservationRequest reservation)
            throws InvalidStayPeriodException, PartnerAuthenticationException, RoomAvailabilityException {
        DatesValide periode = parseDates(reservation.getDateDebut(), reservation.getDateFin());
        Chambre chambre = chambreRepository.findAvailable(reservation.getChambreId(), periode.getDateDebut(),
                        periode.getDateFin(), reservation.getNbrPersonnes())
                .orElseThrow(() -> new RoomAvailabilityException("Chambre non disponible pour la période demandée ou identifiant invalide"));

        PrixAvecReduction prix = reductionService.calculerPrix(reservation.getToken(),
                chambre.getPrixParNuit() * periode.getNombreNuits());

        PreReservation preReservation = new PreReservation(UUID.randomUUID().toString(), chambre,
                periode.getDateDebut(), periode.getDateFin(), periode.getNombreNuits(), reservation.getNbrPersonnes(),
                prix.getPrixBase(), prix.getPrixAvecReduction(), prix.getPourcentageReduction());

        preReservationRepository.save(preReservation);
        return new HotelPreReservationQuote(preReservation.getId(), prix.getPrixAvecReduction());
    }

    @Override
    public String confirmReservation(HotelReservationCommand demande)
            throws InvalidStayPeriodException, PartnerAuthenticationException, RoomAvailabilityException, ReservationOperationException {
        PreReservation preReservation = preReservationRepository.findById(demande.getReservationId())
                .orElseThrow(() -> new ReservationOperationException("Devis de réservation expiré ou identifiant invalide"));

        if (preReservation.getStatut() != StatutPreReservation.EN_ATTENTE) {
            throw new ReservationOperationException("Cette réservation a déjà été confirmée ou annulée");
        }

        Reservation reservation = new Reservation(preReservation.getId(), preReservation.getChambre(),
                demande.getNomAgence(), demande.getNom(), demande.getPrenom(), demande.getNumeroTelephone(),
                demande.getTokenPaiement(), preReservation.getDateDebut(), preReservation.getDateFin(),
                preReservation.getNombreNuits(), preReservation.getNbrPersonnes(), preReservation.getPrixBase(),
                preReservation.getPrixFinal(), preReservation.getPourcentageReduction());

        reservationRepository.save(reservation);
        preReservation.confirmer();
        preReservationRepository.save(preReservation);
        return reservation.getId();
    }

    @Override
    public List<HotelReservationSnapshot> findReservationsByGuest(String nom, String prenom) {
        return reservationRepository.getReservations(nom, prenom).stream()
                .map(this::toDetails)
                .collect(Collectors.toList());
    }

    @Override
    public HotelReservationSnapshot findReservationById(String reservationId) throws ReservationOperationException {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ReservationOperationException("Aucune réservation trouvée avec cet identifiant"));
        return toDetails(reservation);
    }

    @Override
    public HotelReservationUpdateQuote checkReservationModification(HotelReservationUpdateInquiry demande)
            throws InvalidStayPeriodException, PartnerAuthenticationException, RoomAvailabilityException, ReservationOperationException {
        DatesValide periode = parseDates(demande.getDateDebut(), demande.getDateFin());
        Reservation reservation = reservationRepository.findReservation(demande.getReservationId(), demande.getNom(), demande.getPrenom())
                .orElseThrow(() -> new ReservationOperationException("Réservation introuvable ou non associée à ce client"));

        chambreRepository.findAvailableForUpdate(demande.getReservationId(), reservation.getChambre().getId(),
                        periode.getDateDebut(), periode.getDateFin(), demande.getNbrPersonnes())
                .orElseThrow(() -> new RoomAvailabilityException("Chambre non disponible pour les nouvelles dates sélectionnées"));

        PrixAvecReduction prix = reductionService.calculerPrix(demande.getToken(),
                reservation.getChambre().getPrixParNuit() * periode.getNombreNuits());
        float difference = prix.getPrixAvecReduction() - reservation.getPrixFinal();
        return new HotelReservationUpdateQuote(prix.getPrixAvecReduction(), difference);
    }

    @Override
    public void applyReservationModification(HotelReservationUpdateCommand demande)
            throws InvalidStayPeriodException, PartnerAuthenticationException, RoomAvailabilityException, ReservationOperationException {
        HotelReservationUpdateInquiry verification = new HotelReservationUpdateInquiry(demande.getReservationId(), demande.getNom(),
                demande.getPrenom(), demande.getDateDebut(), demande.getDateFin(), demande.getNbrPersonnes(),
                demande.getToken());

        HotelReservationUpdateQuote devis = checkReservationModification(verification);
        Reservation reservation = reservationRepository.findReservation(demande.getReservationId(), demande.getNom(), demande.getPrenom())
                .orElseThrow(() -> new ReservationOperationException("Réservation introuvable"));

        DatesValide periode = parseDates(demande.getDateDebut(), demande.getDateFin());
        reservation.applyUpdate(periode.getDateDebut(), periode.getDateFin(), periode.getNombreNuits(),
                demande.getNbrPersonnes(), devis.getNouveauPrix(), demande.getTokenPaiement());
        reservationRepository.save(reservation);
    }

    @Override
    public String cancelReservation(String reservationId, String nom, String prenom) throws ReservationOperationException {
        Reservation reservation = reservationRepository.findReservation(reservationId, nom, prenom)
                .orElseThrow(() -> new ReservationOperationException("Réservation introuvable ou non associée à ce client"));
        reservationRepository.deleteById(reservationId);
        return reservation.getTokenPaiement();
    }

    private DatesValide parseDates(String debut, String fin) throws InvalidStayPeriodException {
        return StayPeriodValidator.validerDates(debut, fin);
    }

    private HotelOfferSearchResult toOffre(Chambre chambre, int nombreNuits, String token) {
        try {
            PrixAvecReduction prix = reductionService.calculerPrix(token, chambre.getPrixParNuit() * nombreNuits);
            return new HotelOfferSearchResult(chambre.getId(), chambre.getNumero(), chambre.getNombreLits(),
                    chambre.getSuperficie(), chambre.isTerrasse(), prix.getPrixBase(), prix.getPrixAvecReduction(),
                    prix.getPourcentageReduction(), chambre.getImageUrl());
        } catch (PartnerAuthenticationException e) {
            logger.warn("Échec d'authentification de l'agence partenaire : {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    private HotelReservationSnapshot toDetails(Reservation reservation) {
        Chambre chambre = reservation.getChambre();
        return new HotelReservationSnapshot(reservation.getId(), reservation.getNomAgence(), reservation.getNom(),
                reservation.getPrenom(), chambre.getNumero(), chambre.getSuperficie(), chambre.isTerrasse(),
                reservation.getNbrPersonnes(), chambre.getNombreLits(), reservation.getNombreNuits(),
                reservation.getDateDebut().toString(), reservation.getDateFin().toString(), reservation.getPrixBase(),
                reservation.getPrixFinal(), reservation.getPourcentageReduction(), chambre.getImageUrl());
    }
}
