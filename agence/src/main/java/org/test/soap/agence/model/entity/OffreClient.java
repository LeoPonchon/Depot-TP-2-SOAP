package org.test.soap.agence.model.entity;
import org.hibernate.annotations.GenericGenerator;
import javax.persistence.*;

@Entity
public class OffreClient {
    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @ManyToOne
    @JoinColumn(name = "hotel_partenaire_id")
    private HotelPartenaire hotelPartenaire;

    private String dateDebut;
    private String dateFin;
    private int nombreNuits;
    private int nombreLits;
    private int nombrePersonnes;
    private float prixBase;
    private float prixFinal;
    private float pourcentageReduction;
    private String chambreId;

    protected OffreClient() {
    }

    private OffreClient(HotelPartenaire hotelPartenaire,
                        String dateDebut,
                        String dateFin,
                        int nombreNuits,
                        int nombreLits,
                        int nombrePersonnes,
                        float prixBase,
                        float prixFinal,
                        float pourcentageReduction,
                        String chambreId) {
        this.hotelPartenaire = hotelPartenaire;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.nombreNuits = nombreNuits;
        this.nombreLits = nombreLits;
        this.nombrePersonnes = nombrePersonnes;
        this.prixBase = prixBase;
        this.prixFinal = prixFinal;
        this.pourcentageReduction = pourcentageReduction;
        this.chambreId = chambreId;
    }

    public static OffreClient create(HotelPartenaire partenaire,
                                     String dateDebut,
                                     String dateFin,
                                     int nombreNuits,
                                     int nombreLits,
                                     int nombrePersonnes,
                                     float prixBase,
                                     float prixFinal,
                                     float pourcentageReduction,
                                     String chambreId) {
        return new OffreClient(partenaire, dateDebut, dateFin, nombreNuits, nombreLits, nombrePersonnes, prixBase, prixFinal, pourcentageReduction, chambreId);
    }

    public String getId() {
        return id;
    }

    public HotelPartenaire getHotelPartenaire() {
        return hotelPartenaire;
    }

    public String getDateDebut() {
        return dateDebut;
    }

    public String getDateFin() {
        return dateFin;
    }

    public int getNombreNuits() {
        return nombreNuits;
    }

    public int getNombreLits() {
        return nombreLits;
    }

    public int getNombrePersonnes() {
        return nombrePersonnes;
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

    public String getChambreId() {
        return chambreId;
    }
}
