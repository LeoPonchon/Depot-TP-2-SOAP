package org.test.soap.client.ui;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.test.soap.client.generated.CarteCredit;
import org.test.soap.client.generated.DemandeOffre;
import org.test.soap.client.generated.DemandePreUpdate;
import org.test.soap.client.generated.DemandeReservation;
import org.test.soap.client.generated.DemandeUpdate;
import org.test.soap.client.generated.DetailsReservation;
import org.test.soap.client.generated.Offre;
import org.test.soap.client.generated.ReponsePreUpdate;
import org.test.soap.client.service.ClientPortalException;
import org.test.soap.client.service.ClientPortalService;
import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
public class ClientWebController {

    private final ClientPortalService portalService;

    public ClientWebController(ClientPortalService portalService) {
        this.portalService = portalService;
    }

    @GetMapping("/")
    public String selectAgency(Model model) {
        model.addAttribute("agencyNames", portalService.availableAgencies());
        return "select-agency";
    }

    @PostMapping("/select-agency")
    public String setAgency(@RequestParam String agencyName, HttpSession session, RedirectAttributes redirectAttributes) {
        session.setAttribute("selectedAgencyName", agencyName);
        redirectAttributes.addFlashAttribute("successMessage", "Connecté à " + agencyName);
        return "redirect:/menu";
    }

    @GetMapping("/menu")
    public String menu(HttpSession session, Model model) {
        model.addAttribute("agencyName", requireAgency(session));
        return "menu";
    }

    @GetMapping("/offres")
    public String searchOffersForm(HttpSession session, Model model) {
        requireAgency(session);
        model.addAttribute("demande", portalService.nouvelleDemandeOffre());
        return "search-offers";
    }

    @PostMapping("/offres/search")
    public String searchOffersAction(@ModelAttribute DemandeOffre demande, Model model, HttpSession session) {
        String agency = requireAgency(session);
        try {
            List<Offre> offres = portalService.rechercherOffres(agency, demande);
            model.addAttribute("offres", offres);
        } catch (ClientPortalException e) {
            model.addAttribute("errorMessage", e.getMessage());
        }
        model.addAttribute("demande", demande);
        return "search-offers";
    }

    @GetMapping("/reserver")
    public String reserveForm(@RequestParam String offreId, Model model, HttpSession session) {
        requireAgency(session);
        model.addAttribute("demande", portalService.nouvelleDemandeReservation(offreId));
        return "reserve-offer";
    }

    @PostMapping("/reserver/submit")
    public String reserveAction(@ModelAttribute DemandeReservation demande, HttpSession session, RedirectAttributes redirectAttrs, Model model) {
        String agency = requireAgency(session);
        try {
            String reservationId = portalService.reserver(agency, demande);
            redirectAttrs.addFlashAttribute("successMessage", "Réservation confirmée ! Référence : " + reservationId);
            return "redirect:/menu";
        } catch (ClientPortalException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("demande", demande);
            return "reserve-offer";
        }
    }

    @GetMapping("/reservations/find")
    public String findReservationsForm(HttpSession session) {
        requireAgency(session);
        return "reservations-list";
    }

    @PostMapping("/reservations/search")
    public String findReservationsAction(@RequestParam String nom,
                                         @RequestParam String prenom,
                                         Model model,
                                         HttpSession session) {
        String agency = requireAgency(session);
        try {
            model.addAttribute("reservations", portalService.rechercherReservations(agency, nom, prenom));
        } catch (ClientPortalException e) {
            model.addAttribute("errorMessage", e.getMessage());
        }
        return "reservations-list";
    }

    @PostMapping("/reservations/search/id")
    public String findReservationByIdAction(@RequestParam String id,
                                            Model model,
                                            HttpSession session) {
        String agency = requireAgency(session);
        try {
            model.addAttribute("reservations", portalService.rechercherReservationParId(agency, id));
        } catch (ClientPortalException e) {
            model.addAttribute("errorMessage", e.getMessage());
        }
        return "reservations-list";
    }

