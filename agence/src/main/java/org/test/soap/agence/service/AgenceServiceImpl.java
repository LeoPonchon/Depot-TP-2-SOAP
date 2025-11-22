package org.test.soap.agence.service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.test.soap.agence.component.HotelPartenaireStubs;
import org.test.soap.agence.exceptions.*;
import org.test.soap.agence.model.dto.in.DemandeOffre;
import org.test.soap.agence.model.dto.in.DemandePreUpdate;
import org.test.soap.agence.model.dto.in.DemandeReservation;
import org.test.soap.agence.model.dto.in.DemandeUpdate;
import org.test.soap.agence.model.dto.out.DetailsReservation;
import org.test.soap.agence.model.dto.out.Offre;
import org.test.soap.agence.model.dto.out.ReponsePreUpdate;
import org.test.soap.agence.model.entity.Client;
import org.test.soap.agence.model.entity.HotelPartenaire;
import org.test.soap.agence.model.entity.OffreClient;
import org.test.soap.agence.model.entity.ReservationClient;
import org.test.soap.agence.repository.ClientRepository;
import org.test.soap.agence.repository.HotelPartenaireRepository;
import org.test.soap.agence.repository.OffreClientRepository;
import org.test.soap.agence.repository.ReservationClientRepository;
import org.test.soap.common.classes.getter.HotelReservationSnapshot;
import org.test.soap.common.classes.offre.HotelOfferSearchRequest;
import org.test.soap.common.classes.offre.HotelOfferSearchResult;
import org.test.soap.common.classes.reservation.HotelPreReservationRequest;
import org.test.soap.common.classes.reservation.HotelPreReservationQuote;
import org.test.soap.common.classes.reservation.HotelReservationCommand;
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
import javax.jws.WebService;
import java.util.ArrayList;
import java.util.List;

@org.springframework.stereotype.Service
@WebService(endpointInterface = "org.test.soap.agence.service.AgenceService")
public class AgenceServiceImpl implements AgenceService {

    private final Logger logger = LoggerFactory.getLogger(AgenceServiceImpl.class);
    private final Agence agence;
    private final HotelPartenaireStubs hotelStubs;
    private final ClientRepository clientRepository;
    private final HotelPartenaireRepository hotelPartenaireRepository;
    private final OffreClientRepository offreClientRepository;
    private final ReservationClientRepository reservationClientRepository;
    private final ServicePaiement servicePaiement;

    @Autowired
    public AgenceServiceImpl(Agence agence,
                             HotelPartenaireStubs hotelStubs,
                             ClientRepository clientRepository,
                             HotelPartenaireRepository hotelPartenaireRepository,
                             OffreClientRepository offreClientRepository,
                             ReservationClientRepository reservationClientRepository,
                             ServicePaiement servicePaiement) {
        this.agence = agence;
        this.hotelStubs = hotelStubs;
        this.clientRepository = clientRepository;
        this.hotelPartenaireRepository = hotelPartenaireRepository;
        this.offreClientRepository = offreClientRepository;
        this.reservationClientRepository = reservationClientRepository;
        this.servicePaiement = servicePaiement;
    }

    @Override
    public List<Offre> searchAvailableOffers(DemandeOffre demandeOffre) throws ParametreException, InvalidStayPeriodException, PrixException {
        Validator.demandeOffre(demandeOffre);
        DatesValide periode = StayPeriodValidator.validerDates(demandeOffre.getDateDebut(), demandeOffre.getDateFin());

        HotelOfferSearchRequest payload = new HotelOfferSearchRequest(
                demandeOffre.getDateDebut(),
                demandeOffre.getDateFin(),
                demandeOffre.getPrixMin(),
                demandeOffre.getPrixMax(),
                demandeOffre.getNbrPersonnes()
        );

        return hotelPartenaireRepository
                .findEligibleHotels(demandeOffre.getNomVille(), demandeOffre.getEtoileMin())
                .stream()
                .flatMap(partner -> fetchOffres(partner, payload, demandeOffre, periode).stream())
                .toList();
    }

