package org.test.soap.client.cli;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.test.soap.client.generated.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.test.soap.client.service.ListeAgencesStub;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;
import java.util.stream.IntStream;

@ConditionalOnProperty(name = "client.cli.enabled", havingValue = "true")
@Component
public class AgenceServiceCLI implements CommandLineRunner {
    private static final Logger logger = LoggerFactory.getLogger(AgenceServiceCLI.class);
    private final Scanner scanner = new Scanner(System.in);

    private AgenceService agenceService;

    @Autowired
    private ListeAgencesStub listeAgencesStub;

    @Override
    public void run(String... args) throws Exception {
        selectAgence();

        while (true) {
            printMenu();
            String choiceStr = scanner.nextLine();
            int choix;
            try {
                choix = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                logger.warn("Choix invalide");
                continue;
            }

            switch (choix) {
                case 1:
                    handleSearchOffers();
                    break;
                case 2:
                    handleReserveRoom();
                    break;
                case 3:
                    handleGetReservationById();
                    break;
                case 4:
                    handleGetReservationsByClient();
                    break;
                case 5:
                    handleUpdateReservation();
                    break;
                case 6:
                    handleDeleteReservation();
                    break;
                case 7:
                    selectAgence();
                    break;
                case 8:
                    tests();
                    break;
                case 0:
                    logger.info("Bye!");
                    System.exit(0);
                default:
                    logger.warn("Choix non reconnu");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n---------------MENU ------------------");
        System.out.println("1. Chercher des offres d'hôtels");
        System.out.println("2. Réserver une chambre");
        System.out.println("3. Consulter une réservation par ID");
        System.out.println("4. Consulter mes réservations");
        System.out.println("5. Mettre à jour les dates ma réservation");
        System.out.println("6. Annuler une réservation\n");
        System.out.println("7. Changer d'agence\n");
        System.out.println("8. Lancer les tests automatisés\n");
        System.out.println("0. Quitter");
        System.out.println("------------------------------------------");
        System.out.print("Votre choix : ");
    }

    private String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readString(prompt));
            } catch (NumberFormatException e) {
                logger.warn("Entrée invalide");
            }
        }
    }

    private float readFloat(String prompt) {
        while (true) {
            try {
                return Float.parseFloat(readString(prompt));
            } catch (NumberFormatException e) {
                logger.warn("Entrée invalide");
            }
        }
    }

    private String readDate(String prompt) {
        while (true) {
            try {
                String dateStr = readString(prompt);
                LocalDate.parse(dateStr);
                return dateStr;
            } catch (DateTimeParseException e) {
                logger.warn("Format de date invalide (AAAA-MM-JJ)");
            }
        }
    }

    private CarteCredit readCarteCredit() {
        CarteCredit carte = new CarteCredit();
        while (true) {
            try {
                carte.setNom(readString("  Nom sur la carte : "));
                carte.setNumero(readString("  Numéro (16 chiffres) : "));
                carte.setDateExpiration(readString("  Date expiration (MM/AA) : "));
                carte.setCcv(readString("  CCV (3 chiffres) : "));
                return carte;
            } catch (IllegalArgumentException e) {
                logger.warn("Erreur saisie carte : {}", e.getMessage());
            }
        }
    }

    private CarteCredit createCarteCredit() {
        CarteCredit carte = new CarteCredit();
        carte.setNom("test test");
        carte.setNumero("1234567890123456");
        carte.setDateExpiration("01/01");
        carte.setCcv("123");
        return carte;
    }

    private String prixLog(float prixBase, float prixFinal, float pourcentageReduction) {
        String res = String.format("prix : %.2f €", prixFinal);
        if (pourcentageReduction > 0) {
            res += String.format(" (prix avant réduction : %.2f €, pourcentage de réduction : %.0f%%)",
                    prixBase, pourcentageReduction * 100);
        }
        return res;
    }

    private void selectAgence() {
        do {
            this.agenceService = getAgenceService();
        } while (this.agenceService == null);
    }

    public AgenceService getAgenceService() {
        List<String> nomAgences = listeAgencesStub.getAgences();
        logger.info("Veuillez choisir une agence parmis :");

        int i = 1;
        for (String name : nomAgences) {
            logger.info("{}. {}", i++, name);
        }

        int choixAgence = readInt("Votre choix : ");

        if (choixAgence > 0 && choixAgence <= nomAgences.size()) {
            try {
                String nom = nomAgences.get(choixAgence - 1);
                logger.info("Connecté à {}", nom);
                return listeAgencesStub.getAgence(nom);
            } catch (Exception e) {
                logger.error("Impossible de créer le stub : {}", e.getMessage());
                return null;
            }
        } else {
            logger.error("Choix invalide");
            System.exit(0);
        }
        return null;
    }

    private void handleSearchOffers() {
        try {
            DemandeOffre demande = new DemandeOffre();
            demande.setNomVille(readString("Ville : "));

            int choix = readInt("Générer des données pour les offres (1) ou inserer vos informations (2) : ");
            if (choix == 1) {
                demande.setDateDebut("2030-01-01");
                demande.setDateFin("2030-01-10");
                demande.setNbrPersonnes(1);
                demande.setPrixMin(0.f);
                demande.setPrixMax(999999.f);
                demande.setEtoileMin(1);
            } else if (choix == 2) {
                demande.setDateDebut(readDate("Date début (AAAA-MM-JJ) : "));
                demande.setDateFin(readDate("Date fin (AAAA-MM-JJ) : "));
                demande.setNbrPersonnes(readInt("Nombre de personnes (Min : 1) : "));
                demande.setPrixMin(readFloat("Prix minimum par nuit (Min : 0, Max : 999999) : "));
                demande.setPrixMax(readFloat("Prix maximum par nuit (Min : 0, Max : 999999, doit être > à prix min) : "));
                demande.setEtoileMin(readInt("Etoiles min (Min : 1) : "));
            } else {
                return;
            }

            List<Offre> offres = agenceService.searchAvailableOffers(demande);

            if (offres == null || offres.isEmpty()) {
                logger.info("Aucune offre trouvée pour ces critères");
            } else {
                logger.info("{} offre(s) trouvée(s) : ", offres.size());
                IntStream.range(0, offres.size()).forEach(i -> {
                    int numeroOffre = i + 1;
                    Offre offre = offres.get(i);
                    String prix = prixLog(offre.getPrixBase(), offre.getPrixFinal(), offre.getPourcentageReduction());

                    logger.info(
                            "\n\n[OFFRE N°{}] ID de l'offre : {}\n" +
                            "[AGENCE] Nom de l'agence : {}\n" +
                            "[HOTEL] Nom de l'hôtel : {}, étoiles : {}, adresse : {}, ville : {}, pays : {}, coordonnées GPS : {}\n" +
                            "[CHAMBRE] Numéro : {}, nombres de lits : {}, superficie : {}, présence d'une terasse : {}, image : {}\n" +
                            "[SEJOUR] Date de début : {}, date de fin : {}, {}\n",
                            numeroOffre,
                            offre.getId(),
                            offre.getNomAgence(),
                            offre.getNomHotel(), offre.getEtoiles(), offre.getAdresse(), offre.getVille(), offre.getPays(), offre.getCoordonneesGps(),
                            offre.getNumeroChambre(), offre.getNombreLits(), offre.getSuperficie(), offre.isTerrasse() ? "Oui" : "Non", offre.getImageUrl(),
                            offre.getDateDebut(), offre.getDateFin(), prix);
                });
            }
        } catch (Exception e) {
            logger.error("Erreur recherche offres : {}", e.getMessage());
        }
    }

    private void handleReserveRoom() {
        try {
            DemandeReservation demande = new DemandeReservation();
            demande.setOffreId(readString("ID de l'offre à réserver : "));
            demande.setNom(readString("Nom client : "));
            demande.setPrenom(readString("Prénom client : "));
            demande.setNumeroTelephone(readString("Numero telephone (Exemple : 0612345678): "));
            int choix = readInt("Générer une carte aléatoire (1) ou inserer vos informations (2) : ");
            if (choix == 1) {
                demande.setCarteCredit(createCarteCredit());
            } else if (choix == 2) {
                demande.setCarteCredit(readCarteCredit());
            } else {
                return;
            }

            String reservationId = agenceService.bookRoom(demande);
            logger.info("Réservation confirmée. ID de réservation à conserver : {}", reservationId);
        } catch (Exception e) {
            logger.error("Erreur réservation : {}", e.getMessage());
        }
    }

    private void handleGetReservationById() {
        try {
            String id = readString("ID de la réservation : ");
            DetailsReservation detail = agenceService.findReservationById(id);
            if (detail != null) {
                String prix = prixLog(detail.getPrixBase(), detail.getPrixFinal(), detail.getPourcentageReduction());
                logger.info(
                        "\n\n[RESERVATION] ID de la réservation : {}\n" +
                                "[AGENCE] Nom de l'agence : {}\n" +
                                "[HOTEL] Nom de l'hôtel : {}, étoiles : {}, adresse : {}, ville : {}, pays : {}, coordonnées GPS : {}\n" +
                                "[CHAMBRE] Numéro : {}, nombres de lits : {}, superficie : {}, présence d'une terasse : {}, image : {}\n" +
                                "[SEJOUR] Date de début : {}, date de fin : {}, Nombre de personnes : {}, {}\n",
                        detail.getId(),
                        detail.getNomAgence(),
                        detail.getNomHotel(), detail.getEtoiles(), detail.getAdresse(), detail.getVille(), detail.getPays(), detail.getCoordonneesGps(),
                        detail.getNumeroChambre(), detail.getNombreLits(), detail.getSuperficie(), detail.isTerrasse() ? "Oui" : "Non", detail.getImageUrl(),
                        detail.getDateDebut(), detail.getDateFin(), detail.getNbrPersonnes(), prix);
            } else {
                logger.warn("Aucune réservation trouvée avec cet ID");
            }
        } catch (Exception e) {
            logger.error("Erreur consultation : {}", e.getMessage());
        }
    }

    private void handleGetReservationsByClient() {
        try {
            String nom = readString("Nom client : ");
            String prenom = readString("Prénom client : ");
            List<DetailsReservation> reservations = agenceService.findReservationsByGuest(nom, prenom);

            if (reservations == null || reservations.isEmpty()) {
                logger.info("Aucune réservation trouvée pour {} {}", prenom, nom);
            } else {
                logger.info("{} réservation(s) trouvée(s) pour {} {} :", reservations.size(), prenom, nom);
                IntStream.range(0, reservations.size()).forEach(i -> {
                    int numeroReservation = i + 1;
                    DetailsReservation detail = reservations.get(i);
                    String prix = prixLog(detail.getPrixBase(), detail.getPrixFinal(), detail.getPourcentageReduction());

                    logger.info(
                            "\n\n[RESERVATION N°{}] ID de la réservation : {}\n" +
                                    "[AGENCE] Nom de l'agence : {}\n" +
                                    "[HOTEL] Nom de l'hôtel : {}, étoiles : {}, adresse : {}, ville : {}, pays : {}, coordonnées GPS : {}\n" +
                                    "[CHAMBRE] Numéro : {}, nombres de lits : {}, superficie : {}, présence d'une terasse : {}, image : {}\n" +
                                    "[SEJOUR] Date de début : {}, date de fin : {}, Nombre de personnes : {},  {}\n",
                            numeroReservation,
                            detail.getId(),
                            detail.getNomAgence(),
                            detail.getNomHotel(), detail.getEtoiles(), detail.getAdresse(), detail.getVille(), detail.getPays(), detail.getCoordonneesGps(),
                            detail.getNumeroChambre(), detail.getNombreLits(), detail.getSuperficie(), detail.isTerrasse() ? "Oui" : "Non", detail.getImageUrl(),
                            detail.getDateDebut(), detail.getDateFin(), detail.getNbrPersonnes(), prix);
                });
            }
        } catch (Exception e) {
            logger.error("Erreur consultation : {}", e.getMessage());
        }
    }

    private void handleUpdateReservation() {
        try {
            String reservationId = readString("ID de la réservation à modifier : ");
            String nom = readString("Nom (vérification) : ");
            String prenom = readString("Prénom (vérification) : ");
            String dateDebut = readDate("Nouvelle date début (AAAA-MM-JJ) : ");
            String dateFin = readDate("Nouvelle date fin (AAAA-MM-JJ) : ");

            int nbrPersonne = 1;
            int choix = readInt("Mettre a jour le nombre de personnes (1) ? ou ne pas le faire (2) ? : ");
            if (choix == 1) {
                nbrPersonne = readInt("Nouveau nombre de personnes : ");
            }

            DemandePreUpdate demandePreUpdate = new DemandePreUpdate();
            demandePreUpdate.setReservationId(reservationId);
            demandePreUpdate.setNom(nom);
            demandePreUpdate.setPrenom(prenom);
            demandePreUpdate.setDateDebut(dateDebut);
            demandePreUpdate.setDateFin(dateFin);
            demandePreUpdate.setNbrPersonnes(nbrPersonne);

            ReponsePreUpdate reponsePreUpdate = agenceService.checkReservationModification(demandePreUpdate);

            if (reponsePreUpdate.getDifference() < 0.f) {
                logger.info("La chambre est disponible à ces dates | Nouveau prix : {} € | Vous allez être remboursé de : {} €", reponsePreUpdate.getNouveauPrix(), Math.abs(reponsePreUpdate.getDifference()));
            } else {
                logger.info("La chambre est disponible à ces dates | Nouveau prix : {} € | Vous devez réglé le montant suivant : {} €", reponsePreUpdate.getNouveauPrix(), Math.abs(reponsePreUpdate.getDifference()));
            }

            int continuer = readInt("Souhaitez vous continuer l'opération (1) ou alors vous annulez (2) : ");
            if (continuer != 1) {
                logger.info("Modification annulée");
                return;
            }

            DemandeUpdate demandeUpdate = new DemandeUpdate();
            demandeUpdate.setReservationId(reservationId);
            demandeUpdate.setNom(nom);
            demandeUpdate.setPrenom(prenom);
            demandeUpdate.setDateDebut(dateDebut);
            demandeUpdate.setDateFin(dateFin);
            demandeUpdate.setNbrPersonnes(nbrPersonne);

            if (reponsePreUpdate.getDifference() > 0.f) {
                int carte = readInt("Générer une carte aléatoire (1) ou inserer vos informations (2) : ");
                if (carte == 1) {
                    demandeUpdate.setCarteCredit(createCarteCredit());
                } else if (carte == 2) {
                    demandeUpdate.setCarteCredit(readCarteCredit());
                } else {
                    demandeUpdate.setCarteCredit(createCarteCredit());
                }
            }

            agenceService.applyReservationModification(demandeUpdate);
            logger.info("Réservation modifié");
        } catch (Exception e) {
            logger.error("Erreur lors de la mise à jour de la réservation : {}", e.getMessage());
        }
    }

    private void handleDeleteReservation() {
        try {
            String reservationId = readString("ID de la réservation à annuler : ");
            String nom = readString("Nom (vérification) : ");
            String prenom = readString("Prénom (vérification) : ");

            agenceService.cancelReservation(reservationId, nom, prenom);
            logger.info("Réservation {} annulée avec succès, vous avez été remboursé", reservationId);
        } catch (Exception e) {
            logger.error("Erreur lors de l'annulation : {}", e.getMessage());
        }
    }

    private void tests() {
        logger.info("[CLIENT] Début des tests");
        String idOffrePourTests = null;
        String reservationIdPourTests = null;

        LocalDate dateDebutTest = LocalDate.now().plusMonths(3);
        LocalDate dateFinTest = dateDebutTest.plusDays(3);
        String dateDebutStr = dateDebutTest.toString();
        String dateFinStr = dateFinTest.toString();
        String villeTest = "Paris";
        int nbrPersonnesTest = 2;
        String nomTest = "Testeur";
        String prenomTest = "Auto";

        CarteCredit carte = new CarteCredit();
        try {
            carte.setNom("M. Testeur Auto");
            carte.setNumero("1234567890123456");
            carte.setDateExpiration("12/28");
            carte.setCcv("123");
        } catch (IllegalArgumentException e) {
            logger.error("Erreur setup carte : {}", e.getMessage());
            return;
        }

        try {
            logger.info("\n[TEST 1.1] Recherche offres (Valide)");
            DemandeOffre demandeOk = new DemandeOffre();
            demandeOk.setNomVille(villeTest);
            demandeOk.setDateDebut(dateDebutStr);
            demandeOk.setDateFin(dateFinStr);
            demandeOk.setPrixMin(0f);
            demandeOk.setPrixMax(5000f);
            demandeOk.setEtoileMin(1);
            demandeOk.setNbrPersonnes(nbrPersonnesTest);

            List<Offre> offres = agenceService.searchAvailableOffers(demandeOk);
            if (offres == null || offres.isEmpty()) {
                logger.warn("Résultat 1.1: Aucune offre trouvée (Test peut échouer si BD vide).");
            } else {
                logger.info("SUCCÈS 1.1: {} offre(s) trouvée(s).", offres.size());

                offres.forEach(offre -> {
                    String prixLog = String.format("Prix final: %.2f €", offre.getPrixFinal());
                    if (offre.getPourcentageReduction() > 0) {
                        prixLog += String.format(" (Base: %.2f €, Réduc: %.0f%%)",
                                offre.getPrixBase(), offre.getPourcentageReduction() * 100);
                    }
                    logger.info("     -> Hôtel: {}, {}, Lits: {}",
                            offre.getNomHotel(), prixLog, offre.getNombreLits());
                });

                idOffrePourTests = offres.get(0).getId();
                logger.info("   -> Utilisation Offre ID: {}", idOffrePourTests);
            }
        } catch (Exception e) {
            logger.error("ERREUR 1.1: {}", e.getMessage());
        }

        try {
            logger.info("\n[TEST 1.2] Recherche offres (Dates invalides)");
            DemandeOffre demandeDateKo = new DemandeOffre();
            demandeDateKo.setNomVille(villeTest);
            demandeDateKo.setDateDebut(dateFinStr);
            demandeDateKo.setDateFin(dateDebutStr);
            demandeDateKo.setPrixMin(0f);
            demandeDateKo.setPrixMax(5000f);
            demandeDateKo.setEtoileMin(1);
            demandeDateKo.setNbrPersonnes(nbrPersonnesTest);

            agenceService.searchAvailableOffers(demandeDateKo);
            logger.error("ERREUR 1.2 : Recherche (dates KO) aurait dû échouer");
        } catch (Exception e) {
            logger.info("SUCCÈS 1.2 : Échec attendu (dates KO) : {}", e.getMessage());
        }

        try {
            logger.info("\n[TEST 1.3] Recherche offres (Ville inconnue)");
            DemandeOffre demandeVilleKo = new DemandeOffre();
            demandeVilleKo.setNomVille("VilleInexistante123");
            demandeVilleKo.setDateDebut(dateDebutStr);
            demandeVilleKo.setDateFin(dateFinStr);
            demandeVilleKo.setPrixMin(0f);
            demandeVilleKo.setPrixMax(5000f);
            demandeVilleKo.setEtoileMin(1);
            demandeVilleKo.setNbrPersonnes(nbrPersonnesTest);

            List<Offre> offresKo = agenceService.searchAvailableOffers(demandeVilleKo);
            if (offresKo == null || offresKo.isEmpty()) {
                logger.info("SUCCÈS 1.3 : Aucune offre trouvée (ville KO)");
            } else {
                logger.warn("Résultat 1.3 : {} offre(s) trouvée(s) (ville KO)", offresKo.size());
            }
        } catch (Exception e) {
            logger.error("ERREUR 1.3 : {}", e.getMessage());
        }

        if (idOffrePourTests == null) {
            logger.error("[STOP] Tests dépendants annulés (aucune offre trouvée)");
            return;
        }

        try {
            logger.info("\n[TEST 2.1] Réservation (Valide)");
            DemandeReservation resOk = new DemandeReservation();
            resOk.setNom(nomTest);
            resOk.setPrenom(prenomTest);
            resOk.setNumeroTelephone("0102030405");
            resOk.setCarteCredit(carte);
            resOk.setOffreId(idOffrePourTests);

            reservationIdPourTests = agenceService.bookRoom(resOk);
            logger.info("SUCCÈS 2.1 : Réservation OK (ID: {})", reservationIdPourTests);
        } catch (Exception e) {
            logger.error("ERREUR 2.1: Résa valide échouée : {}", e.getMessage());
        }

        try {
            logger.info("\n[TEST 2.2] Réservation (Offre ID KO)");
            DemandeReservation resOffreKo = new DemandeReservation();
            resOffreKo.setNom(nomTest);
            resOffreKo.setPrenom(prenomTest);
            resOffreKo.setNumeroTelephone("0102030405");
            resOffreKo.setCarteCredit(carte);
            resOffreKo.setOffreId(UUID.randomUUID().toString());

            agenceService.bookRoom(resOffreKo);
            logger.error("ERREUR 2.2 : Résa (Offre ID KO) aurait dû échouer");
        } catch (Exception e) {
            logger.info("SUCCÈS 2.2 : Échec attendu (Offre ID KO) : {}", e.getMessage());
        }

        try {
            logger.info("\n[TEST 2.3] Réservation (Conflit / Duplicata)");
            DemandeReservation resOk = new DemandeReservation();
            resOk.setNom(nomTest);
            resOk.setPrenom(prenomTest);
            resOk.setNumeroTelephone("0102030405");
            resOk.setCarteCredit(carte);
            resOk.setOffreId(idOffrePourTests);

            agenceService.bookRoom(resOk);
            logger.error("ERREUR 2.3 : Résa (Conflit) aurait dû échouer");
        } catch (Exception e) {
            logger.info("SUCCÈS 2.3 : Échec attendu (Conflit) : {}", e.getMessage());
        }

        if (reservationIdPourTests == null) {
            logger.error("[STOP] Tests dépendants annulés (réservation 2.1 échouée)");
            return;
        }

        try {
            logger.info("\n[TEST 3.1] GetReservation (ID Valide)");
            DetailsReservation detail = agenceService.findReservationById(reservationIdPourTests);
            logger.info("SUCCÈS 3.1 : Résa trouvée: Hôtel {}, Client {} {}", detail.getNomHotel(), detail.getPrenom(),
                    detail.getNom());
        } catch (Exception e) {
            logger.error("ERREUR 3.1 : GetResa (ID Valide) échouée : {}", e.getMessage());
        }

        try {
            logger.info("\n[TEST 3.2] GetReservation (ID KO)");
            agenceService.findReservationById(UUID.randomUUID().toString());
            logger.error("ERREUR 3.2 : GetResa (ID KO) aurait dû échouer");
        } catch (Exception e) {
            logger.info("SUCCÈS 3.2 : Échec attendu (ID KO) : {}", e.getMessage());
        }

        try {
            logger.info("\n[TEST 4.1] GetReservations (Client Valide)");
            List<DetailsReservation> liste = agenceService.findReservationsByGuest(nomTest, prenomTest);
            if (liste == null || liste.isEmpty()) {
                logger.error("ERREUR 4.1 : GetReservations (Client Valide) n'a rien retourné");
            } else {
                logger.info("SUCCÈS 4.1 : {} résa(s) trouvée(s) pour {} {}", liste.size(), prenomTest, nomTest);
            }
        } catch (Exception e) {
            logger.error("ERREUR 4.1 : GetReservations (Client Valide) échouée : {}", e.getMessage());
        }

        try {
            logger.info("\n[TEST 4.2] GetReservations (Client KO)");
            List<DetailsReservation> listeKo = agenceService.findReservationsByGuest("Inconnu", "Client");
            if (listeKo == null || listeKo.isEmpty()) {
                logger.error("ERREUR 4.2 : Aucune résa trouvée (Client KO)");
            } else {
                logger.error("ERREUR 4.2 : {} résa(s) trouvée(s) (Client KO)", listeKo.size());
            }
        } catch (Exception e) {
            logger.info("SUCCÈS 4.2 : Aucune résa trouvée (Client KO) : {}", e.getMessage());
        }

        String dateDebutModifCourtStr = dateDebutTest.toString();
        String dateFinModifCourtStr = dateDebutTest.plusDays(1).toString();
        ReponsePreUpdate devisCourt = null;

        try {
            logger.info("\n[TEST 5.1] PreUpdate (Valide - Remboursement)");
            DemandePreUpdate preOk = new DemandePreUpdate();
            preOk.setReservationId(reservationIdPourTests);
            preOk.setNom(nomTest);
            preOk.setPrenom(prenomTest);
            preOk.setDateDebut(dateDebutModifCourtStr);
            preOk.setDateFin(dateFinModifCourtStr);
            preOk.setNbrPersonnes(nbrPersonnesTest);

            devisCourt = agenceService.checkReservationModification(preOk);

            if (devisCourt.getDifference() < 0) {
                logger.info("SUCCÈS 5.1 : Devis (Remboursement) OK. Diff: {} €", devisCourt.getDifference());
            } else {
                logger.error("ERREUR 5.1 : Devis (Remboursement) Différence non-négative: {}", devisCourt.getDifference());
            }
        } catch (Exception e) {
            logger.error("ERREUR 5.1 : PreUpdate (Remboursement) échoué : {}", e.getMessage());
        }

        try {
            logger.info("\n[TEST 5.2] Update (Valide - Remboursement)");
            DemandeUpdate updateOk = new DemandeUpdate();
            updateOk.setReservationId(reservationIdPourTests);
            updateOk.setNom(nomTest);
            updateOk.setPrenom(prenomTest);
            updateOk.setDateDebut(dateDebutModifCourtStr);
            updateOk.setDateFin(dateFinModifCourtStr);
            updateOk.setNbrPersonnes(nbrPersonnesTest);
            updateOk.setCarteCredit(null);

            agenceService.applyReservationModification(updateOk);
            logger.info("SUCCÈS 5.2 : Update (Remboursement) OK");
        } catch (Exception e) {
            logger.error("ERREUR 5.2 : Update (Remboursement) échoué : {}", e.getMessage());
        }

        String dateDebutModifLongStr = dateDebutTest.toString();
        String dateFinModifLongStr = dateDebutTest.plusDays(5).toString();
        ReponsePreUpdate devisLong = null;

        try {
            logger.info("\n[TEST 5.3] PreUpdate (Valide - Supplément)");
            DemandePreUpdate preOkLong = new DemandePreUpdate();
            preOkLong.setReservationId(reservationIdPourTests);
            preOkLong.setNom(nomTest);
            preOkLong.setPrenom(prenomTest);
            preOkLong.setDateDebut(dateDebutModifLongStr);
            preOkLong.setDateFin(dateFinModifLongStr);
            preOkLong.setNbrPersonnes(nbrPersonnesTest);

            devisLong = agenceService.checkReservationModification(preOkLong);

            if (devisLong.getDifference() > 0) {
                logger.info("SUCCÈS 5.3 : Devis (Supplément) OK. Diff : {} €", devisLong.getDifference());
            } else {
                logger.error("ERREUR 5.3 : Devis (Supplément) Différence non-positive : {}", devisLong.getDifference());
            }
        } catch (Exception e) {
            logger.error("ERREUR 5.3 : PreUpdate (Supplément) échoué : {}", e.getMessage());
        }

        try {
            logger.info("\n[TEST 5.4] Update (KO - Carte Manquante)");
            DemandeUpdate updateKoCarte = new DemandeUpdate();
            updateKoCarte.setReservationId(reservationIdPourTests);
            updateKoCarte.setNom(nomTest);
            updateKoCarte.setPrenom(prenomTest);
            updateKoCarte.setDateDebut(dateDebutModifLongStr);
            updateKoCarte.setDateFin(dateFinModifLongStr);
            updateKoCarte.setNbrPersonnes(nbrPersonnesTest);
            updateKoCarte.setCarteCredit(null);

            agenceService.applyReservationModification(updateKoCarte);
            logger.error("ERREUR 5.4 : Update (Carte Manquante) aurait dû échouer");
        } catch (Exception e) {
            logger.info("SUCCÈS 5.4 : Échec attendu (Carte Manquante) : {}", e.getMessage());
        }

        try {
            logger.info("\n[TEST 5.5] Update (Valide - Supplément)");
            DemandeUpdate updateOkSupp = new DemandeUpdate();
            updateOkSupp.setReservationId(reservationIdPourTests);
            updateOkSupp.setNom(nomTest);
            updateOkSupp.setPrenom(prenomTest);
            updateOkSupp.setDateDebut(dateDebutModifLongStr);
            updateOkSupp.setDateFin(dateFinModifLongStr);
            updateOkSupp.setNbrPersonnes(nbrPersonnesTest);
            updateOkSupp.setCarteCredit(carte);

            agenceService.applyReservationModification(updateOkSupp);
            logger.info("SUCCÈS 5.5 : Update (Supplément) OK");
        } catch (Exception e) {
            logger.error("ERREUR 5.5 : Update (Supplément) échoué: {}", e.getMessage());
        }

        try {
            logger.info("\n[TEST 5.6] PreUpdate (KO - Client)");
            DemandePreUpdate preKoClient = new DemandePreUpdate();
            preKoClient.setReservationId(reservationIdPourTests);
            preKoClient.setNom("Mauvais");
            preKoClient.setPrenom("Nom");
            preKoClient.setDateDebut(dateDebutModifCourtStr);
            preKoClient.setDateFin(dateFinModifCourtStr);
            preKoClient.setNbrPersonnes(nbrPersonnesTest);

            agenceService.checkReservationModification(preKoClient);
            logger.error("ERREUR 5.6 : PreUpdate (KO Client) aurait dû échouer");
        } catch (Exception e) {
            logger.info("SUCCÈS 5.6 : Échec attendu (KO Client) : {}", e.getMessage());
        }

        try {
            logger.info("\n[TEST 5.7] PreUpdate (KO - Résa ID)");
            DemandePreUpdate preKoId = new DemandePreUpdate();
            preKoId.setReservationId(UUID.randomUUID().toString());
            preKoId.setNom(nomTest);
            preKoId.setPrenom(prenomTest);
            preKoId.setDateDebut(dateDebutModifCourtStr);
            preKoId.setDateFin(dateFinModifCourtStr);
            preKoId.setNbrPersonnes(nbrPersonnesTest);

            agenceService.checkReservationModification(preKoId);
            logger.error("ERREUR 5.7 : PreUpdate (KO Résa ID) aurait dû échouer");
        } catch (Exception e) {
            logger.info("SUCCÈS 5.7 : Échec attendu (KO Résa ID) : {}", e.getMessage());
        }

        try {
            logger.info("\n[TEST 6.1] DeleteReservation (Client KO)");
            agenceService.cancelReservation(reservationIdPourTests, "Mauvais", "Nom");
            logger.error("ERREUR 6.1 : Delete (Client KO) aurait dû échouer");
        } catch (Exception e) {
            logger.info("SUCCÈS 6.1 : Échec attendu (Client KO) : {}", e.getMessage());
        }

        try {
            logger.info("\n[TEST 6.2] DeleteReservation (Valide)");
            agenceService.cancelReservation(reservationIdPourTests, nomTest, prenomTest);
            logger.info("SUCCÈS 6.2 : Delete (Valide) OK");
        } catch (Exception e) {
            logger.error("ERREUR 6.2 : Delete (Valide) échoué : {}", e.getMessage());
        }

        try {
            logger.info("\n[TEST 6.3] DeleteReservation (ID KO / Déjà supprimé)");
            agenceService.cancelReservation(reservationIdPourTests, nomTest, prenomTest);
            logger.error("ERREUR 6.3 : Delete (ID KO) aurait dû échouer");
        } catch (Exception e) {
            logger.info("SUCCÈS 6.3 : Échec attendu (ID KO) : {}", e.getMessage());
        }

        logger.info("\n[CLIENT] Fin des tests");
    }
}