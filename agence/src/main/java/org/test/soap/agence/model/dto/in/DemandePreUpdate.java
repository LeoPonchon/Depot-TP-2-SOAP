package org.test.soap.agence.model.dto.in;

public class DemandePreUpdate {
    private String reservationId;
    private String nom;
    private String prenom;
    private String dateDebut;
    private String dateFin;
    private int nbrPersonnes;

    public static DemandePreUpdate nouvelleDemande() {
        return new DemandePreUpdate();
    }

    public DemandePreUpdate withReservation(String reservationId) {
        this.reservationId = reservationId;
        return this;
    }

    public DemandePreUpdate withIdentite(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
        return this;
    }

    public DemandePreUpdate withPeriode(String debut, String fin) {
        this.dateDebut = debut;
        this.dateFin = fin;
        return this;
    }

    public DemandePreUpdate withPersonnes(int personnes) {
        this.nbrPersonnes = personnes;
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
}
