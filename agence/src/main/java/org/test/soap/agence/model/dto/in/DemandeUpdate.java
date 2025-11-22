package org.test.soap.agence.model.dto.in;

public class DemandeUpdate {
    private String reservationId;
    private String nom;
    private String prenom;
    private String dateDebut;
    private String dateFin;
    private int nbrPersonnes;
    private CarteCredit carteCredit;

    public static DemandeUpdate creer() {
        return new DemandeUpdate();
    }

    public DemandeUpdate withReservation(String reservationId) {
        this.reservationId = reservationId;
        return this;
    }

    public DemandeUpdate withIdentite(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
        return this;
    }

    public DemandeUpdate withPeriode(String debut, String fin) {
        this.dateDebut = debut;
        this.dateFin = fin;
        return this;
    }

    public DemandeUpdate withPersonnes(int personnes) {
        this.nbrPersonnes = personnes;
        return this;
    }

    public DemandeUpdate withCarte(CarteCredit carteCredit) {
        this.carteCredit = carteCredit;
        return this;
    }

    public String getReservationId() {
        return reservationId;
    }

    public void setReservationId(String reservationId) {
        this.reservationId = reservationId;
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

    public String getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(String dateDebut) {
        this.dateDebut = dateDebut;
    }

    public String getDateFin() {
        return dateFin;
    }

    public void setDateFin(String dateFin) {
        this.dateFin = dateFin;
    }

    public int getNbrPersonnes() {
        return nbrPersonnes;
    }

    public void setNbrPersonnes(int nbrPersonnes) {
        this.nbrPersonnes = nbrPersonnes;
    }

    public CarteCredit getCarteCredit() {
        return carteCredit;
    }

    public void setCarteCredit(CarteCredit carteCredit) {
        this.carteCredit = carteCredit;
    }
}
