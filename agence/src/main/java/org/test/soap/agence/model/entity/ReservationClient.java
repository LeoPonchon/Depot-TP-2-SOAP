package org.test.soap.agence.model.entity;
import javax.persistence.*;

@Entity
public class ReservationClient {
    @Id
    private String id;

    @ManyToOne
    @JoinColumn(name = "hotel_partenaire_id")
    private HotelPartenaire hotel;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    private String token;

    protected ReservationClient() {
    }

    public ReservationClient(String id, HotelPartenaire hotel, Client client, String token) {
        this.id = id;
        this.hotel = hotel;
        this.client = client;
        this.token = token;
    }

    public static ReservationClient create(String id, HotelPartenaire hotel, Client client, String token) {
        return new ReservationClient(id, hotel, client, token);
    }

    public String getId() {
        return id;
    }

    public HotelPartenaire getHotel() {
        return hotel;
    }

    public Client getClient() {
        return client;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}