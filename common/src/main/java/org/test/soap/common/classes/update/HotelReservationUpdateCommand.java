package org.test.soap.common.classes.update;

public class HotelReservationUpdateCommand {
    private String reservationId;
    private String nom;
    private String prenom;
    private String dateDebut;
    private String dateFin;
    private int nbrPersonnes;
    private String tokenPaiement;
    private String token;

    public HotelReservationUpdateCommand() {}

    public HotelReservationUpdateCommand(String reservationId, String nom, String prenom, String dateDebut, String dateFin, int nbrPersonnes, String tokenPaiement, String token) {
        this.reservationId = reservationId;
        this.nom = nom;
        this.prenom = prenom;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.nbrPersonnes = nbrPersonnes;
        this.tokenPaiement = tokenPaiement;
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

    public String getTokenPaiement() {
        return tokenPaiement;
    }

    public void setTokenPaiement(String tokenPaiement) {
        this.tokenPaiement = tokenPaiement;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public static final class Builder {
        private final HotelReservationUpdateCommand instance = new HotelReservationUpdateCommand();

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

        public Builder tokens(String paiement, String authToken) {
            instance.setTokenPaiement(paiement);
            instance.setToken(authToken);
            return this;
        }

        public HotelReservationUpdateCommand build() {
            return instance;
        }
    }
}
