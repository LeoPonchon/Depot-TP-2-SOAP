package org.test.soap.client.service;
import org.springframework.stereotype.Service;
import org.test.soap.client.generated.*;
import org.test.soap.client.service.ClientPortalService.AgencyCall;
import java.util.Collections;
import java.util.List;

@Service
public class ClientPortalService {

    private final ListeAgencesStub listeAgencesStub;

    public ClientPortalService(ListeAgencesStub listeAgencesStub) {
        this.listeAgencesStub = listeAgencesStub;
    }

    public List<String> availableAgencies() {
        return listeAgencesStub.getAgences();
    }

    public DemandeOffre nouvelleDemandeOffre() {
        DemandeOffre demande = new DemandeOffre();
        demande.setNbrPersonnes(1);
        demande.setPrixMin(0f);
        demande.setPrixMax(9999f);
        demande.setEtoileMin(1);
        return demande;
    }

    public DemandeReservation nouvelleDemandeReservation(String offreId) {
        DemandeReservation demande = new DemandeReservation();
        demande.setOffreId(offreId);
        demande.setCarteCredit(new CarteCredit());
        return demande;
    }

    public DemandePreUpdate initPreUpdateFrom(DetailsReservation reservation) {
        DemandePreUpdate demande = new DemandePreUpdate();
        demande.setReservationId(reservation.getId());
        demande.setDateDebut(reservation.getDateDebut());
        demande.setDateFin(reservation.getDateFin());
        demande.setNbrPersonnes(reservation.getNbrPersonnes());
        demande.setNom(reservation.getNom());
        demande.setPrenom(reservation.getPrenom());
        return demande;
    }

    public List<Offre> rechercherOffres(String agencyName, DemandeOffre demande) {
        return call(agencyName, service -> service.searchAvailableOffers(demande), "Erreur lors de la recherche d'offres disponibles");
    }

    public String reserver(String agencyName, DemandeReservation demande) {
        return call(agencyName, service -> service.bookRoom(demande), "Erreur lors de la réservation de chambre");
    }

    public List<DetailsReservation> rechercherReservations(String agencyName, String nom, String prenom) {
        return call(agencyName, service -> service.findReservationsByGuest(nom, prenom), "Erreur lors de la recherche des réservations par client");
    }

    public List<DetailsReservation> rechercherReservationParId(String agencyName, String reservationId) {
        DetailsReservation reservation = call(agencyName, service -> service.findReservationById(reservationId), "Erreur lors de la récupération de la réservation par identifiant");
        if (reservation == null) {
            return Collections.emptyList();
        }
        return Collections.singletonList(reservation);
    }

    public ReponsePreUpdate verifierUpdate(String agencyName, DemandePreUpdate demande) {
        return call(agencyName, service -> service.checkReservationModification(demande), "Impossible de vérifier la modification de réservation");
    }

    public void confirmerUpdate(String agencyName, DemandeUpdate demande) {
        call(agencyName, service -> {
            service.applyReservationModification(demande);
            return null;
        }, "Échec de l'application de la modification de réservation");
    }

    public void annulerReservation(String agencyName, String id, String nom, String prenom) {
        call(agencyName, service -> {
            service.cancelReservation(id, nom, prenom);
            return null;
        }, "Impossible d'annuler la réservation");
    }

    private AgenceService agence(String agencyName) {
        try {
            return listeAgencesStub.getAgence(agencyName);
        } catch (Exception e) {
            throw new ClientPortalException("Impossible de contacter l'agence " + agencyName, e);
        }
    }

    private <T> T call(String agencyName, AgencyCall<T> call, String message) {
        try {
            return call.apply(agence(agencyName));
        } catch (Exception e) {
            // Préserver le message d'erreur original s'il est plus informatif
            String errorMessage = message;
            if (e.getMessage() != null && !e.getMessage().isEmpty()) {
                errorMessage = e.getMessage();
            }
            throw new ClientPortalException(errorMessage, e);
        }
    }

    @FunctionalInterface
    interface AgencyCall<T> {
        T apply(AgenceService service) throws Exception;
    }
}

