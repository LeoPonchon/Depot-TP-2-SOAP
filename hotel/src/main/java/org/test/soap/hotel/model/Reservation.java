package org.test.soap.hotel.model;
import javax.persistence.*;
import java.time.LocalDate;

@Entity
public class Reservation {
    @Id
    private String id;

    @ManyToOne
    @JoinColumn(name = "chambre_id")
    private Chambre chambre;

    private String nomAgence;
    private String nom;
    private String prenom;
    private String numeroTelephone;
    private String tokenPaiement;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private int nombreNuits;
    private int nbrPersonnes;
    private float prixBase;
    private float prixFinal;
    private float pourcentageReduction;

    protected Reservation() {
    }

    public Reservation(String id, Chambre chambre, String nomAgence, String nom, String prenom, String numeroTelephone, String tokenPaiement, LocalDate dateDebut, LocalDate dateFin, int nombreNuits, int nbrPersonnes, float prixBase, float prixFinal, float pourcentageReduction) {
        this.id = id;
        this.chambre = chambre;
        this.nomAgence = nomAgence;
        this.nom = nom;
        this.prenom = prenom;
        this.numeroTelephone = numeroTelephone;
        this.tokenPaiement = tokenPaiement;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.nombreNuits = nombreNuits;
        this.nbrPersonnes = nbrPersonnes;
        this.prixBase = prixBase;
        this.prixFinal = prixFinal;
        this.pourcentageReduction = pourcentageReduction;
    }

    public void applyUpdate(LocalDate nouvelleDateDebut,
                            LocalDate nouvelleDateFin,
                            int nouvellesNuits,
                            int nouvellesPersonnes,
                            float nouveauPrix,
                            String nouveauToken) {
        this.dateDebut = nouvelleDateDebut;
        this.dateFin = nouvelleDateFin;
        this.nombreNuits = nouvellesNuits;
        this.nbrPersonnes = nouvellesPersonnes;
        this.prixFinal = nouveauPrix;
        this.tokenPaiement = nouveauToken;
    }

    public String getId() {
        return id;
    }

    public Chambre getChambre() {
        return chambre;
    }

    public String getNomAgence() {
        return nomAgence;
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

    public String getTokenPaiement() {
        return tokenPaiement;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public int getNombreNuits() {
        return nombreNuits;
    }

    public int getNbrPersonnes() {
        return nbrPersonnes;
    }

    public float getPrixBase() {
        return prixBase;
    }

    public float getPrixFinal() {
        return prixFinal;
    }

    public float getPourcentageReduction() {
        return pourcentageReduction;
    }
}