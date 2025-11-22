package org.test.soap.agence.model.entity;
import javax.persistence.*;

@Entity
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nom;
    private String prenom;
    private String numeroTelephone;

    protected Client() {
    }

    private Client(String nom, String prenom, String numeroTelephone) {
        this.nom = nom;
        this.prenom = prenom;
        this.numeroTelephone = numeroTelephone;
    }

    public static Client create(String nom, String prenom, String numeroTelephone) {
        return new Client(nom, prenom, numeroTelephone);
    }

    public Client updateTelephone(String nouveauNumero) {
        this.numeroTelephone = nouveauNumero;
        return this;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getNumeroTelephone() {
        return numeroTelephone;
    }
}