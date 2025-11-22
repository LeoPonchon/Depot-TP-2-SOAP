package org.test.soap.hotel.service;
import org.springframework.util.StringUtils;

/**
 * Représente la configuration statique de l'hôtel courant exposé par ce module.
 * La classe est volontairement immuable (hors constructeur protégé réservé à Spring/JPA)
 * afin d'éviter toute modification accidentelle pendant le runtime.
 */
public class Hotel {
    private String formatedName;
    private String nom;
    private String marque;
    private String pays;
    private String ville;
    private String adresse;
    private String coordonneesGps;
    private int etoile;

    protected Hotel() {
        // utilisé uniquement par Spring lors de la création du bean
    }

    private Hotel(String formatedName, String nom, String marque, String pays, String ville, String adresse, String coordonneesGps, int etoile) {
        this.formatedName = formatedName;
        this.nom = nom;
        this.marque = marque;
        this.pays = pays;
        this.ville = ville;
        this.adresse = adresse;
        this.coordonneesGps = coordonneesGps;
        this.etoile = etoile;
    }

    public static Hotel of(String formatedName, String nom, String marque, String pays, String ville, String adresse, String coordonneesGps, int etoile) {
        if (!StringUtils.hasText(nom) || !StringUtils.hasText(ville)) {
            throw new IllegalArgumentException("Nom de l'hôtel et ville obligatoires");
        }
        return new Hotel(formatedName, nom, marque, pays, ville, adresse, coordonneesGps, etoile);
    }

    public String getFormatedName() {
        return formatedName;
    }

    public String getNom() {
        return nom;
    }

    public String getMarque() {
        return marque;
    }

    public String getPays() {
        return pays;
    }

    public String getVille() {
        return ville;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getCoordonneesGps() {
        return coordonneesGps;
    }

    public int getEtoile() {
        return etoile;
    }
}