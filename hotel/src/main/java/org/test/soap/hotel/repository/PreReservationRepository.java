package org.test.soap.hotel.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.test.soap.hotel.model.PreReservation;

@Repository
public interface PreReservationRepository  extends JpaRepository<PreReservation, String> {}