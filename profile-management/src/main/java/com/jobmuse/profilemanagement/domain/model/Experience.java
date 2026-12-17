package com.jobmuse.profilemanagement.domain.model;

import java.time.DateTimeException;
import java.time.YearMonth;

public record Experience(YearMonth startDate, YearMonth endDate, String companyName, String position, String description) {

    public Experience {
        if (startDate == null) { throw new  IllegalArgumentException("La date de debut de l'experience est obligatoire");}
        requireNonBlank(companyName, "Le nom de l'entreprise est obligatoire");
        requireNonBlank(position, "Le titre du poste est obligatoire");
        requireNonBlank(description, "La description de l'experience est obligatoire");
        if (endDate != null && (startDate.isAfter(endDate) || startDate.equals(endDate))) {
            throw new DateTimeException("La date de debut de l'experience est invalide");
        }
    }

    public Experience(YearMonth startDate, String companyName, String position, String description) {
        this(startDate, null, companyName, position, description);
    }

    public boolean isOngoing() {
        return endDate == null;
    }

    private static void requireNonBlank(String value, String message) {
        if (value == null || value.isBlank()) { throw new  IllegalArgumentException(message);}
    }

}
