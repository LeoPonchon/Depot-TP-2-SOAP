package org.test.soap.agence.service;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * Représente l'agence courante exposée via le service SOAP.
 * Cette classe est volontairement immuable (en dehors du constructeur protégé pour Spring)
 * afin d'éviter les variations accidentelles pendant le cycle de vie de l'application.
 */
@Service
public class Agence {
    private String nom;
    private String password;

    protected Agence() {
        // réservé à Spring / JPA
    }

    private Agence(String nom, String password, boolean validated) {
        this.nom = nom;
        this.password = password;
    }

    public static Agence of(String nom, String password) {
        if (!StringUtils.hasText(nom) || !StringUtils.hasText(password)) {
            throw new IllegalArgumentException("Le nom et le mot de passe de l'agence doivent être renseignés");
        }
        return new Agence(nom.trim(), password.trim(), true);
    }

    public String getNom() {
        return nom;
    }

    public String getPassword() {
        return password;
    }
}