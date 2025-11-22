package org.test.soap.hotel.model;
import javax.persistence.*;
import java.time.LocalDate;

@Entity
public class PreReservation {
    @Id
    private String id;

    @ManyToOne
    @JoinColumn(name = "chambre_id")
    private Chambre chambre;

    private LocalDate dateDebut;
    private LocalDate dateFin;
    private int nombreNuits;
    private int nbrPersonnes;
    private float prixBase;
    private float prixFinal;
    private float pourcentageReduction;
    private StatutPreReservation statut;

    protected PreReservation() {
    }

    public PreReservation(String id, Chambre chambre, LocalDate dateDebut, LocalDate dateFin, int nombreNuits, int nbrPersonnes, float prixBase, float prixFinal, float pourcentageReduction) {
        this.id = id;
        this.chambre = chambre;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.nombreNuits = nombreNuits;
        this.nbrPersonnes = nbrPersonnes;
        this.prixBase = prixBase;
        this.prixFinal = prixFinal;
        this.pourcentageReduction = pourcentageReduction;
        this.statut = StatutPreReservation.EN_ATTENTE;
    }

    public void confirmer() {
        this.statut = StatutPreReservation.CONFIRMEE;
    }

    public String getId() {
        return id;
    }

    public Chambre getChambre() {
        return chambre;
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

    public StatutPreReservation getStatut() {
        return statut;
    }
}
