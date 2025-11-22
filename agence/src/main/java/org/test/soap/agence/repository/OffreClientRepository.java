package org.test.soap.agence.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.test.soap.agence.model.entity.OffreClient;

@Repository
public interface OffreClientRepository extends JpaRepository<OffreClient, String> {
    default boolean isStillAvailable(String offreId) {
        return findById(offreId).isPresent();
    }
}