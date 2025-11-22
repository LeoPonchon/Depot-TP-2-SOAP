package org.test.soap.agence.service;
import org.test.soap.agence.exceptions.*;
import org.test.soap.agence.model.dto.in.DemandeOffre;
import org.test.soap.agence.model.dto.in.DemandePreUpdate;
import org.test.soap.agence.model.dto.in.DemandeReservation;
import org.test.soap.agence.model.dto.in.DemandeUpdate;
import org.test.soap.agence.model.dto.out.DetailsReservation;
import org.test.soap.agence.model.dto.out.Offre;
import org.test.soap.agence.model.dto.out.ReponsePreUpdate;
import org.test.soap.common.exceptions.*;
import javax.jws.WebMethod;
import javax.jws.WebService;
import java.util.List;

@WebService
public interface AgenceService {
    @WebMethod
    List<Offre> searchAvailableOffers(DemandeOffre demandeOffre) throws ParametreException, InvalidStayPeriodException, PrixException;

    @WebMethod
    String bookRoom(DemandeReservation reservation) throws ParametreException, InvalidStayPeriodException, PartnerAuthenticationException, OffreException, RoomAvailabilityException, ReservationOperationException, PaiementException;

    @WebMethod
    List<DetailsReservation> findReservationsByGuest(String nom, String prenom) throws ParametreException, ClientException;

    @WebMethod
    DetailsReservation findReservationById(String reservationId) throws ParametreException, ReservationOperationException;

    @WebMethod
    ReponsePreUpdate checkReservationModification(DemandePreUpdate demandeUpdate) throws ParametreException, InvalidStayPeriodException, ClientException, PartnerAuthenticationException, RoomAvailabilityException, ReservationOperationException;

    @WebMethod
    void applyReservationModification(DemandeUpdate demandeUpdate) throws ParametreException, InvalidStayPeriodException, ClientException, PartnerAuthenticationException, RoomAvailabilityException, ReservationOperationException, PaiementException;

    @WebMethod
    void cancelReservation(String reservationId, String nom, String prenom) throws ParametreException, ClientException, ReservationOperationException;
}