package com.hotelreservation.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Name class.
 */
class NameTest {

    @Test
    void testCreateValidName() {
        // Arrange
        String firstName = "John";
        String lastName = "Doe";

        // Act
        Name name = new Name(firstName, lastName);

        // Assert
        assertNotNull(name);
        assertEquals(firstName, name.getFirstName());
        assertEquals(lastName, name.getLastName());
        assertEquals("John Doe", name.getFullName());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void testCreateNameWithNullOrEmptyFirstName(String firstName) {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Name(firstName, "Doe");
        });
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void testCreateNameWithNullOrEmptyLastName(String lastName) {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Name("John", lastName);
        });
    }

    @ParameterizedTest
    @CsvSource({
        "John, Doe, John Doe",
        "Jane, Smith, Jane Smith",
        "Mary, O'Brien, Mary O'Brien"
    })
    void testFullNameGeneration(String firstName, String lastName, String expectedFullName) {
        // Arrange & Act
        Name name = new Name(firstName, lastName);

        // Assert
        assertEquals(expectedFullName, name.getFullName());
    }

    @Test
    void testNameEquality() {
        // Arrange
        Name name1 = new Name("John", "Doe");
        Name name2 = new Name("John", "Doe");

        // Act & Assert
        assertEquals(name1, name2);
        assertEquals(name1.hashCode(), name2.hashCode());
    }

    @Test
    void testNameInequality() {
        // Arrange
        Name name1 = new Name("John", "Doe");
        Name name2 = new Name("Jane", "Doe");

        // Act & Assert
        assertNotEquals(name1, name2);
    }

    @Test
    void testNameToString() {
        // Arrange
        Name name = new Name("John", "Doe");

        // Act & Assert
        assertEquals("John Doe", name.toString());
    }
}

