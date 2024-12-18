package com.hotelreservation.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for HowMany class.
 */
class HowManyTest {

    @Test
    void testCreateValidHowMany() {
        // Arrange
        int number = 5;

        // Act
        HowMany howMany = new HowMany(number);

        // Assert
        assertNotNull(howMany);
        assertEquals(number, howMany.getNumber());
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, -100, -1000})
    void testCreateHowManyWithNegativeNumber(int number) {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new HowMany(number);
        });
    }

    @Test
    void testSetHotel() {
        // Arrange
        HowMany howMany = new HowMany(5);
        Hotel hotel = new Hotel(new Name("Grand", "Hotel"));

        // Act
        howMany.setHotel(hotel);

        // Assert
        assertEquals(hotel, howMany.getHotel());
    }

    @Test
    void testHowManyEquality() {
        // Arrange
        HowMany howMany1 = new HowMany(5);
        HowMany howMany2 = new HowMany(5);

        // Act & Assert
        assertEquals(howMany1, howMany2);
        assertEquals(howMany1.hashCode(), howMany2.hashCode());
    }

    @Test
    void testHowManyInequality() {
        // Arrange
        HowMany howMany1 = new HowMany(5);
        HowMany howMany2 = new HowMany(10);

        // Act & Assert
        assertNotEquals(howMany1, howMany2);
    }

    @Test
    void testHowManyToString() {
        // Arrange
        HowMany howMany = new HowMany(5);

        // Act & Assert
        assertEquals("5", howMany.toString());
    }
}

