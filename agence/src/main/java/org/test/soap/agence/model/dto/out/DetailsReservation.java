package org.test.soap.agence.model.dto.out;

public class DetailsReservation {
    private String id;
    private String nomAgence;
    private String nom;
    private String prenom;
    private String nomHotel;
    private String adresse;
    private String ville;
    private String pays;
    private String coordonneesGps;
    private int etoiles;
    private String numeroChambre;
    private int nbrPersonnes;
    private int nombreLits;
    private int nombreNuits;
    private float superficie;
    private boolean terrasse;
    private String dateDebut;
    private String dateFin;
    private float prixBase;
    private float prixFinal;
    private float pourcentageReduction;
    private String imageUrl;

    public static DetailsReservation builder() {
        return new DetailsReservation();
    }

    public DetailsReservation identifiants(String id, String nomAgence) {
        this.id = id;
        this.nomAgence = nomAgence;
        return this;
    }

    public DetailsReservation client(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
        return this;
    }

    public DetailsReservation hotel(String nomHotel, String adresse, String ville, String pays, String coordonneesGps, int etoiles) {
        this.nomHotel = nomHotel;
        this.adresse = adresse;
        this.ville = ville;
        this.pays = pays;
        this.coordonneesGps = coordonneesGps;
        this.etoiles = etoiles;
        return this;
    }

    public DetailsReservation chambre(String numero, int personnes, int lits, float superficie, boolean terrasse) {
        this.numeroChambre = numero;
        this.nbrPersonnes = personnes;
        this.nombreLits = lits;
        this.superficie = superficie;
        this.terrasse = terrasse;
        return this;
    }

    public DetailsReservation sejour(String dateDebut, String dateFin, int nuits) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.nombreNuits = nuits;
        return this;
    }

    public DetailsReservation prix(float base, float finalValue, float reduction, String imageUrl) {
        this.prixBase = base;
        this.prixFinal = finalValue;
        this.pourcentageReduction = reduction;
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

    public int getEtoiles() {
        return etoiles;
    }

    public void setEtoiles(int etoiles) {
        this.etoiles = etoiles;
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
}
