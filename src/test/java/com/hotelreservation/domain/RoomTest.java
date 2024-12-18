package com.hotelreservation.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Currency;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Room class.
 */
class RoomTest {

    private RoomType roomType;

    @BeforeEach
    void setUp() {
        roomType = new RoomType(RoomKind.SINGLE, new Money(100.0, Currency.getInstance("USD")));
    }

    @Test
    void testCreateValidRoom() {
        // Arrange
        int roomNumber = 101;

        // Act
        Room room = new Room(roomNumber);

        // Assert
        assertNotNull(room);
        assertEquals(roomNumber, room.getNumber());
        assertFalse(room.isOccupied());
        assertTrue(room.isAvailable());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -100})
    void testCreateRoomWithInvalidNumber(int roomNumber) {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Room(roomNumber);
        });
    }

    @Test
    void testSetRoomType() {
        // Arrange
        Room room = new Room(101);

        // Act
        room.setRoomType(roomType);

        // Assert
        assertEquals(roomType, room.getRoomType());
    }

    @Test
    void testSetOccupant() {
        // Arrange
        Room room = new Room(101);
        Guest guest = Guest.create(new Name("John", "Doe"), 
                                   new Address("123 Main St", "NY", "NY", "10001", "USA"));

        // Act
        room.setOccupant(guest);

        // Assert
        assertEquals(guest, room.getOccupant());
        assertTrue(room.isOccupied());
        assertFalse(room.isAvailable());
    }

    @Test
    void testCreateGuestWhenRoomIsOccupied() {
        // Arrange
        Room room = new Room(101);
        Guest guest = Guest.create(new Name("John", "Doe"), 
                                   new Address("123 Main St", "NY", "NY", "10001", "USA"));
        room.setOccupant(guest);

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> {
            room.createGuest();
        });
    }

    @Test
    void testAddReservation() {
        // Arrange
        Room room = new Room(101);
        Reservation reservation = Reservation.create(
            new Date(2024, 1, 1),
            new Date(2024, 1, 5),
            new Date(2024, 1, 10),
            1
        );

        // Act
        room.addReservation(reservation);

        // Assert
        assertEquals(1, room.getReservations().size());
        assertTrue(room.getReservations().contains(reservation));
    }

    @Test
    void testAddNullReservation() {
        // Arrange
        Room room = new Room(101);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            room.addReservation(null);
        });
    }

    @Test
    void testRoomEquality() {
        // Arrange
        Room room1 = new Room(101);
        Room room2 = new Room(101);

        // Act & Assert
        assertEquals(room1, room2);
        assertEquals(room1.hashCode(), room2.hashCode());
    }

    @Test
    void testRoomInequality() {
        // Arrange
        Room room1 = new Room(101);
        Room room2 = new Room(102);

        // Act & Assert
        assertNotEquals(room1, room2);
    }
}