    @Override
    public String bookRoom(DemandeReservation reservation) throws ParametreException, InvalidStayPeriodException, PartnerAuthenticationException, OffreException, RoomAvailabilityException, ReservationOperationException, PaiementException {
        Validator.demandeReservation(reservation);

        OffreClient offre = offreClientRepository.findById(reservation.getOffreId())
                .orElseThrow(() -> new OffreException("Offre expirée ou identifiant invalide"));

        HotelPartenaire partenaire = offre.getHotelPartenaire();
        PartnerHotelSoapService hotelStub = hotelStubs.getStub(partenaire.getUrl());
        HotelPreReservationRequest preReservationPayload = new HotelPreReservationRequest(
                offre.getDateDebut(),
                offre.getDateFin(),
                offre.getNombrePersonnes(),
                offre.getChambreId(),
                partenaire.getToken());

        HotelPreReservationQuote preReservation;
        try {
            preReservation = hotelStub.createReservationQuote(preReservationPayload);
        } catch (Exception e) {
            throw new RoomAvailabilityException(e.getMessage());
        }

        Client client = clientRepository.findOptionalByNomPrenom(reservation.getNom(), reservation.getPrenom())
                .orElseGet(() -> clientRepository.save(Client.create(reservation.getNom(), reservation.getPrenom(), reservation.getNumeroTelephone())));

        String token = servicePaiement.initierPaiement(reservation.getCarteCredit(), preReservation.getPrixFinal());

        HotelReservationCommand confirmationPayload = new HotelReservationCommand(
                preReservation.getPreReservationId(),
                agence.getNom(),
                reservation.getNom(),
                reservation.getPrenom(),
                reservation.getNumeroTelephone(),
                token);

        String reservationId;
        try {
            reservationId = hotelStub.confirmReservation(confirmationPayload);
        } catch (Exception e) {
            servicePaiement.annulerPaiement(token);
            throw new ReservationOperationException(e.getMessage());
        }

        if (reservationId == null) {
            servicePaiement.annulerPaiement(token);
            throw new ReservationOperationException("Échec de la confirmation de réservation côté hôtel");
        }

        reservationClientRepository.save(ReservationClient.create(reservationId, partenaire, client, token));
        offreClientRepository.deleteById(offre.getId());
        return reservationId;
    }

    @Override
    public List<DetailsReservation> findReservationsByGuest(String nom, String prenom) throws ParametreException, ClientException {
        Validator.identite(nom, prenom);
        ensureClientExists(nom, prenom);

        return hotelPartenaireRepository.findAll()
                .stream()
                .flatMap(partner -> loadReservations(partner, nom, prenom).stream())
                .toList();
    }

    @Override
    public DetailsReservation findReservationById(String reservationId) throws ParametreException, ReservationOperationException {
        Validator.reservationId(reservationId);
        ReservationClient reservationClient = reservationClientRepository.findById(reservationId)
                .orElseThrow(() -> new ReservationOperationException("Aucune réservation trouvée avec cet identifiant"));

        HotelPartenaire partenaire = reservationClient.getHotel();
        try {
            HotelReservationSnapshot hotelDetails = hotelStubs.getStub(partenaire.getUrl()).findReservationById(reservationId);
            if (hotelDetails == null) {
                throw new ReservationOperationException("Aucune réservation trouvée avec cet identifiant");
            }
            return toReservationDetails(partenaire, hotelDetails);
        } catch (Exception e) {
            throw new ReservationOperationException(e.getMessage());
        }
    }

