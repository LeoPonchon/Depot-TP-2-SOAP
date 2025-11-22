package org.test.soap.hotel.data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.test.soap.hotel.model.AgencePartenaire;
import org.test.soap.hotel.model.Chambre;
import org.test.soap.hotel.repository.AgencePartenaireRepository;
import org.test.soap.hotel.repository.ChambreRepository;
import org.test.soap.hotel.service.Hotel;
import java.util.List;
import java.util.Map;

@Configuration
public class DatabaseInitializer {
    private static final Logger logger = LoggerFactory.getLogger(DatabaseInitializer.class);

    private static final class HotelDataset {
        private final List<RoomTemplate> rooms;
        private final List<PartnerTemplate> partners;

        private HotelDataset(List<RoomTemplate> rooms, List<PartnerTemplate> partners) {
            this.rooms = rooms;
            this.partners = partners;
        }
    }

    private static final class RoomTemplate {
        private final String numero;
        private final int lits;
        private final float prix;
        private final float surface;
        private final boolean terrasse;
        private final String imageSuffix;

        private RoomTemplate(String numero, int lits, float prix, float surface, boolean terrasse, String imageSuffix) {
            this.numero = numero;
            this.lits = lits;
            this.prix = prix;
            this.surface = surface;
            this.terrasse = terrasse;
            this.imageSuffix = imageSuffix;
        }
    }

    private static final class PartnerTemplate {
        private final String nom;
        private final String password;
        private final float reduction;

        private PartnerTemplate(String nom, String password, float reduction) {
            this.nom = nom;
            this.password = password;
            this.reduction = reduction;
        }
    }

    private static RoomTemplate room(String numero, int lits, float prix, float surface, boolean terrasse, String imageSuffix) {
        return new RoomTemplate(numero, lits, prix, surface, terrasse, imageSuffix);
    }

    private static PartnerTemplate partner(String nom, String password, float reduction) {
        return new PartnerTemplate(nom, password, reduction);
    }

