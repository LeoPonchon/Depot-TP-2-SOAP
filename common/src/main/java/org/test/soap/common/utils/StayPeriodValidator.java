package org.test.soap.common.utils;
import org.test.soap.common.exceptions.InvalidStayPeriodException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;

public final class StayPeriodValidator {

    private StayPeriodValidator() {
        // utilitaire
    }

    public static class DatesValide {
        private final LocalDate dateDebut;
        private final LocalDate dateFin;
        private final int nombreNuits;

        private DatesValide(LocalDate dateDebut, LocalDate dateFin, int nombreNuits) {
            this.dateDebut = dateDebut;
            this.dateFin = dateFin;
            this.nombreNuits = nombreNuits;
        }

        public static DatesValide of(LocalDate dateDebut, LocalDate dateFin, int nombreNuits) {
            return new DatesValide(dateDebut, dateFin, nombreNuits);
        }

        public LocalDate getDateDebut() {
            return dateDebut;
        }

        public LocalDate getDateFin() {
            return dateFin;
        }

        public int getNombreNuits() {
            return nombreNuits;
        }
    }

    public static DatesValide validerDates(String dateDebutStr, String dateFinStr) throws InvalidStayPeriodException {
        LocalDate dateDebut = parse(dateDebutStr, "dateDebut");
        LocalDate dateFin = parse(dateFinStr, "dateFin");

        if (dateDebut.isBefore(LocalDate.now())) {
            throw new InvalidStayPeriodException("La date de début du séjour ne peut pas être antérieure à aujourd'hui");
        }

        int nombreNuits = (int) ChronoUnit.DAYS.between(dateDebut, dateFin);
        if (nombreNuits <= 0) {
            throw new InvalidStayPeriodException("La date de fin doit être postérieure à la date de début");
        }

        return DatesValide.of(dateDebut, dateFin, nombreNuits);
    }

    private static LocalDate parse(String value, String fieldName) throws InvalidStayPeriodException {
        if (value == null) {
            throw new InvalidStayPeriodException("Le champ '" + fieldName + "' est requis et ne peut pas être vide");
        }
        try {
            return LocalDate.parse(value);
        } catch (DateTimeParseException e) {
            throw new InvalidStayPeriodException("Format de date invalide pour le champ '" + fieldName + "' (format attendu: YYYY-MM-DD)");
        }
    }
}