    @GetMapping("/update")
    public String updateReservationForm(@RequestParam String id,
                                        Model model,
                                        HttpSession session,
                                        RedirectAttributes redirectAttrs) {
        String agency = requireAgency(session);
        try {
            List<DetailsReservation> reservations = portalService.rechercherReservationParId(agency, id);
            if (reservations.isEmpty()) {
                redirectAttrs.addFlashAttribute("errorMessage", "Réservation " + id + " introuvable");
                return "redirect:/reservations/find";
            }
            DetailsReservation reservation = reservations.get(0);
            model.addAttribute("reservation", reservation);
            model.addAttribute("demandePreUpdate", portalService.initPreUpdateFrom(reservation));
            return "update-reservation-form";
        } catch (ClientPortalException e) {
            redirectAttrs.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/reservations/find";
        }
    }

    @PostMapping("/update/check")
    public String checkUpdateReservation(@ModelAttribute DemandePreUpdate demande,
                                         Model model,
                                         HttpSession session,
                                         RedirectAttributes redirectAttrs) {
        String agency = requireAgency(session);
        try {
            ReponsePreUpdate reponse = portalService.verifierUpdate(agency, demande);
            DemandeUpdate demandeFinale = new DemandeUpdate();
            demandeFinale.setReservationId(demande.getReservationId());
            demandeFinale.setNom(demande.getNom());
            demandeFinale.setPrenom(demande.getPrenom());
            demandeFinale.setDateDebut(demande.getDateDebut());
            demandeFinale.setDateFin(demande.getDateFin());
            demandeFinale.setNbrPersonnes(demande.getNbrPersonnes());
            if (reponse.getDifference() > 0) {
                demandeFinale.setCarteCredit(new CarteCredit());
            }
            model.addAttribute("demandeUpdate", demandeFinale);
            model.addAttribute("reponsePreUpdate", reponse);
            return "update-reservation-confirm";
        } catch (ClientPortalException e) {
            redirectAttrs.addFlashAttribute("errorMessage", e.getMessage());
            redirectAttrs.addAttribute("id", demande.getReservationId());
            return "redirect:/update";
        }
    }

    @PostMapping("/update/submit")
    public String submitUpdateReservation(@ModelAttribute DemandeUpdate demandeUpdate,
                                          HttpSession session,
                                          RedirectAttributes redirectAttrs) {
        String agency = requireAgency(session);
        try {
            portalService.confirmerUpdate(agency, demandeUpdate);
            redirectAttrs.addFlashAttribute("successMessage", "Réservation " + demandeUpdate.getReservationId() + " mise à jour.");
            return "redirect:/reservations/find";
        } catch (ClientPortalException e) {
            redirectAttrs.addFlashAttribute("errorMessage", e.getMessage());
            redirectAttrs.addAttribute("id", demandeUpdate.getReservationId());
            return "redirect:/update";
        }
    }

    @PostMapping("/reservations/delete")
    public String deleteReservationAction(@RequestParam String id,
                                          @RequestParam String nom,
                                          @RequestParam String prenom,
                                          HttpSession session,
                                          RedirectAttributes redirectAttrs) {
        String agency = requireAgency(session);
        try {
            portalService.annulerReservation(agency, id, nom, prenom);
            redirectAttrs.addFlashAttribute("successMessage", "Réservation " + id + " annulée.");
        } catch (ClientPortalException e) {
            redirectAttrs.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/reservations/find";
    }

    @ExceptionHandler(MissingAgencySelectionException.class)
    public String handleMissingAgency(RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("errorMessage", "Veuillez d'abord sélectionner une agence.");
        return "redirect:/";
    }

    private String requireAgency(HttpSession session) {
        String agencyName = (String) session.getAttribute("selectedAgencyName");
        if (agencyName == null) {
            throw new MissingAgencySelectionException();
        }
        return agencyName;
    }

    static class MissingAgencySelectionException extends RuntimeException {
        MissingAgencySelectionException() {
            super("Aucune agence sélectionnée");
        }
    }
}