    private static final Map<String, HotelDataset> DATASETS = Map.ofEntries(

        Map.entry("Novotel Paris Les Halles", new HotelDataset(
                List.of(
                        room("105", 1, 279.0f, 20.0f, false, "105.jpg"),
                        room("107", 1, 279.0f, 20.0f, false, "107.jpg"),
                        room("208", 2, 329.0f, 25.0f, false, "208.jpg"),
                        room("210", 2, 329.0f, 25.0f, false, "210.jpg"),
                        room("315", 2, 389.0f, 28.0f, true, "315.jpg"),
                        room("420-PRESIDENTIAL", 3, 549.0f, 40.0f, true, "420-PRESIDENTIAL.jpg")
                ),
                List.of(
                        partner("Voyages Etoiles", "123", 0.10f),
                        partner("Horizon Bleu", "456", 0.12f),
                        partner("Destinations Privilège", "789", 0.05f)
                ))),

        Map.entry("Maison Albar Hotels Le Pont-Neuf", new HotelDataset(
                List.of(
                        room("203", 1, 450.0f, 22.0f, false, "203.jpg"),
                        room("205", 1, 450.0f, 22.0f, false, "205.jpg"),
                        room("312", 2, 520.0f, 28.0f, false, "312.jpg"),
                        room("314", 2, 520.0f, 28.0f, false, "314.jpg"),
                        room("418-TERRACE", 2, 620.0f, 32.0f, true, "418-TERRACE.jpg"),
                        room("525-ROYAL", 3, 780.0f, 45.0f, true, "525-ROYAL.jpg")
                ),
                List.of(
                        partner("Voyages Etoiles", "123", 0.08f)
                ))),

        Map.entry("Hotel Ducs de Bourgogne", new HotelDataset(
                List.of(
                        room("104", 1, 210.0f, 18.0f, false, "104.jpg"),
                        room("106", 1, 210.0f, 18.0f, false, "106.jpg"),
                        room("217-BALCONY", 2, 260.0f, 22.0f, true, "217-BALCONY.jpg"),
                        room("330-PENTHOUSE", 2, 340.0f, 30.0f, true, "330-PENTHOUSE.jpg"),
                        room("445-LUXURY", 3, 420.0f, 35.0f, false, "445-LUXURY.jpg")
                ),
                List.of(
                        partner("Horizon Bleu", "456", 0.05f),
                        partner("Destinations Privilège", "789", 0.15f)
                ))),


        Map.entry("Mercure Montpellier Centre Comedie", new HotelDataset(
                List.of(
                        room("112", 1, 119.0f, 18.0f, false, "112.jpg"),
                        room("114", 1, 119.0f, 18.0f, false, "114.jpg"),
                        room("223", 2, 149.0f, 24.0f, false, "223.jpg"),
                        room("225", 2, 149.0f, 24.0f, false, "225.jpg"),
                        room("336-GARDEN", 2, 179.0f, 26.0f, true, "336-GARDEN.jpg"),
                        room("448-QUAD", 4, 239.0f, 35.0f, false, "448-QUAD.jpg")
                ),
                List.of(
                        partner("Voyages Etoiles", "123", 0.07f),
                        partner("Horizon Bleu", "456", 0.07f)
                ))),

        Map.entry("Citadines Antigone Montpellier", new HotelDataset(
                List.of(
                        room("108", 1, 65.0f, 20.0f, false, "108.jpg"),
                        room("110", 1, 65.0f, 20.0f, false, "110.jpg"),
                        room("219", 2, 92.0f, 25.0f, false, "219.jpg"),
                        room("221", 2, 92.0f, 25.0f, false, "221.jpg"),
                        room("327-PATIO", 2, 120.0f, 28.0f, true, "327-PATIO.jpeg"),
                        room("434-STUDIO", 4, 150.0f, 35.0f, false, "434-STUDIO.jpg")
                ),
                List.of(
                        partner("Voyages Etoiles", "123", 0.15f)
                ))),

        Map.entry("Residence Les Consuls de la Mer", new HotelDataset(
                List.of(
                        room("115", 2, 53.0f, 22.0f, false, "115.jpg"),
                        room("117", 2, 53.0f, 22.0f, false, "117.jpg"),
                        room("226", 2, 69.0f, 25.0f, false, "226.jpg"),
                        room("338-OCEAN", 2, 89.0f, 28.0f, true, "338-OCEAN.jpg"),
                        room("450-APARTMENT", 4, 129.0f, 40.0f, true, "450-APARTMENT.jpg")
                ),
                List.of(
                        partner("Destinations Privilège", "789", 0.08f)
                )))
);


    @Value("${server.port}")
    private String serverPort;

    @Bean
    CommandLineRunner initDataBase(AgencePartenaireRepository agenceRepo,
                                   ChambreRepository chambreRepo,
                                   Hotel currentHotel) {
        return args -> {
            HotelDataset dataset = DATASETS.getOrDefault(currentHotel.getNom(), null);
            if (dataset == null) {
                logger.warn("Aucune configuration d'initialisation trouvée pour l'hôtel '{}'", currentHotel.getNom());
                return;
            }

            String baseUrl = String.format("http://localhost:%s/images/%s/", serverPort, currentHotel.getFormatedName());
            dataset.rooms.forEach(room -> persistRoom(chambreRepo, room, baseUrl));
            dataset.partners.forEach(partner -> persistPartner(agenceRepo, partner));
            logger.info("Initialisation des chambres et agences partenaires terminée pour l'hôtel '{}'", currentHotel.getNom());
        };
    }

    private void persistRoom(ChambreRepository repository, RoomTemplate template, String baseUrl) {
        if (!repository.existsByNumero(template.numero)) {
            repository.save(new Chambre(template.numero, template.lits, template.prix, template.surface, template.terrasse, baseUrl + template.imageSuffix));
        }
    }

    private void persistPartner(AgencePartenaireRepository repository, PartnerTemplate template) {
        if (repository.findByNom(template.nom).isEmpty()) {
            repository.save(new AgencePartenaire(template.nom, template.password, template.reduction));
        }
    }
}
