package com.jobmuse.profilemanagement.domain.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

public class ProjectTest {
    private static final String VALID_TITLE = "Job Muse";
    private static final String VALID_DESCRIPTION = "Some descriptions...";

    private Project projectFactory() {
        return new Project(VALID_TITLE, VALID_DESCRIPTION);
    }

    @Test
    void shouldCreateValidProjectRecord() {
        Project project = projectFactory();

        assertEquals(VALID_TITLE, project.title());
        assertEquals(VALID_DESCRIPTION, project.description());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "    "})
    void shouldRejectProjectRecordWhenTitleIsBlankOrNull(String invalidTitle) {
        assertThrows(IllegalArgumentException.class, 
            () -> new Project(invalidTitle, VALID_DESCRIPTION)
        );
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "    "})
    void shouldRejectProjectRecordWhenDescriptionIsBlankOrNull(String invalidDescription) {
        assertThrows(IllegalArgumentException.class, 
            () -> new Project(VALID_TITLE, invalidDescription)
        );
    }
}
