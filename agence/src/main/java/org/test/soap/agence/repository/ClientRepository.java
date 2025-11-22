package org.test.soap.agence.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.test.soap.agence.model.entity.Client;

@Repository
public interface ClientRepository extends JpaRepository<Client, Integer> {
    @Query("SELECT c FROM Client c WHERE LOWER(c.nom) = LOWER(:nom) AND LOWER(c.prenom) = LOWER(:prenom)")
    java.util.Optional<Client> findOptionalByNomPrenom(
            @Param("nom") String nom,
            @Param("prenom") String prenom
    );

    default Client findByNomPrenom(String nom, String prenom) {
        return findOptionalByNomPrenom(nom, prenom).orElse(null);
    }
}