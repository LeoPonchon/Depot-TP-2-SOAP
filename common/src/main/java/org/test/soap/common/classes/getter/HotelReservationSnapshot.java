package org.test.soap.common.classes.getter;

public class HotelReservationSnapshot {
    private String id;
    private String nomAgence;
    private String nom;
    private String prenom;
    private String numeroChambre;
    private float superficie;
    private boolean terrasse;
    private int nbrPersonnes;
    private int nombreLits;
    private int nombreNuits;
    private String dateDebut;
    private String dateFin;
    private float prixBase;
    private float prixFinal;
    private float pourcentageReduction;
    private String imageUrl;

    public HotelReservationSnapshot() {}

    public HotelReservationSnapshot(String id, String nomAgence, String nom, String prenom, String numeroChambre, float superficie, boolean terrasse, int nbrPersonnes, int nombreLits, int nombreNuits, String dateDebut, String dateFin, float prixBase, float prixFinal, float pourcentageReduction, String imageUrl) {
        this.id = id;
        this.nomAgence = nomAgence;
        this.nom = nom;
        this.prenom = prenom;
        this.numeroChambre = numeroChambre;
        this.superficie = superficie;
        this.terrasse = terrasse;
        this.nbrPersonnes = nbrPersonnes;
        this.nombreLits = nombreLits;
        this.nombreNuits = nombreNuits;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.prixBase = prixBase;
        this.prixFinal = prixFinal;
        this.pourcentageReduction = pourcentageReduction;
        this.imageUrl = imageUrl;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public String getNumeroChambre() {
        return numeroChambre;
    }

    public void setNumeroChambre(String numeroChambre) {
        this.numeroChambre = numeroChambre;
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

    public int getNbrPersonnes() {
        return nbrPersonnes;
    }

    public void setNbrPersonnes(int nbrPersonnes) {
        this.nbrPersonnes = nbrPersonnes;
    }

    public int getNombreLits() {
        return nombreLits;
    }

    public void setNombreLits(int nombreLits) {
        this.nombreLits = nombreLits;
    }

    public int getNombreNuits() {
        return nombreNuits;
    }

    public void setNombreNuits(int nombreNuits) {
        this.nombreNuits = nombreNuits;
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
        private final HotelReservationSnapshot instance = new HotelReservationSnapshot();

        private Builder() {}

        public Builder withId(String id) {
            instance.setId(id);
            return this;
        }

        public Builder withNomAgence(String nomAgence) {
            instance.setNomAgence(nomAgence);
            return this;
        }

        public Builder withClient(String nom, String prenom) {
            instance.setNom(nom);
            instance.setPrenom(prenom);
            return this;
        }

        public Builder withChambre(String numero, float superficie, boolean terrasse, int lits) {
            instance.setNumeroChambre(numero);
            instance.setSuperficie(superficie);
            instance.setTerrasse(terrasse);
            instance.setNombreLits(lits);
            return this;
        }

        public Builder withSejour(int personnes, int nuits, String dateDebut, String dateFin) {
            instance.setNbrPersonnes(personnes);
            instance.setNombreNuits(nuits);
            instance.setDateDebut(dateDebut);
            instance.setDateFin(dateFin);
            return this;
        }

        public Builder withTarif(float prixBase, float prixFinal, float reduction, String imageUrl) {
            instance.setPrixBase(prixBase);
            instance.setPrixFinal(prixFinal);
            instance.setPourcentageReduction(reduction);
            instance.setImageUrl(imageUrl);
            return this;
        }

        public HotelReservationSnapshot build() {
            return instance;
        }
    }
}
