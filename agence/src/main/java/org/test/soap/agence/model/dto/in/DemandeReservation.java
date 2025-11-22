package org.test.soap.agence.model.dto.in;

public class DemandeReservation {
    private String nom;
    private String prenom;
    private String numeroTelephone;
    private CarteCredit carteCredit;
    private String offreId;

    public static DemandeReservation creer() {
        return new DemandeReservation();
    }

    public DemandeReservation withIdentite(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
        return this;
    }

    public DemandeReservation withContact(String numeroTelephone) {
        this.numeroTelephone = numeroTelephone;
        return this;
    }

    public DemandeReservation withPaiement(CarteCredit carte) {
        this.carteCredit = carte;
        return this;
    }

    public DemandeReservation targetingOffre(String offreId) {
        this.offreId = offreId;
        return this;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNumeroTelephone() {
        return numeroTelephone;
    }

    public void setNumeroTelephone(String numeroTelephone) {
        this.numeroTelephone = numeroTelephone;
    }

    public CarteCredit getCarteCredit() {
        return carteCredit;
    }

    public void setCarteCredit(CarteCredit carteCredit) {
        this.carteCredit = carteCredit;
    }

    public String getOffreId() {
        return offreId;
    }

    public void setOffreId(String offreId) {
        this.offreId = offreId;
    }
}
