package org.test.soap.common.classes.offre;

public class HotelOfferSearchRequest {
    String dateDebut;
    String dateFin;
    float prixMin;
    float prixMax;
    int nbrPersonnes;
    String token;

    public HotelOfferSearchRequest() {}

    public HotelOfferSearchRequest(String dateDebut, String dateFin, float prixMin, float prixMax, int nbrPersonnes) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.prixMin = prixMin;
        this.prixMax = prixMax;
        this.nbrPersonnes = nbrPersonnes;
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

    public float getPrixMin() {
        return prixMin;
    }

    public void setPrixMin(float prixMin) {
        this.prixMin = prixMin;
    }

    public float getPrixMax() {
        return prixMax;
    }

    public void setPrixMax(float prixMax) {
        this.prixMax = prixMax;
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
        private final HotelOfferSearchRequest instance = new HotelOfferSearchRequest();

        public Builder between(String debut, String fin) {
            instance.setDateDebut(debut);
            instance.setDateFin(fin);
            return this;
        }

        public Builder budget(float min, float max) {
            instance.setPrixMin(min);
            instance.setPrixMax(max);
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

        public HotelOfferSearchRequest build() {
            return instance;
        }
    }
}
