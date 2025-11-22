package org.test.soap.agence.model.dto.in;

public class DemandeOffre {
    private String nomVille;
    private String dateDebut;
    private String dateFin;
    private float prixMin;
    private float prixMax;
    private int etoileMin;
    private int nbrPersonnes;

    public static DemandeOffre nouvelleDemande() {
        return new DemandeOffre();
    }

    public DemandeOffre withVille(String ville) {
        this.nomVille = ville;
        return this;
    }

    public DemandeOffre withPeriode(String debut, String fin) {
        this.dateDebut = debut;
        this.dateFin = fin;
        return this;
    }

    public DemandeOffre withBudget(float min, float max) {
        this.prixMin = min;
        this.prixMax = max;
        return this;
    }

    public DemandeOffre withEtoiles(int etoiles) {
        this.etoileMin = etoiles;
        return this;
    }

    public DemandeOffre withPersonnes(int personnes) {
        this.nbrPersonnes = personnes;
        return this;
    }

    public String getNomVille() {
        return nomVille;
    }

    public void setNomVille(String nomVille) {
        this.nomVille = nomVille;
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

    public int getEtoileMin() {
        return etoileMin;
    }

    public void setEtoileMin(int etoileMin) {
        this.etoileMin = etoileMin;
    }

    public int getNbrPersonnes() {
        return nbrPersonnes;
    }

    public void setNbrPersonnes(int nbrPersonnes) {
        this.nbrPersonnes = nbrPersonnes;
    }
}
