package org.test.soap.hotel.model;
import org.hibernate.annotations.GenericGenerator;
import javax.persistence.*;
import java.util.List;

@Entity
public class Chambre {
    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(unique = true)
    private String numero;

    private int nombreLits;
    private float prixParNuit;
    private float superficie;
    private boolean terrasse;
    private String imageUrl;

    @OneToMany(mappedBy = "chambre", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Reservation> reservations;

    protected Chambre() {
    }

    public Chambre(String numero, int nombreLits, float prixParNuit, float superficie, boolean terrasse, String imageUrl) {
        this.numero = numero;
        this.nombreLits = nombreLits;
        this.prixParNuit = prixParNuit;
        this.superficie = superficie;
        this.terrasse = terrasse;
        this.imageUrl = imageUrl;
    }

    public String getId() {
        return id;
    }

    public String getNumero() {
        return numero;
    }

    public int getNombreLits() {
        return nombreLits;
    }

    public float getPrixParNuit() {
        return prixParNuit;
    }

    public float getSuperficie() {
        return superficie;
    }

    public boolean isTerrasse() {
        return terrasse;
    }

    public String getImageUrl() {
        return imageUrl;
    }
}
