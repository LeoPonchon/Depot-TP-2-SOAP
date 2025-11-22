package org.test.soap.common.classes.reservation;

public class HotelPreReservationRequest {
    private String dateDebut;
    private String dateFin;
    private int nbrPersonnes;
    private String chambreId;
    private String token;

    public HotelPreReservationRequest() {}

    public HotelPreReservationRequest(String dateDebut, String dateFin, int nbrPersonnes, String chambreId, String token) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.nbrPersonnes = nbrPersonnes;
        this.chambreId = chambreId;
        this.token = token;
    }

    public static Builder builder() {
        return new Builder();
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

    public String getChambreId() {
        return chambreId;
    }

    public void setChambreId(String chambreId) {
        this.chambreId = chambreId;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public static final class Builder {
        private final HotelPreReservationRequest instance = new HotelPreReservationRequest();

        public Builder periode(String debut, String fin) {
            instance.setDateDebut(debut);
            instance.setDateFin(fin);
            return this;
        }

        public Builder personnes(int personnes) {
            instance.setNbrPersonnes(personnes);
            return this;
        }

        public Builder chambre(String chambreId) {
            instance.setChambreId(chambreId);
            return this;
        }

        public Builder token(String token) {
            instance.setToken(token);
            return this;
        }

        public HotelPreReservationRequest build() {
            return instance;
        }
    }
}