    @Override
    public ReponsePreUpdate checkReservationModification(DemandePreUpdate demandeUpdate) throws ParametreException, InvalidStayPeriodException, ClientException, PartnerAuthenticationException, RoomAvailabilityException, ReservationOperationException {
        Validator.demandePreUpdate(demandeUpdate);
        StayPeriodValidator.validerDates(demandeUpdate.getDateDebut(), demandeUpdate.getDateFin());
        ensureClientExists(demandeUpdate.getNom(), demandeUpdate.getPrenom());

        ReservationClient reservationClient = reservationClientRepository.findById(demandeUpdate.getReservationId())
                .orElseThrow(() -> new ReservationOperationException("Aucune réservation trouvée avec cet identifiant"));

        // Vérifier que le nom et prénom correspondent au client de la réservation
        Client client = reservationClient.getClient();
        if (!client.getNom().equalsIgnoreCase(demandeUpdate.getNom()) || !client.getPrenom().equalsIgnoreCase(demandeUpdate.getPrenom())) {
            throw new ReservationOperationException("Le nom et prénom ne correspondent pas à cette réservation");
        }

        HotelReservationUpdateInquiry payload = new HotelReservationUpdateInquiry(
                demandeUpdate.getReservationId(),
                demandeUpdate.getNom(),
                demandeUpdate.getPrenom(),
                demandeUpdate.getDateDebut(),
                demandeUpdate.getDateFin(),
                demandeUpdate.getNbrPersonnes(),
                reservationClient.getHotel().getToken());

        try {
            HotelReservationUpdateQuote response = hotelStubs.getStub(reservationClient.getHotel().getUrl()).checkReservationModification(payload);
            return ReponsePreUpdate.of(response.getNouveauPrix(), response.getDifference());
        } catch (Exception e) {
            throw new ReservationOperationException(e.getMessage());
        }
    }

    @Override
    public void applyReservationModification(DemandeUpdate demandeUpdate) throws ParametreException, InvalidStayPeriodException, ClientException, PartnerAuthenticationException, RoomAvailabilityException, ReservationOperationException, PaiementException {
        Validator.demandeUpdate(demandeUpdate);

        ReponsePreUpdate devis = checkReservationModification(
                DemandePreUpdate.nouvelleDemande()
                        .withReservation(demandeUpdate.getReservationId())
                        .withIdentite(demandeUpdate.getNom(), demandeUpdate.getPrenom())
                        .withPeriode(demandeUpdate.getDateDebut(), demandeUpdate.getDateFin())
                        .withPersonnes(demandeUpdate.getNbrPersonnes())
        );

        ReservationClient reservationClient = reservationClientRepository.findById(demandeUpdate.getReservationId())
                .orElseThrow(() -> new ReservationOperationException("Aucune réservation trouvée avec cet identifiant"));

        // Vérifier que le nom et prénom correspondent au client de la réservation
        Client client = reservationClient.getClient();
        if (!client.getNom().equalsIgnoreCase(demandeUpdate.getNom()) || !client.getPrenom().equalsIgnoreCase(demandeUpdate.getPrenom())) {
            throw new ReservationOperationException("Le nom et prénom ne correspondent pas à cette réservation");
        }

        String originalToken = reservationClient.getToken();
        String nouveauToken = originalToken;

        if (devis.isSuppletif()) {
            nouveauToken = servicePaiement.payerSupplement(originalToken, devis.getDifference(), demandeUpdate.getCarteCredit());
        }

        HotelReservationUpdateCommand payload = new HotelReservationUpdateCommand(
                demandeUpdate.getReservationId(),
                demandeUpdate.getNom(),
                demandeUpdate.getPrenom(),
                demandeUpdate.getDateDebut(),
                demandeUpdate.getDateFin(),
                demandeUpdate.getNbrPersonnes(),
                nouveauToken,
                reservationClient.getHotel().getToken());

        try {
            hotelStubs.getStub(reservationClient.getHotel().getUrl()).applyReservationModification(payload);
        } catch (Exception e) {
            if (devis.isSuppletif()) {
                servicePaiement.annulerPaiement(nouveauToken);
            }
            throw new ReservationOperationException("Échec de l'application de la modification (refus de l'hôtel) : " + e.getMessage());
        }

        if (!devis.isSuppletif() && devis.getDifference() < 0) {
            servicePaiement.rembourser(originalToken, Math.abs(devis.getDifference()));
        }

        reservationClient.setToken(nouveauToken);
        reservationClientRepository.save(reservationClient);
    }

