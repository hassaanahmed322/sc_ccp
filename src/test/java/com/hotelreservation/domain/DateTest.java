package com.hotelreservation.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Date class.
 */
class DateTest {

    @Test
    void testCreateValidDateWithLocalDate() {
        // Arrange
        LocalDate localDate = LocalDate.of(2024, 12, 25);

        // Act
        Date date = new Date(localDate);

        // Assert
        assertNotNull(date);
        assertEquals(localDate, date.getLocalDate());
    }

    @Test
    void testCreateValidDateWithYearMonthDay() {
        // Arrange
        int year = 2024;
        int month = 12;
        int day = 25;

        // Act
        Date date = new Date(year, month, day);

        // Assert
        assertNotNull(date);
        assertEquals(LocalDate.of(year, month, day), date.getLocalDate());
    }

    @Test
    void testCreateValidDateWithString() {
        // Arrange
        String dateString = "2024-12-25";

        // Act
        Date date = new Date(dateString);

        // Assert
        assertNotNull(date);
        assertEquals(LocalDate.parse(dateString), date.getLocalDate());
    }

    @Test
    void testCreateDateWithNull() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Date((LocalDate) null);
        });
    }

    @Test
    void testIsBefore() {
        // Arrange
        Date date1 = new Date(2024, 12, 25);
        Date date2 = new Date(2024, 12, 26);

        // Act & Assert
        assertTrue(date1.isBefore(date2));
        assertFalse(date2.isBefore(date1));
    }

    @Test
    void testIsAfter() {
        // Arrange
        Date date1 = new Date(2024, 12, 25);
        Date date2 = new Date(2024, 12, 26);

        // Act & Assert
        assertTrue(date2.isAfter(date1));
        assertFalse(date1.isAfter(date2));
    }

    @Test
    void testIsEqual() {
        // Arrange
        Date date1 = new Date(2024, 12, 25);
        Date date2 = new Date(2024, 12, 25);

        // Act & Assert
        assertTrue(date1.isEqual(date2));
    }

    @ParameterizedTest
    @CsvSource({
        "2024, 12, 25, 2024, 12, 27, 2",
        "2024, 1, 1, 2024, 1, 10, 9",
        "2024, 1, 1, 2024, 2, 1, 31"
    })
    void testDaysBetween(int year1, int month1, int day1, int year2, int month2, int day2, long expectedDays) {
        // Arrange
        Date date1 = new Date(year1, month1, day1);
        Date date2 = new Date(year2, month2, day2);

        // Act
        long days = date1.daysBetween(date2);

        // Assert
        assertEquals(expectedDays, days);
    }

    @Test
    void testDateEquality() {
        // Arrange
        Date date1 = new Date(2024, 12, 25);
        Date date2 = new Date(2024, 12, 25);

        // Act & Assert
        assertEquals(date1, date2);
        assertEquals(date1.hashCode(), date2.hashCode());
    }

    @Test
    void testDateToString() {
        // Arrange
        Date date = new Date(2024, 12, 25);

        // Act & Assert
        assertEquals("2024-12-25", date.toString());
    }
}

