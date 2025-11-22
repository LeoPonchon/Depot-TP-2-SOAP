package org.test.soap.hotel.model;
import org.hibernate.annotations.GenericGenerator;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class AgencePartenaire {
    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String token;

    @Column(unique = true)
    private String nom;

    private String motDePasse;
    private float reduction;

    protected AgencePartenaire() {
    }

    public AgencePartenaire(String nom, String motDePasse, float reduction) {
        this.nom = nom;
        this.motDePasse = motDePasse;
        this.reduction = reduction;
    }

    public boolean matchesCredentials(String password) {
        return this.motDePasse != null && this.motDePasse.equals(password);
    }

    public String getToken() {
        return token;
    }

    public String getNom() {
        return nom;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public float getReduction() {
        return reduction;
    }
}
