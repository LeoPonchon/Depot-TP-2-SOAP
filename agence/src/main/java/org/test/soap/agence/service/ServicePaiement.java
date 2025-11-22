package org.test.soap.agence.service;
import org.springframework.stereotype.Service;
import org.test.soap.agence.model.dto.in.CarteCredit;
import java.util.UUID;

@Service
public class ServicePaiement {

    public String initierPaiement(CarteCredit carte, float montant) {
        verifierCarte(carte, montant);
        return nouveauToken();
    }

    public String payerSupplement(String token, float montant, CarteCredit carte) {
        if (token == null || token.isEmpty()) {
            throw new IllegalArgumentException("Le token initial est obligatoire");
        }
        verifierCarte(carte, montant);
        return nouveauToken();
    }

    public void rembourser(String token, float montant) {
        if (token == null || montant <= 0) {
            throw new IllegalArgumentException("Paramètres remboursement invalides");
        }
    }

    public void annulerPaiement(String token) {
        if (token == null || token.isEmpty()) {
            throw new IllegalArgumentException("Token invalide");
        }
    }

    private void verifierCarte(CarteCredit carte, float montant) {
        if (carte == null || montant <= 0) {
            throw new IllegalArgumentException("Carte ou montant invalide");
        }
    }

    private String nouveauToken() {
        return UUID.randomUUID().toString();
    }
}
