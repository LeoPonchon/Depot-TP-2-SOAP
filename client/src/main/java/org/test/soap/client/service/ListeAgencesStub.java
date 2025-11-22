package org.test.soap.client.service;
import org.springframework.stereotype.Service;
import org.test.soap.client.generated.AgenceService;
import org.test.soap.client.generated.AgenceServiceImplService;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ListeAgencesStub {
    private final Map<String, String> agences = new LinkedHashMap<>();

    public ListeAgencesStub() {
        agences.put("Voyages Etoiles", "http://localhost:8180/agenceService?wsdl");
        agences.put("Horizon Bleu", "http://localhost:8181/agenceService?wsdl");
        agences.put("Destinations Privilège", "http://localhost:8182/agenceService?wsdl");
    }

    public List<String> getAgences() {
        return new ArrayList<>(agences.keySet());
    }

    public AgenceService getAgence(String nom) throws MalformedURLException {
        String url = agences.get(nom);

        if (url == null) {
            throw new IllegalArgumentException("Agence inconnue : " + nom);
        }

        return createProxy(url);
    }

    private AgenceService createProxy(String url) throws MalformedURLException {
        return new AgenceServiceImplService(new URL(url)).getAgenceServiceImplPort();
    }
}