package org.test.soap.agence.component;
import org.springframework.stereotype.Component;
import org.test.soap.common.interfaces.PartnerHotelSoapService;
import javax.xml.namespace.QName;
import javax.xml.ws.Service;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Registre ultra simple mais thread-safe des proxys SOAP générés à la volée.
 * Au lieu de recréer la fabrique à chaque appel on garde une référence par URL,
 * ce qui limite la charge côté JVM lorsque l'on interroge régulièrement les mêmes hôtels.
 */
@Component
public class HotelPartenaireStubs {
    private static final QName SERVICE_QNAME = new QName("http://service.hotel.soap.test.org/", "HotelServiceImplService");

    private final Map<String, PartnerHotelSoapService> cache = new ConcurrentHashMap<>();

    public PartnerHotelSoapService getStub(String wsdlUrl) {
        return cache.computeIfAbsent(wsdlUrl, this::createPortFor);
    }

    public void resetCache() {
        cache.clear();
    }

    private PartnerHotelSoapService createPortFor(String wsdlUrl) {
        try {
            Service serviceFactory = Service.create(new URL(wsdlUrl), SERVICE_QNAME);
            return serviceFactory.getPort(PartnerHotelSoapService.class);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("URL du WSDL partenaire mal formée: " + wsdlUrl, e);
        }
    }
}