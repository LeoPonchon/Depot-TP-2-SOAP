package org.test.soap.agence.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.test.soap.agence.model.entity.HotelPartenaire;
import java.util.List;

@Repository
public interface HotelPartenaireRepository extends JpaRepository<HotelPartenaire, Integer> {
    List<HotelPartenaire> findByVille(String ville);
    List<HotelPartenaire> findByVilleAndEtoileGreaterThanEqual(String ville, int etoileMin);
    boolean existsByUrl(String url);

    java.util.Optional<HotelPartenaire> findByUrl(String url);

    default List<HotelPartenaire> findEligibleHotels(String ville, int minEtoiles) {
        return findByVilleAndEtoileGreaterThanEqual(ville, minEtoiles);
    }
}