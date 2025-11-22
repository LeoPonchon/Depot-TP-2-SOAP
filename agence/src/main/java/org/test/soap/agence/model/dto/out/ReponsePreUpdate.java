package org.test.soap.agence.model.dto.out;

public class ReponsePreUpdate {
    private float nouveauPrix;
    private float difference;

    public static ReponsePreUpdate of(float nouveauPrix, float difference) {
        ReponsePreUpdate reponse = new ReponsePreUpdate();
        reponse.nouveauPrix = nouveauPrix;
        reponse.difference = difference;
        return reponse;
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

    public boolean isSuppletif() {
        return difference > 0;
    }
}