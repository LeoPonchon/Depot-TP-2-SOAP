package org.test.soap.agence.model.dto.out;

public class Offre {
    private String id;
    private String nomAgence;
    private String nomHotel;
    private String adresse;
    private String ville;
    private String pays;
    private String coordonneesGps;
    private String dateDebut;
    private String dateFin;
    private String numeroChambre;
    private int nbrPersonnes;
    private int nombreLits;
    private int nombreNuits;
    private float superficie;
    private boolean terrasse;
    private int etoiles;
    private float prixBase;
    private float prixFinal;
    private float pourcentageReduction;
    private String imageUrl;

    public static Offre nouvelleOffre() {
        return new Offre();
    }

    public Offre identifiant(String id) {
        this.id = id;
        return this;
    }

    public Offre descriptionAgence(String nomAgence) {
        this.nomAgence = nomAgence;
        return this;
    }

    public Offre descriptionHotel(String nomHotel, String adresse, String ville, String pays, String coordonneesGps, int etoiles) {
        this.nomHotel = nomHotel;
        this.adresse = adresse;
        this.ville = ville;
        this.pays = pays;
        this.coordonneesGps = coordonneesGps;
        this.etoiles = etoiles;
        return this;
    }

    public Offre descriptionChambre(String numero, int lits, float superficie, boolean terrasse) {
        this.numeroChambre = numero;
        this.nombreLits = lits;
        this.superficie = superficie;
        this.terrasse = terrasse;
        return this;
    }

    public Offre descriptionSejour(String dateDebut, String dateFin, int nuits, int personnes) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.nombreNuits = nuits;
        this.nbrPersonnes = personnes;
        return this;
    }

    public Offre tarification(float prixBase, float prixFinal, float pourcentage, String imageUrl) {
        this.prixBase = prixBase;
        this.prixFinal = prixFinal;
        this.pourcentageReduction = pourcentage;
        this.imageUrl = imageUrl;
        return this;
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

    public String getNomHotel() {
        return nomHotel;
    }

    public void setNomHotel(String nomHotel) {
        this.nomHotel = nomHotel;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getPays() {
        return pays;
    }

    public void setPays(String pays) {
        this.pays = pays;
    }

    public String getCoordonneesGps() {
        return coordonneesGps;
    }

    public void setCoordonneesGps(String coordonneesGps) {
        this.coordonneesGps = coordonneesGps;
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

    public String getNumeroChambre() {
        return numeroChambre;
    }

    public void setNumeroChambre(String numeroChambre) {
        this.numeroChambre = numeroChambre;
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

    public int getEtoiles() {
        return etoiles;
    }

    public void setEtoiles(int etoiles) {
        this.etoiles = etoiles;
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
}
