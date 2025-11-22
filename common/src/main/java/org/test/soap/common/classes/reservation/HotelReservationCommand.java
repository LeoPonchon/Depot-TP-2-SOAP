package org.test.soap.common.classes.reservation;

public class HotelReservationCommand {
    private String reservationId;
    private String nomAgence;
    private String nom;
    private String prenom;
    private String numeroTelephone;
    private String tokenPaiement;

    public HotelReservationCommand() {}

    public HotelReservationCommand(String reservationId, String nomAgence, String nom, String prenom, String numeroTelephone, String tokenPaiement) {
        this.reservationId = reservationId;
        this.nomAgence = nomAgence;
        this.nom = nom;
        this.prenom = prenom;
        this.numeroTelephone = numeroTelephone;
        this.tokenPaiement = tokenPaiement;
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

    public String getNomAgence() {
        return nomAgence;
    }

    public void setNomAgence(String nomAgence) {
        this.nomAgence = nomAgence;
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

    public String getTokenPaiement() {
        return tokenPaiement;
    }

    public void setTokenPaiement(String tokenPaiement) {
        this.tokenPaiement = tokenPaiement;
    }

    public static final class Builder {
        private final HotelReservationCommand instance = new HotelReservationCommand();

        public Builder reservationId(String id) {
            instance.setReservationId(id);
            return this;
        }

        public Builder agence(String nomAgence) {
            instance.setNomAgence(nomAgence);
            return this;
        }

        public Builder client(String nom, String prenom, String telephone) {
            instance.setNom(nom);
            instance.setPrenom(prenom);
            instance.setNumeroTelephone(telephone);
            return this;
        }

        public Builder token(String token) {
            instance.setTokenPaiement(token);
            return this;
        }

        public HotelReservationCommand build() {
            return instance;
        }
    }
}