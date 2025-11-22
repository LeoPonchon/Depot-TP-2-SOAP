package org.test.soap.agence.model.entity;
import org.test.soap.common.classes.getter.PartnerHotelDetailsRecord;
import javax.persistence.*;

@Entity
public class HotelPartenaire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(unique = true, nullable = false)
    private String url;

    private String nom;
    private String marque;
    private String pays;
    private String ville;
    private String adresse;
    private String coordonneesGps;
    private int etoile;
    private String token;

    protected HotelPartenaire() {
        // requis par JPA
    }

    public HotelPartenaire(String url) {
        this.url = url;
    }

    public static HotelPartenaire fromUrl(String url) {
        return new HotelPartenaire(url);
    }

    public HotelPartenaire applyMetadata(PartnerHotelDetailsRecord details) {
        this.nom = details.getNom();
        this.marque = details.getMarque();
        this.pays = details.getPays();
        this.ville = details.getVille();
        this.adresse = details.getAdresse();
        this.coordonneesGps = details.getCoordonneesGps();
        this.etoile = details.getEtoile();
        this.token = details.getToken();
        return this;
    }

    public int getId() {
        return id;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getPays() {
        return pays;
    }

    public void setPays(String pays) {
        this.pays = pays;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getCoordonneesGps() {
        return coordonneesGps;
    }

    public void setCoordonneesGps(String coordonneesGps) {
        this.coordonneesGps = coordonneesGps;
    }

    public int getEtoile() {
        return etoile;
    }

    public void setEtoile(int etoile) {
        this.etoile = etoile;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
