package org.test.soap.hotel.repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.test.soap.hotel.model.Chambre;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre, String> {

    @Query("SELECT c FROM Chambre c " +
            "WHERE c.nombreLits >= :nbrPersonnes " +
            "AND c.prixParNuit BETWEEN :prixMin AND :prixMax " +
            "AND NOT EXISTS (" +
            "    SELECT r FROM Reservation r " +
            "    WHERE r.chambre = c " +
            "    AND (r.dateFin > :dateDebut AND r.dateDebut < :dateFin)" +
            ")")
    List<Chambre> findAvailableChambres(
            @Param("dateDebut") LocalDate dateDebut,
            @Param("dateFin") LocalDate dateFin,
            @Param("prixMin") float prixMin,
            @Param("prixMax") float prixMax,
            @Param("nbrPersonnes") int nbrPersonnes
    );

    @Query("SELECT c FROM Chambre c " +
            "WHERE c.id = :chambreId " +
            "AND c.nombreLits >= :nbrPersonnes " +
            "AND NOT EXISTS (" +
            "    SELECT r FROM Reservation r " +
            "    WHERE r.chambre = c " +
            "    AND (r.dateFin > :dateDebut AND r.dateDebut < :dateFin)" +
            ")")
    Chambre isChambreAvailable(
            @Param("chambreId") String chambreId,
            @Param("dateDebut") LocalDate dateDebut,
            @Param("dateFin") LocalDate dateFin,
            @Param("nbrPersonnes") int nbrPersonnes
    );

    @Query("SELECT c FROM Chambre c " +
            "WHERE c.id = :chambreId " +
            "AND c.nombreLits >= :nbrPersonnes " +
            "AND NOT EXISTS (" +
            "    SELECT r FROM Reservation r " +
            "    WHERE r.chambre = c " +
            "    AND r.id != :reservationId" +
            "    AND (r.dateFin > :dateDebut AND r.dateDebut < :dateFin)" +
            ")")
    Chambre isChambreAvailableForUpdate(
            @Param("reservationId") String reservationId,
            @Param("chambreId") String chambreId,
            @Param("dateDebut") LocalDate dateDebut,
            @Param("dateFin") LocalDate dateFin,
            @Param("nbrPersonnes") int nbrPersonnes
    );

    boolean existsByNumero(String numero);

    default Optional<Chambre> findAvailable(String chambreId,
                                            LocalDate dateDebut,
                                            LocalDate dateFin,
                                            int nbrPersonnes) {
        return Optional.ofNullable(isChambreAvailable(chambreId, dateDebut, dateFin, nbrPersonnes));
    }

    default Optional<Chambre> findAvailableForUpdate(String reservationId,
                                                     String chambreId,
                                                     LocalDate dateDebut,
                                                     LocalDate dateFin,
                                                     int nbrPersonnes) {
        return Optional.ofNullable(isChambreAvailableForUpdate(reservationId, chambreId, dateDebut, dateFin, nbrPersonnes));
    }
}