package org.test.soap.common.classes.getter;

public class PartnerHotelDetailsRecord {
    private String nom;
    private String ville;
    private String marque;
    private String pays;
    private String adresse;
    private String coordonneesGps;
    private int etoile;
    private String token;

    public PartnerHotelDetailsRecord() {}

    public PartnerHotelDetailsRecord(String nom, String ville, String marque, String pays, String adresse, String coordonneesGps, int etoile, String token) {
        this.nom = nom;
        this.ville = ville;
        this.marque = marque;
        this.pays = pays;
        this.adresse = adresse;
        this.coordonneesGps = coordonneesGps;
        this.etoile = etoile;
        this.token = token;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getPays() {
        return pays;
    }

    public void setPays(String pays) {
        this.pays = pays;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getCoordonneesGps() {
        return coordonneesGps;
    }

    public void setCoordonneesGps(String coordonneesGps) {
        this.coordonneesGps = coordonneesGps;
    }

    public int getEtoile() {
        return etoile;
    }

    public void setEtoile(int etoile) {
        this.etoile = etoile;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public static final class Builder {
        private final PartnerHotelDetailsRecord instance = new PartnerHotelDetailsRecord();

        private Builder() {}

        public Builder withNom(String nom) {
            instance.setNom(nom);
            return this;
        }

        public Builder withVille(String ville) {
            instance.setVille(ville);
            return this;
        }

        public Builder withMarque(String marque) {
            instance.setMarque(marque);
            return this;
        }

        public Builder withPays(String pays) {
            instance.setPays(pays);
            return this;
        }

        public Builder withAdresse(String adresse) {
            instance.setAdresse(adresse);
            return this;
        }

        public Builder withCoordonnees(String coordonnees) {
            instance.setCoordonneesGps(coordonnees);
            return this;
        }

        public Builder withEtoiles(int etoiles) {
            instance.setEtoile(etoiles);
            return this;
        }

        public Builder withToken(String token) {
            instance.setToken(token);
            return this;
        }

        public PartnerHotelDetailsRecord build() {
            return instance;
        }
    }
}
