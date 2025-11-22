package org.test.soap.agence.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.test.soap.agence.model.entity.ReservationClient;

@Repository
public interface ReservationClientRepository extends JpaRepository<ReservationClient, String> {
    default ReservationClient require(String id) {
        return findById(id).orElse(null);
    }
}