
package com.jobmuse.profilemanagement.domain.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.DateTimeException;
import java.time.YearMonth;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

public class ExperienceTest {

    private static final YearMonth VALID_START_DATE = YearMonth.of(2025, 2);
    private static final YearMonth VALID_END_DATE = YearMonth.of(2025, 8);
    private static final String VALID_COMPANY_NAME = "CGI";
    private static final String VALID_POSITION = "Java Developer";
    private static final String VALID_DESCRIPTION = "Some descriptions...";
    
    private Experience experienceFactory() {
        return new Experience(
            VALID_START_DATE, 
            VALID_END_DATE, 
            VALID_COMPANY_NAME, 
            VALID_POSITION, 
            VALID_DESCRIPTION
        );
    }

    @Test
    void shouldCreateValidExperienceRecordWithExistingEndDate() {
        Experience experience = experienceFactory();

        assertEquals(VALID_START_DATE, experience.startDate());
        assertEquals(VALID_END_DATE, experience.endDate());
        assertEquals(VALID_COMPANY_NAME, experience.companyName());
        assertEquals(VALID_POSITION, experience.position());
        assertEquals(VALID_DESCRIPTION, experience.description());
        assertFalse(experience.isOngoing());        
    }

    @Test
    void shouldCreateValidExperienceRecordWithoutEndDate() {
        Experience experience = new Experience(
            VALID_START_DATE,  
            VALID_COMPANY_NAME, 
            VALID_POSITION, 
            VALID_DESCRIPTION
        );

        assertNull(experience.endDate());
        assertTrue(experience.isOngoing());
    }

    @Test
    void shouldRejectExperienceRecordWhenStartDateIsLaterThanEndDate() {
        assertThrows(DateTimeException.class, 
            () -> new Experience(
            YearMonth.of(2026, 12),
            VALID_END_DATE,
            VALID_COMPANY_NAME,
            VALID_POSITION,
            VALID_DESCRIPTION
            )
        );
    }

    @Test
    void shouldRejectExperienceRecordWhenStartDateIsEqualToEndDate() {
        assertThrows(DateTimeException.class, 
            () -> new Experience(
            YearMonth.of(2026, 12),
            YearMonth.of(2026, 12),
            VALID_COMPANY_NAME,
            VALID_POSITION,
            VALID_DESCRIPTION
            )
        );
    }

    @Test
    void shouldRejectExperienceRecordWhenStartDateIsNull() {
        assertThrows(IllegalArgumentException.class,
            () -> new Experience(
                null,
                VALID_END_DATE, 
                VALID_COMPANY_NAME, 
                VALID_POSITION, 
                VALID_DESCRIPTION
            )
        );
        assertThrows(IllegalArgumentException.class,
            () -> new Experience(
                null,
                VALID_COMPANY_NAME, 
                VALID_POSITION, 
                VALID_DESCRIPTION
            )
        );
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "    "})
    void shouldRejectExperienceRecordWhenCompanyNameIsBlankOrNull(String invalidCompanyName) {
        assertThrows(IllegalArgumentException.class, 
            () -> new Experience(VALID_START_DATE, invalidCompanyName, VALID_POSITION, VALID_DESCRIPTION)
        );
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "    "})
    void shouldRejectExperienceRecordWhenPositionIsBlankOrNull(String invalidPosition) {
        assertThrows(IllegalArgumentException.class, 
            () -> new Experience(VALID_START_DATE, VALID_COMPANY_NAME, invalidPosition, VALID_DESCRIPTION)
        );
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "    "})
    void shouldRejectExperienceRecordWhenDescriptionIsBlankOrNull(String invalidDescription) {
        assertThrows(IllegalArgumentException.class, 
            () -> new Experience(VALID_START_DATE, VALID_COMPANY_NAME, VALID_POSITION, invalidDescription)
        );
    }
}