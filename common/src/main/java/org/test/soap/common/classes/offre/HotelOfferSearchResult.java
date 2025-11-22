package org.test.soap.common.classes.offre;

public class HotelOfferSearchResult {
    private String idChambre;
    private String numero;
    private int nombreLitsProposes;
    private float superficie;
    private boolean terrasse;
    private float prixBase;
    private float prixFinal;
    private float pourcentageReduction;
    private String imageUrl;

    public HotelOfferSearchResult() {}

    public HotelOfferSearchResult(String idChambre, String numero, int nombreLitsProposes, float superficie, boolean terrasse, float prixBase, float prixFinal, float pourcentageReduction, String imageUrl) {
        this.idChambre = idChambre;
        this.numero = numero;
        this.nombreLitsProposes = nombreLitsProposes;
        this.superficie = superficie;
        this.terrasse = terrasse;
        this.prixBase = prixBase;
        this.prixFinal = prixFinal;
        this.pourcentageReduction = pourcentageReduction;
        this.imageUrl = imageUrl;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getIdChambre() {
        return idChambre;
    }

    public void setIdChambre(String idChambre) {
        this.idChambre = idChambre;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public int getNombreLitsProposes() {
        return nombreLitsProposes;
    }

    public void setNombreLitsProposes(int nombreLitsProposes) {
        this.nombreLitsProposes = nombreLitsProposes;
    }

    public float getSuperficie() {
        return superficie;
    }

    public void setSuperficie(float superficie) {
        this.superficie = superficie;
    }

    public boolean isTerrasse() {
        return terrasse;
    }

    public void setTerrasse(boolean terrasse) {
        this.terrasse = terrasse;
    }

    public float getPrixBase() {
        return prixBase;
    }

    public void setPrixBase(float prixBase) {
        this.prixBase = prixBase;
    }

    public float getPrixFinal() {
        return prixFinal;
    }

    public void setPrixFinal(float prixFinal) {
        this.prixFinal = prixFinal;
    }

    public float getPourcentageReduction() {
        return pourcentageReduction;
    }

    public void setPourcentageReduction(float pourcentageReduction) {
        this.pourcentageReduction = pourcentageReduction;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public static final class Builder {
        private final HotelOfferSearchResult instance = new HotelOfferSearchResult();

        public Builder chambre(String id, String numero, int lits, float superficie, boolean terrasse) {
            instance.setIdChambre(id);
            instance.setNumero(numero);
            instance.setNombreLitsProposes(lits);
            instance.setSuperficie(superficie);
            instance.setTerrasse(terrasse);
            return this;
        }

        public Builder tarifs(float prixBase, float prixFinal, float reduction) {
            instance.setPrixBase(prixBase);
            instance.setPrixFinal(prixFinal);
            instance.setPourcentageReduction(reduction);
            return this;
        }

        public Builder image(String url) {
            instance.setImageUrl(url);
            return this;
        }

        public HotelOfferSearchResult build() {
            return instance;
        }
    }
}
