package org.test.soap.common.classes.update;

public class HotelReservationUpdateQuote {
    private float nouveauPrix;
    private float difference;

    public HotelReservationUpdateQuote() {}

    public HotelReservationUpdateQuote(float nouveauPrix, float difference) {
        this.nouveauPrix = nouveauPrix;
        this.difference = difference;
    }

    public static Builder builder() {
        return new Builder();
    }

    public float getNouveauPrix() {
        return nouveauPrix;
    }

    public void setNouveauPrix(float nouveauPrix) {
        this.nouveauPrix = nouveauPrix;
    }

    public float getDifference() {
        return difference;
    }

    public void setDifference(float difference) {
        this.difference = difference;
    }

    public boolean hasSupplement() {
        return difference > 0;
    }

    public static final class Builder {
        private final HotelReservationUpdateQuote instance = new HotelReservationUpdateQuote();

        public Builder nouveauPrix(float prix) {
            instance.setNouveauPrix(prix);
            return this;
        }

        public Builder difference(float difference) {
            instance.setDifference(difference);
            return this;
        }

        public HotelReservationUpdateQuote build() {
            return instance;
        }
    }
}
