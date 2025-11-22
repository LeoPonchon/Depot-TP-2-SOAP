package org.test.soap.agence.data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.test.soap.agence.component.HotelPartenaireStubs;
import org.test.soap.agence.model.entity.HotelPartenaire;
import org.test.soap.agence.repository.HotelPartenaireRepository;
import org.test.soap.agence.service.Agence;
import org.test.soap.common.classes.getter.PartnerHotelDetailsRecord;
import org.test.soap.common.interfaces.PartnerHotelSoapService;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Configuration
public class DatabaseInitializer {
    private static final Map<String, List<String>> DEFAULT_PARTNERS = Map.of(
            "Voyages Etoiles", List.of("http://localhost:9101/hotelService?wsdl",
                    "http://localhost:9102/hotelService?wsdl",
                    "http://localhost:9104/hotelService?wsdl",
                    "http://localhost:9105/hotelService?wsdl"),
            "Horizon Bleu", List.of("http://localhost:9101/hotelService?wsdl",
                    "http://localhost:9103/hotelService?wsdl",
                    "http://localhost:9104/hotelService?wsdl"),
            "Destinations Privilège", List.of("http://localhost:9101/hotelService?wsdl",
                    "http://localhost:9103/hotelService?wsdl",
                    "http://localhost:9106/hotelService?wsdl")
    );

    private final Logger logger = LoggerFactory.getLogger(DatabaseInitializer.class);

    @Bean
    CommandLineRunner initDataBase(HotelPartenaireRepository hotelRepo, HotelPartenaireStubs hotelStubs, Agence currentAgence) {
        return args -> {
            logger.info("Initialisation des hôtels partenaires pour l'agence '{}'", currentAgence.getNom());
            DEFAULT_PARTNERS.getOrDefault(currentAgence.getNom(), Collections.emptyList())
                    .forEach(url -> {
                        if (!hotelRepo.findByUrl(url).isPresent()) {
                            hotelRepo.save(new HotelPartenaire(url));
                        } else {
                            logger.debug("Hôtel partenaire déjà enregistré : {}", url);
                        }
                    });

            hotelRepo.findAll().forEach(partenaire -> hydratePartnerMetadata(partenaire, hotelRepo, hotelStubs, currentAgence));
            logger.info("Initialisation des partenaires terminée pour l'agence '{}'", currentAgence.getNom());
        };
    }

    private void hydratePartnerMetadata(HotelPartenaire partenaire,
                                        HotelPartenaireRepository hotelRepo,
                                        HotelPartenaireStubs hotelStubs,
                                        Agence currentAgence) {
        try {
            PartnerHotelSoapService stub = hotelStubs.getStub(partenaire.getUrl());
            PartnerHotelDetailsRecord details = stub.retrievePartnerHotelInfo(currentAgence.getNom(), currentAgence.getPassword());

            partenaire.applyMetadata(details);
            hotelRepo.save(partenaire);
            logger.info("Métadonnées de l'hôtel partenaire '{}' synchronisées avec succès", partenaire.getNom());
        } catch (Exception e) {
            logger.warn("Échec de récupération des métadonnées pour l'hôtel partenaire '{}' (URL: {}) : {}", partenaire.getNom(), partenaire.getUrl(), e.getMessage());
        }
    }
}