    @Override
    public void cancelReservation(String reservationId, String nom, String prenom) throws ParametreException, ClientException, ReservationOperationException {
        Validator.reservationId(reservationId);
        Validator.identite(nom, prenom);
        ensureClientExists(nom, prenom);

        ReservationClient reservationClient = reservationClientRepository.findById(reservationId)
                .orElseThrow(() -> new ReservationOperationException("Aucune réservation trouvée avec cet identifiant"));

        // Vérifier que le nom et prénom correspondent au client de la réservation
        Client client = reservationClient.getClient();
        if (!client.getNom().equalsIgnoreCase(nom) || !client.getPrenom().equalsIgnoreCase(prenom)) {
            throw new ReservationOperationException("Le nom et prénom ne correspondent pas à cette réservation");
        }

        try {
            String token = hotelStubs.getStub(reservationClient.getHotel().getUrl())
                    .cancelReservation(reservationId, nom, prenom);
            reservationClientRepository.deleteById(reservationId);
            servicePaiement.annulerPaiement(token);
        } catch (Exception e) {
            throw new ReservationOperationException(e.getMessage());
        }
    }

    private List<Offre> fetchOffres(HotelPartenaire partenaire,
                           HotelOfferSearchRequest payload,
                                    DemandeOffre demandeOffre,
                                    DatesValide periode) {
        try {
            payload.setToken(partenaire.getToken());
            PartnerHotelSoapService stub = hotelStubs.getStub(partenaire.getUrl());
            List<HotelOfferSearchResult> offresHotel = stub.searchAvailableRooms(payload);

            List<Offre> offres = new ArrayList<>();
            for (HotelOfferSearchResult hotelResponse : offresHotel) {
                OffreClient offreClient = offreClientRepository.save(
                        OffreClient.create(partenaire,
                                demandeOffre.getDateDebut(),
                                demandeOffre.getDateFin(),
                                periode.getNombreNuits(),
                                hotelResponse.getNombreLitsProposes(),
                                demandeOffre.getNbrPersonnes(),
                                hotelResponse.getPrixBase(),
                                hotelResponse.getPrixFinal(),
                                hotelResponse.getPourcentageReduction(),
                                hotelResponse.getIdChambre()));

                offres.add(mapToDto(partenaire, demandeOffre, hotelResponse, periode.getNombreNuits(), offreClient.getId()));
            }
            return offres;
        } catch (Exception e) {
            logger.warn("Échec de communication avec l'hôtel partenaire '{}' : {}", partenaire.getNom(), e.getMessage());
            return List.of();
        }
    }

    private Offre mapToDto(HotelPartenaire partenaire,
                           DemandeOffre demandeOffre,
                           HotelOfferSearchResult hotelResponse,
                           int nombreNuits,
                           String offreId) {
        return Offre.nouvelleOffre()
                .identifiant(offreId)
                .descriptionAgence(agence.getNom())
                .descriptionHotel(partenaire.getNom(), partenaire.getAdresse(), partenaire.getVille(), partenaire.getPays(), partenaire.getCoordonneesGps(), partenaire.getEtoile())
                .descriptionChambre(hotelResponse.getNumero(), hotelResponse.getNombreLitsProposes(), hotelResponse.getSuperficie(), hotelResponse.isTerrasse())
                .descriptionSejour(demandeOffre.getDateDebut(), demandeOffre.getDateFin(), nombreNuits, demandeOffre.getNbrPersonnes())
                .tarification(hotelResponse.getPrixBase(), hotelResponse.getPrixFinal(), hotelResponse.getPourcentageReduction(), hotelResponse.getImageUrl());
    }

