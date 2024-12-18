package com.hotelreservation.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for ReserverPayer class.
 */
class ReserverPayerTest {

    private CreditCard creditCard;
    private Identity identity;

    @BeforeEach
    void setUp() {
        creditCard = new CreditCard("1234567890123456", "John Doe", "12/25", "123");
        identity = new Identity("P123456", Identity.IdentityType.PASSPORT);
    }

    @Test
    void testCreateReserverPayer() {
        // Arrange & Act
        ReserverPayer reserverPayer = ReserverPayer.create(creditCard, identity);

        // Assert
        assertNotNull(reserverPayer);
        assertEquals(creditCard, reserverPayer.getCreditCardDetails());
        assertEquals(identity, reserverPayer.getId());
        assertTrue(reserverPayer.getReservations().isEmpty());
    }

    @Test
    void testCreateReserverPayerWithNullCreditCard() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new ReserverPayer(null, identity);
        });
    }

    @Test
    void testCreateReserverPayerWithNullIdentity() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new ReserverPayer(creditCard, null);
        });
    }

    @Test
    void testAddReservation() {
        // Arrange
        ReserverPayer reserverPayer = ReserverPayer.create(creditCard, identity);
        Reservation reservation = Reservation.create(
            new Date(2024, 1, 1),
            new Date(2024, 1, 5),
            new Date(2024, 1, 10),
            1
        );

        // Act
        reserverPayer.addReservation(reservation);

        // Assert
        assertEquals(1, reserverPayer.getReservations().size());
        assertTrue(reserverPayer.getReservations().contains(reservation));
    }

    @Test
    void testAddNullReservation() {
        // Arrange
        ReserverPayer reserverPayer = ReserverPayer.create(creditCard, identity);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            reserverPayer.addReservation(null);
        });
    }

    @Test
    void testRemoveReservation() {
        // Arrange
        ReserverPayer reserverPayer = ReserverPayer.create(creditCard, identity);
        Reservation reservation = Reservation.create(
            new Date(2024, 1, 1),
            new Date(2024, 1, 5),
            new Date(2024, 1, 10),
            1
        );
        reserverPayer.addReservation(reservation);

        // Act
        reserverPayer.removeReservation(reservation);

        // Assert
        assertTrue(reserverPayer.getReservations().isEmpty());
    }

    @Test
    void testSetHotelChain() {
        // Arrange
        ReserverPayer reserverPayer = ReserverPayer.create(creditCard, identity);
        HotelChain hotelChain = new HotelChain("Test Chain");

        // Act
        reserverPayer.setHotelChain(hotelChain);

        // Assert
        assertEquals(hotelChain, reserverPayer.getHotelChain());
    }
}

