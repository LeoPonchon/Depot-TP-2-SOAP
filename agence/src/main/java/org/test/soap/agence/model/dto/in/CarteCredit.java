package org.test.soap.agence.model.dto.in;

public class CarteCredit {
    private String numero;
    private String dateExpiration;
    private String nom;
    private String ccv;

    public static CarteCredit builder() {
        return new CarteCredit();
    }

    public CarteCredit withNumero(String numero) {
        setNumero(numero);
        return this;
    }

    public CarteCredit withDateExpiration(String dateExpiration) {
        setDateExpiration(dateExpiration);
        return this;
    }

    public CarteCredit withNom(String nom) {
        setNom(nom);
        return this;
    }

    public CarteCredit withCcv(String ccv) {
        setCcv(ccv);
        return this;
    }

    public void setNumero(String numero) {
        if (numero == null || !numero.matches("\\d{16}")) {
            throw new IllegalArgumentException("Le numéro de carte doit être constitué de 16 chiffres");
        }
        this.numero = numero;
    }

    public void setDateExpiration(String dateExpiration) {
        if (dateExpiration == null || !dateExpiration.matches("(0[1-9]|1[0-2])/\\d{2}")) {
            throw new IllegalArgumentException("La date d'expiration doit avoir le format MM/AA");
        }
        this.dateExpiration = dateExpiration;
    }

    public void setNom(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Nom invalide");
        }
        this.nom = nom.trim();
    }

    public void setCcv(String ccv) {
        if (ccv == null || !ccv.matches("\\d{3}")) {
            throw new IllegalArgumentException("Le code de sécurité doit être constitué de 3 chiffres");
        }
        this.ccv = ccv;
    }

    public String getNumero() {
        return numero;
    }

    public String getDateExpiration() {
        return dateExpiration;
    }

    public String getNom() {
        return nom;
    }

    public String getCcv() {
        return ccv;
    }
}