    private DetailsReservation toReservationDetails(HotelPartenaire partenaire, HotelReservationSnapshot hotelDetails) {
        // Toujours utiliser le nom de l'agence courante pour les réservations récupérées par cette agence
        return DetailsReservation.builder()
                .identifiants(hotelDetails.getId(), agence.getNom())
                .client(hotelDetails.getNom(), hotelDetails.getPrenom())
                .hotel(partenaire.getNom(), partenaire.getAdresse(), partenaire.getVille(), partenaire.getPays(), partenaire.getCoordonneesGps(), partenaire.getEtoile())
                .chambre(hotelDetails.getNumeroChambre(), hotelDetails.getNbrPersonnes(), hotelDetails.getNombreLits(), hotelDetails.getSuperficie(), hotelDetails.isTerrasse())
                .sejour(hotelDetails.getDateDebut(), hotelDetails.getDateFin(), hotelDetails.getNombreNuits())
                .prix(hotelDetails.getPrixBase(), hotelDetails.getPrixFinal(), hotelDetails.getPourcentageReduction(), hotelDetails.getImageUrl());
    }

    private void ensureClientExists(String nom, String prenom) throws ClientException {
        if (!clientRepository.findOptionalByNomPrenom(nom, prenom).isPresent()) {
            throw new ClientException("Le client n'existe pas");
        }
    }

    private List<DetailsReservation> loadReservations(HotelPartenaire partenaire, String nom, String prenom) {
        try {
            List<HotelReservationSnapshot> hotelReservations = hotelStubs.getStub(partenaire.getUrl()).findReservationsByGuest(nom, prenom);
            List<DetailsReservation> result = new ArrayList<>();
            for (HotelReservationSnapshot reservationHotel : hotelReservations) {
                result.add(toReservationDetails(partenaire, reservationHotel));
            }
            return result;
        } catch (Exception e) {
            logger.warn("Échec de communication avec l'hôtel partenaire '{}' : {}", partenaire.getNom(), e.getMessage());
            return List.of();
        }
    }

    private static final class Validator {
        private Validator() {}

        static void demandeOffre(DemandeOffre demande) throws ParametreException, PrixException {
            if (demande == null || isBlank(demande.getNomVille()) || demande.getPrixMin() < 0 || demande.getPrixMax() < 0
                    || demande.getEtoileMin() < 1 || demande.getNbrPersonnes() < 1) {
                throw new ParametreException("Erreur dans les paramètres");
            }
            if (demande.getPrixMin() > demande.getPrixMax()) {
                throw new PrixException("Le prix minimum ne peut pas être supérieur au prix maximum");
            }
        }

        static void demandeReservation(DemandeReservation reservation) throws ParametreException {
            if (reservation == null
                    || isBlank(reservation.getNom())
                    || isBlank(reservation.getPrenom())
                    || !isPhone(reservation.getNumeroTelephone())
                    || reservation.getCarteCredit() == null
                    || isBlank(reservation.getOffreId())
                    || reservation.getOffreId().length() != 36) {
                throw new ParametreException("Erreur dans les paramètres");
            }
        }

        static void identite(String nom, String prenom) throws ParametreException {
            if (isBlank(nom) || isBlank(prenom)) {
                throw new ParametreException("Erreur dans les paramètres");
            }
        }

        static void reservationId(String reservationId) throws ParametreException {
            if (isBlank(reservationId) || reservationId.length() != 36) {
                throw new ParametreException("Erreur dans les paramètres");
            }
        }

        static void demandePreUpdate(DemandePreUpdate demande) throws ParametreException {
            if (demande == null
                    || isBlank(demande.getReservationId())
                    || demande.getReservationId().length() != 36
                    || isBlank(demande.getNom())
                    || isBlank(demande.getPrenom())
                    || demande.getNbrPersonnes() < 1) {
                throw new ParametreException("Erreur dans les paramètres");
            }
        }

        static void demandeUpdate(DemandeUpdate demande) throws ParametreException {
            if (demande == null
                    || isBlank(demande.getReservationId())
                    || demande.getReservationId().length() != 36
                    || isBlank(demande.getNom())
                    || isBlank(demande.getPrenom())
                    || demande.getNbrPersonnes() < 1) {
                throw new ParametreException("Erreur dans les paramètres");
            }
        }

        private static boolean isBlank(String value) {
            return value == null || value.trim().isEmpty();
        }

        private static boolean isPhone(String value) {
            return value != null && value.matches("\\d{10}");
        }
    }
}