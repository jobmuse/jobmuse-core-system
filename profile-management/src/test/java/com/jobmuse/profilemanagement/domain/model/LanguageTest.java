package com.jobmuse.profilemanagement.domain.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

public class LanguageTest {
    private static final String VALID_NAME = "French";
    private static final LanguageLevel VALID_LANGUAGE_LEVEL = LanguageLevel.NATIVE;

    private Language languageFactory() {
        return new Language(VALID_NAME, VALID_LANGUAGE_LEVEL);
    }

    @Test
    void shouldCreateValidLanguageRecord() {
        Language language = languageFactory();

        assertEquals(VALID_NAME, language.name());
        assertEquals(VALID_LANGUAGE_LEVEL, language.languageLevel());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void shouldRejectLanguageRecordWhenNameIsBlankOrNull(String invalidName) {
        assertThrows(IllegalArgumentException.class,
            () -> new Language(invalidName, VALID_LANGUAGE_LEVEL)
        );
    }

    @Test
    void shouldRejectLanguageRecordWhenLanguageLevelIsNull() {
        assertThrows(IllegalArgumentException.class, 
            () -> new Language(VALID_NAME, null)    
        );
    }
}
