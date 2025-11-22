package org.test.soap.hotel.repository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.test.soap.hotel.model.AgencePartenaire;
import java.util.Optional;

@Repository
public interface AgencePartenaireRepository extends JpaRepository<AgencePartenaire, String> {
    Optional<AgencePartenaire> findByNom(String nom);

    default Optional<AgencePartenaire> findAuthorized(String nom, String motDePasse) {
        return findByNom(nom).filter(agence -> agence.matchesCredentials(motDePasse));
    }
}