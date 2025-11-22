package org.test.soap.hotel.config;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.test.soap.hotel.service.Hotel;
import org.test.soap.hotel.service.HotelServiceImpl;
import javax.xml.ws.Endpoint;

@Configuration
public class HotelConfiguration {
    private final Logger logger = LoggerFactory.getLogger(HotelConfiguration.class);

    @Bean
    public Hotel currentHotel(@Value("${hotel.instance.formatedName}") String formatedName,
                              @Value("${hotel.instance.nom}") String nom,
                              @Value("${hotel.instance.marque}") String marque,
                              @Value("${hotel.instance.pays}") String pays,
                              @Value("${hotel.instance.ville}") String ville,
                              @Value("${hotel.instance.adresse}") String adresse,
                              @Value("${hotel.instance.coordonneeGps}") String coordonneesGps,
                              @Value("${hotel.instance.etoile}") int etoile) {
        Hotel hotel = Hotel.of(formatedName, nom, marque, pays, ville, adresse, coordonneesGps, etoile);
        logger.info("Instance de l'hôtel '{}' ({}) initialisée pour la ville de {}", hotel.getNom(), hotel.getFormatedName(), hotel.getVille());
        return hotel;
    }

    @Configuration
    public static class HotelServicePublisher implements CommandLineRunner {
        private final Logger logger = LoggerFactory.getLogger(HotelServicePublisher.class);

        @Value("${server.port}")
        private String port;

        @Autowired
        private HotelServiceImpl hotelServiceImpl;

        @Override
        public void run(String... args) {
            String serviceUri = "http://0.0.0.0:" + (Integer.parseInt(port) + 100) + "/hotelService";
            Endpoint.publish(serviceUri, hotelServiceImpl);
            logger.info("Service SOAP hôtel publié sur {}", serviceUri);
        }
    }
}
