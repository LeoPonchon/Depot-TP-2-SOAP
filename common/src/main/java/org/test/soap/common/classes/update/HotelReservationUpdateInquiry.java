package org.test.soap.common.classes.update;

public class HotelReservationUpdateInquiry {
    private String reservationId;
    private String nom;
    private String prenom;
    private String dateDebut;
    private String dateFin;
    private int nbrPersonnes;
    private String token;

    public HotelReservationUpdateInquiry() {}

    public HotelReservationUpdateInquiry(String reservationId, String nom, String prenom, String dateDebut, String dateFin, int nbrPersonnes, String token) {
        this.reservationId = reservationId;
        this.nom = nom;
        this.prenom = prenom;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.nbrPersonnes = nbrPersonnes;
        this.token = token;
    }

    public static Builder builder() {
        return new Builder();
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

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public static final class Builder {
        private final HotelReservationUpdateInquiry instance = new HotelReservationUpdateInquiry();

        public Builder reservation(String id) {
            instance.setReservationId(id);
            return this;
        }

        public Builder client(String nom, String prenom) {
            instance.setNom(nom);
            instance.setPrenom(prenom);
            return this;
        }

        public Builder periode(String debut, String fin) {
            instance.setDateDebut(debut);
            instance.setDateFin(fin);
            return this;
        }

        public Builder personnes(int personnes) {
            instance.setNbrPersonnes(personnes);
            return this;
        }

        public Builder token(String token) {
            instance.setToken(token);
            return this;
        }

        public HotelReservationUpdateInquiry build() {
            return instance;
        }
    }
}
