package com.hotelreservation.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Currency;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for RoomType class.
 */
class RoomTypeTest {

    private RoomKind kind;
    private Money cost;

    @BeforeEach
    void setUp() {
        kind = RoomKind.SINGLE;
        cost = new Money(100.0, Currency.getInstance("USD"));
    }

    @Test
    void testCreateValidRoomType() {
        // Arrange & Act
        RoomType roomType = new RoomType(kind, cost);

        // Assert
        assertNotNull(roomType);
        assertEquals(kind, roomType.getKind());
        assertEquals(cost, roomType.getCost());
        assertTrue(roomType.getRooms().isEmpty());
        assertTrue(roomType.getReservations().isEmpty());
    }

    @Test
    void testCreateRoomTypeWithNullKind() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new RoomType(null, cost);
        });
    }

    @Test
    void testCreateRoomTypeWithNullCost() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new RoomType(kind, null);
        });
    }

    @Test
    void testAddRoom() {
        // Arrange
        RoomType roomType = new RoomType(kind, cost);
        Room room = new Room(101);

        // Act
        roomType.addRoom(room);

        // Assert
        assertEquals(1, roomType.getRooms().size());
        assertTrue(roomType.getRooms().contains(room));
    }

    @Test
    void testAddNullRoom() {
        // Arrange
        RoomType roomType = new RoomType(kind, cost);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            roomType.addRoom(null);
        });
    }

    @Test
    void testAddReservation() {
        // Arrange
        RoomType roomType = new RoomType(kind, cost);
        Reservation reservation = Reservation.create(
            new Date(2024, 1, 1),
            new Date(2024, 1, 5),
            new Date(2024, 1, 10),
            1
        );

        // Act
        roomType.addReservation(reservation);

        // Assert
        assertEquals(1, roomType.getReservations().size());
        assertTrue(roomType.getReservations().contains(reservation));
    }

    @Test
    void testAddNullReservation() {
        // Arrange
        RoomType roomType = new RoomType(kind, cost);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            roomType.addReservation(null);
        });
    }

    @Test
    void testSetHotel() {
        // Arrange
        RoomType roomType = new RoomType(kind, cost);
        Hotel hotel = new Hotel(new Name("Grand", "Hotel"));

        // Act
        roomType.setHotel(hotel);

        // Assert
        assertEquals(hotel, roomType.getHotel());
    }
}

