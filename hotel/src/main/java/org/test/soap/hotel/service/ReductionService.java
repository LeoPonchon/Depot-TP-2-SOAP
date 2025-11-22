package org.test.soap.hotel.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.test.soap.common.exceptions.PartnerAuthenticationException;
import org.test.soap.hotel.model.AgencePartenaire;
import org.test.soap.hotel.repository.AgencePartenaireRepository;

@Service
public class ReductionService {

    @Autowired
    private AgencePartenaireRepository agencePartenaireRepository;

    public static class PrixAvecReduction {
        private final float prixBase;
        private final float prixAvecReduction;
        private final float pourcentageReduction;

        private PrixAvecReduction(float prixBase, float prixAvecReduction, float pourcentageReduction) {
            this.prixBase = prixBase;
            this.prixAvecReduction = prixAvecReduction;
            this.pourcentageReduction = pourcentageReduction;
        }

        public static PrixAvecReduction of(float prixBase, float prixAvecReduction, float pourcentageReduction) {
            return new PrixAvecReduction(prixBase, prixAvecReduction, pourcentageReduction);
        }

        public float getPrixBase() {
            return prixBase;
        }

        public float getPrixAvecReduction() {
            return prixAvecReduction;
        }

        public float getPourcentageReduction() {
            return pourcentageReduction;
        }
    }

    public PrixAvecReduction calculerPrix(String token, float prixBase) throws PartnerAuthenticationException {
        if (token == null || token.isEmpty()) {
            throw new PartnerAuthenticationException("Token d'authentification manquant ou vide");
        }

        AgencePartenaire agence = agencePartenaireRepository.findById(token)
                .orElseThrow(() -> new PartnerAuthenticationException("Token d'authentification invalide ou agence non partenaire"));

        float reduction = agence.getReduction();
        float prixReduit = prixBase * (1.0f - reduction);
        return PrixAvecReduction.of(prixBase, prixReduit, reduction);
    }
}
