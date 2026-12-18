package com.jobmuse.profilemanagement.domain.model;

public record Language(String name, LanguageLevel languageLevel) {
    public Language {
        if(name == null || name.isBlank()) { throw new IllegalArgumentException("Le nom de la langue est obligatoire"); }
        if(languageLevel == null) { throw new IllegalArgumentException("Le niveau de la langue est obligatoire"); }
    }
}
