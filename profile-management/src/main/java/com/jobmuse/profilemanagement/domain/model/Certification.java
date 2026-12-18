package com.jobmuse.profilemanagement.domain.model;

import java.time.DateTimeException;
import java.time.LocalDate;

public record Certification(String title, String issuingOrganization, LocalDate issueDate, LocalDate expirationDate, String description) {
    
    public Certification {
        requireNonBlank(title, "Le titre de la certification est obligatoire");
        requireNonBlank(issuingOrganization, "Le nom de l'organisation est obligatoire");
        if(issueDate == null) { throw new IllegalArgumentException("La date de délivrance de la certification est obligatoire"); }
        if(expirationDate != null && (issueDate.isAfter(expirationDate) || issueDate.isEqual(expirationDate))) { throw new DateTimeException("La date de delivrance de la certification est invalide"); }
    }

    public Certification(String title, String issuingOrganization, LocalDate issueDate, String description) {
        this(title, issuingOrganization, issueDate, null, description);
    }

    public Certification(String title, String issuingOrganization, LocalDate issueDate, LocalDate expirationDate) {
        this(title, issuingOrganization, issueDate, expirationDate, null);
    }

    public Certification(String title, String issuingOrganization, LocalDate issueDate) {
        this(title, issuingOrganization, issueDate, null, null);
    }

    private static void requireNonBlank(String value, String message) {
        if (value == null || value.isBlank()) { throw new  IllegalArgumentException(message);}
    }
}