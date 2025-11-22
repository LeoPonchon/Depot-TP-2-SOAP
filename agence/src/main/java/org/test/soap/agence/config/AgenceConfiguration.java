package org.test.soap.agence.config;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.test.soap.agence.service.Agence;
import org.test.soap.agence.service.AgenceService;
import javax.xml.ws.Endpoint;

@Configuration
public class AgenceConfiguration {
    private final Logger logger = LoggerFactory.getLogger(AgenceConfiguration.class);

    @Bean
    public Agence currentAgence(@Value("${agence.instance.nom}") String nom,
                                @Value("${agence.instance.password}") String password) {
        Agence agence = Agence.of(nom, password);
        logger.info("Agence '{}' initialisée", agence.getNom());
        return agence;
    }

    @Configuration
    public static class AgenceServicePublisher implements CommandLineRunner {
        private final Logger logger = LoggerFactory.getLogger(AgenceServicePublisher.class);

        @Value("${server.port}")
        private String port;

        @Autowired
        private AgenceService agenceServiceImpl;

        @Override
        public void run(String... args) {
            String serviceUri = "http://0.0.0.0:" + (Integer.parseInt(port) + 100) + "/agenceService";
            Endpoint.publish(serviceUri, agenceServiceImpl);
            logger.info("Service SOAP publié à l'adresse {}", serviceUri);
        }
    }
}