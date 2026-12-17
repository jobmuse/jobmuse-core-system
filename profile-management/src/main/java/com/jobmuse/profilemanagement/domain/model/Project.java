package com.jobmuse.profilemanagement.domain.model;

public record Project(String title, String description) {
    public Project {
        requireNonBlank(title, "Le titre du projet est obligatoire");
        requireNonBlank(description, "La description du projet est obligatoire");
    }

    private static void requireNonBlank(String value, String message) {
        if(value == null || value.isBlank()) { throw new IllegalArgumentException(message); }
    }
}
