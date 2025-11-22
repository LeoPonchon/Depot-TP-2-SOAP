package org.test.soap.common.interfaces;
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
import org.test.soap.common.exceptions.*;
import javax.jws.WebMethod;
import javax.jws.WebService;
import java.util.List;

@WebService
public interface PartnerHotelSoapService {

    @WebMethod
    PartnerHotelDetailsRecord retrievePartnerHotelInfo(String nomAgence, String motDePasse) throws PartnerAuthenticationException;

    @WebMethod
    List<HotelOfferSearchResult> searchAvailableRooms(HotelOfferSearchRequest demandeOffre) throws InvalidStayPeriodException, PartnerAuthenticationException;

    @WebMethod
    HotelPreReservationQuote createReservationQuote(HotelPreReservationRequest reservation) throws InvalidStayPeriodException, PartnerAuthenticationException, RoomAvailabilityException;

    @WebMethod
    String confirmReservation(HotelReservationCommand reservation) throws InvalidStayPeriodException, PartnerAuthenticationException, RoomAvailabilityException, ReservationOperationException;

    @WebMethod
    List<HotelReservationSnapshot> findReservationsByGuest(String nom, String prenom);

    @WebMethod
    HotelReservationSnapshot findReservationById(String reservationId) throws ReservationOperationException;

    @WebMethod
    HotelReservationUpdateQuote checkReservationModification(HotelReservationUpdateInquiry demandeUpdate) throws InvalidStayPeriodException, PartnerAuthenticationException, RoomAvailabilityException, ReservationOperationException;

    @WebMethod
    void applyReservationModification(HotelReservationUpdateCommand demandeUpdate) throws InvalidStayPeriodException, PartnerAuthenticationException, RoomAvailabilityException, ReservationOperationException;

    @WebMethod
    String cancelReservation(String reservationId, String nom, String prenom) throws ReservationOperationException;
}