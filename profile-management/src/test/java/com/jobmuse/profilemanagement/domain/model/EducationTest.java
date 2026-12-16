package com.jobmuse.profilemanagement.domain.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Year;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

public class EducationTest {

    private static final Year validGraduationYear = Year.of(2026);
    private static final String validSchoolName = "ECE Paris";
    private static final String validStudyDomain = "Software Engineering";
    private static final String validDescription = "Some descriptions...";
    private static final EducationLevel validEducationLevel = EducationLevel.ENGINEERING_DEGREE;

    private Education validEducation() {
        return new Education(
            validGraduationYear,
            validSchoolName,
            validStudyDomain,
            validDescription,
            validEducationLevel
        );
    }

    @Test
    void shouldCreateValidEducationRecord() {
        Year year = Year.of(2026);
        EducationLevel level = EducationLevel.ENGINEERING_DEGREE;
        Education education = validEducation();

        assertEquals(year, education.graduationYear());
        assertEquals("ECE Paris", education.schoolName());
        assertEquals("Software Engineering", education.studyDomain());
        assertEquals("Some descriptions...", education.description());
        assertEquals(level, education.educationLevel());        
    }
    
    @Test
    void shouldRejectEducationRecordWhenGraduationYearIsNull() {
        assertThrows(IllegalArgumentException.class, 
            () -> new Education(
                null, 
                validSchoolName, 
                validStudyDomain, 
                validDescription, 
                validEducationLevel
            )
        );
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "      "})
    void shouldRejectEducationRecordWhenSchoolNameIsBlankOrNull(String invalidSchoolName) {
        assertThrows(IllegalArgumentException.class, 
            () -> new Education(
                validGraduationYear, 
                invalidSchoolName, 
                validStudyDomain, 
                validDescription, 
                validEducationLevel
            )
        );
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "      "})
    void shouldRejectEducationRecordWhenStudyDomainIsBlankOrNull(String invalidStudyDomain) {
        assertThrows(IllegalArgumentException.class, 
            () -> new Education(
                validGraduationYear, 
                validSchoolName, 
                invalidStudyDomain, 
                validDescription, 
                validEducationLevel
            )
        );
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "      "})
    void shouldRejectEducationRecordWhenDescriptionIsBlankOrNull(String invalidDescription) {
        assertThrows(IllegalArgumentException.class, 
            () -> new Education(
                validGraduationYear, 
                validSchoolName, 
                validStudyDomain, 
                invalidDescription, 
                validEducationLevel
            )
        );
    }
    
    @Test
    void shouldRejectEducationRecordWhenEducationLevelIsNull() {
        assertThrows(IllegalArgumentException.class, 
            () -> new Education(
                validGraduationYear, 
                validSchoolName, 
                validStudyDomain, 
                validDescription, 
                null
            )
        );
    }
}
