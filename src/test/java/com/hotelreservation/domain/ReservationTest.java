package com.hotelreservation.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Currency;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Reservation class.
 */
class ReservationTest {

    private Date reservationDate;
    private Date startDate;
    private Date endDate;

    @BeforeEach
    void setUp() {
        reservationDate = new Date(2024, 1, 1);
        startDate = new Date(2024, 1, 5);
        endDate = new Date(2024, 1, 10);
    }

    @Test
    void testCreateValidReservation() {
        // Arrange
        int reservationNumber = 1;

        // Act
        Reservation reservation = Reservation.create(reservationDate, startDate, endDate, reservationNumber);

        // Assert
        assertNotNull(reservation);
        assertEquals(reservationDate, reservation.getReservationDate());
        assertEquals(startDate, reservation.getStartDate());
        assertEquals(endDate, reservation.getEndDate());
        assertEquals(reservationNumber, reservation.getNumber());
    }

    @Test
    void testCreateReservationWithNullReservationDate() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            Reservation.create(null, startDate, endDate, 1);
        });
    }

    @Test
    void testCreateReservationWithNullStartDate() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            Reservation.create(reservationDate, null, endDate, 1);
        });
    }

    @Test
    void testCreateReservationWithNullEndDate() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            Reservation.create(reservationDate, startDate, null, 1);
        });
    }

    @Test
    void testCreateReservationWithStartDateAfterEndDate() {
        // Arrange
        Date start = new Date(2024, 1, 10);
        Date end = new Date(2024, 1, 5);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            Reservation.create(reservationDate, start, end, 1);
        });
    }

    @Test
    void testCreateReservationWithStartDateEqualToEndDate() {
        // Arrange
        Date sameDate = new Date(2024, 1, 5);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            Reservation.create(reservationDate, sameDate, sameDate, 1);
        });
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -100})
    void testCreateReservationWithInvalidNumber(int reservationNumber) {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            Reservation.create(reservationDate, startDate, endDate, reservationNumber);
        });
    }

    @Test
    void testAddRoom() {
        // Arrange
        Reservation reservation = Reservation.create(reservationDate, startDate, endDate, 1);
        Room room = new Room(101);

        // Act
        reservation.addRoom(room);

        // Assert
        assertEquals(1, reservation.getRooms().size());
        assertTrue(reservation.getRooms().contains(room));
    }

    @Test
    void testAddNullRoom() {
        // Arrange
        Reservation reservation = Reservation.create(reservationDate, startDate, endDate, 1);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            reservation.addRoom(null);
        });
    }

    @Test
    void testSetReserverPayer() {
        // Arrange
        Reservation reservation = Reservation.create(reservationDate, startDate, endDate, 1);
        CreditCard creditCard = new CreditCard("1234567890123456", "John Doe", "12/25", "123");
        Identity identity = new Identity("P123456", Identity.IdentityType.PASSPORT);
        ReserverPayer reserverPayer = ReserverPayer.create(creditCard, identity);

        // Act
        reservation.setReserverPayer(reserverPayer);

        // Assert
        assertEquals(reserverPayer, reservation.getReserverPayer());
    }

    @Test
    void testSetRoomType() {
        // Arrange
        Reservation reservation = Reservation.create(reservationDate, startDate, endDate, 1);
        RoomType roomType = new RoomType(RoomKind.SINGLE, new Money(100.0, Currency.getInstance("USD")));

        // Act
        reservation.setRoomType(roomType);

        // Assert
        assertEquals(roomType, reservation.getRoomType());
    }

    @Test
    void testGetDurationInDays() {
        // Arrange
        Reservation reservation = Reservation.create(reservationDate, startDate, endDate, 1);

        // Act
        long duration = reservation.getDurationInDays();

        // Assert
        assertEquals(5, duration);
    }
}

