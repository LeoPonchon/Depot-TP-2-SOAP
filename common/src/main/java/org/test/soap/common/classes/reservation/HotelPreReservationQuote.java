package org.test.soap.common.classes.reservation;

public class HotelPreReservationQuote {
    private String preReservationId;
    private float prixFinal;

    public HotelPreReservationQuote() {}

    public HotelPreReservationQuote(String preReservationId, float prixFinal) {
        this.preReservationId = preReservationId;
        this.prixFinal = prixFinal;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getPreReservationId() {
        return preReservationId;
    }

    public void setPreReservationId(String preReservationId) {
        this.preReservationId = preReservationId;
    }

    public float getPrixFinal() {
        return prixFinal;
    }

    public void setPrixFinal(float prixFinal) {
        this.prixFinal = prixFinal;
    }

    public static final class Builder {
        private final HotelPreReservationQuote instance = new HotelPreReservationQuote();

        public Builder identifiant(String id) {
            instance.setPreReservationId(id);
            return this;
        }

        public Builder prix(float prixFinal) {
            instance.setPrixFinal(prixFinal);
            return this;
        }

        public HotelPreReservationQuote build() {
            return instance;
        }
    }
}