package com.jobmuse.profilemanagement.domain.model;

import java.time.Year;

public record Education(Year graduationYear, String schoolName, String studyDomain, String description, EducationLevel educationLevel) {
    public Education {
        requireNonNull(graduationYear, "La date d'obtention du dîplome est obligatoire");
        requireNonBlank(schoolName, "Le nom de l'etablissement est obligatoire");
        requireNonBlank(studyDomain, "Le domaine d'étude est obligatoire");
        requireNonBlank(description, "Une description est obligatoire");
        requireNonNull(educationLevel, "Le niveau de la formation est obligatoire");
    }

    private static void requireNonNull(Object value, String message) {
        if (value == null) {throw new IllegalArgumentException(message);}
    }

    private static void requireNonBlank(String value, String message) {
        if (value == null || value.isBlank()) {throw new IllegalArgumentException(message);}
    }
}
