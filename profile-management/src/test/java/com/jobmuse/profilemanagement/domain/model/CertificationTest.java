package com.jobmuse.profilemanagement.domain.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.DateTimeException;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

public class CertificationTest {
    private static final String VALID_TITLE = "TOEIC";
    private static final String VALID_ISSUING_ORGANIZATION = "ETS GLOBAL";
    private static final LocalDate VALID_ISSUE_DATE = LocalDate.of(2025, 11, 28);
    private static final LocalDate VALID_EXPIRATION_DATE = LocalDate.of(2027, 11, 28);
    private static final String VALID_DESCRIPTION = "Some descriptions...";

    private Certification certificationFactory() {
        return new Certification(
            VALID_TITLE,
            VALID_ISSUING_ORGANIZATION,
            VALID_ISSUE_DATE,
            VALID_EXPIRATION_DATE,
            VALID_DESCRIPTION
        );
    }

    @Test
    void shouldCreateValidCertificationRecordWithPlainValue() {
        Certification certification = certificationFactory();

        assertEquals(VALID_TITLE, certification.title());
        assertEquals(VALID_ISSUING_ORGANIZATION, certification.issuingOrganization());
        assertEquals(VALID_ISSUE_DATE, certification.issueDate());
        assertEquals(VALID_EXPIRATION_DATE, certification.expirationDate());
        assertEquals(VALID_DESCRIPTION, certification.description());
    }

    @Test
    void shouldCreateValidCertificationRecordWithoutExpirationDate() {
        Certification certification = new Certification(
            VALID_TITLE,
            VALID_ISSUING_ORGANIZATION,
            VALID_ISSUE_DATE,
            VALID_DESCRIPTION
        );

        assertNull(certification.expirationDate());
    }

    @Test
    void shouldCreateValidCertificationRecordWithoutDescription() {
        Certification certification = new Certification(
            VALID_TITLE,
            VALID_ISSUING_ORGANIZATION,
            VALID_ISSUE_DATE,
            VALID_EXPIRATION_DATE
        );

        assertNull(certification.description());
    }

    @Test
    void shouldCreateValidCertificationRecordWithoutExpirationDateAndDescription() {
        Certification certification = new Certification(
            VALID_TITLE,
            VALID_ISSUING_ORGANIZATION,
            VALID_ISSUE_DATE
        );

        assertNull(certification.expirationDate());
        assertNull(certification.description());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void shouldRejectCertificationRecordWhenTitleIsBlankOrNull(String invalidTitle) {
        assertThrows(IllegalArgumentException.class,
            () -> new Certification(
                invalidTitle,
                VALID_ISSUING_ORGANIZATION,
                VALID_ISSUE_DATE,
                VALID_EXPIRATION_DATE,
                VALID_DESCRIPTION
            )
        );
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void shouldRejectCertificationRecordWhenIssuingOrganizationIsBlankOrNull(String invalidIssuingOrganization) {
        assertThrows(IllegalArgumentException.class,
            () -> new Certification(
                VALID_TITLE,
                invalidIssuingOrganization,
                VALID_ISSUE_DATE,
                VALID_EXPIRATION_DATE,
                VALID_DESCRIPTION
            )
        );
    }

    @Test
    void shouldRejectCertificationRecordWhenIssueDateIsNull() {
        assertThrows(IllegalArgumentException.class,
            () -> new Certification(VALID_TITLE, VALID_ISSUING_ORGANIZATION, null)
        );
    }

    @Test
    void shouldRejectCertificationRecordWhenIssueDateIsLaterThanExpirationDate() {
        assertThrows(DateTimeException.class, 
            () -> new Certification(
                VALID_TITLE, 
                VALID_ISSUING_ORGANIZATION,
                LocalDate.of(2030, 2, 5),
                VALID_EXPIRATION_DATE
            )
        );
    }

    @Test
    void shouldRejectCertificationRecordWhenIssueDateIsEqualToExpirationDate() {
        assertThrows(DateTimeException.class, 
            () -> new Certification(
                VALID_TITLE, 
                VALID_ISSUING_ORGANIZATION,
                LocalDate.of(2027, 11, 28),
                VALID_EXPIRATION_DATE
            )
        );
    }
}