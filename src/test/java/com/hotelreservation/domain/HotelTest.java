package com.hotelreservation.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Currency;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Hotel class.
 */
class HotelTest {

    private Hotel hotel;

    @BeforeEach
    void setUp() {
        hotel = new Hotel(new Name("Grand", "Hotel"));
    }

    @Test
    void testCreateValidHotel() {
        // Arrange
        Name name = new Name("Test", "Hotel");

        // Act
        Hotel hotel = new Hotel(name);

        // Assert
        assertNotNull(hotel);
        assertEquals(name, hotel.getName());
        assertTrue(hotel.getRoomTypes().isEmpty());
        assertTrue(hotel.getRooms().isEmpty());
    }

    @Test
    void testCreateHotelWithNullName() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Hotel(null);
        });
    }

    @Test
    void testAddRoomType() {
        // Arrange
        RoomType roomType = new RoomType(RoomKind.SINGLE, new Money(100.0, Currency.getInstance("USD")));

        // Act
        hotel.addRoomType(roomType);

        // Assert
        assertEquals(1, hotel.getRoomTypes().size());
        assertTrue(hotel.getRoomTypes().contains(roomType));
        assertEquals(hotel, roomType.getHotel());
    }

    @Test
    void testAddNullRoomType() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            hotel.addRoomType(null);
        });
    }

    @Test
    void testAddRoom() {
        // Arrange
        Room room = new Room(101);

        // Act
        hotel.addRoom(room);

        // Assert
        assertEquals(1, hotel.getRooms().size());
        assertTrue(hotel.getRooms().contains(room));
        assertEquals(hotel, room.getHotel());
    }

    @Test
    void testAddNullRoom() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            hotel.addRoom(null);
        });
    }

    @Test
    void testCreateReservation() {
        // Arrange
        RoomType roomType = new RoomType(RoomKind.SINGLE, new Money(100.0, Currency.getInstance("USD")));
        hotel.addRoomType(roomType);
        Date startDate = new Date(2024, 1, 5);
        Date endDate = new Date(2024, 1, 10);
        int reservationNumber = 1;

        // Act
        Reservation reservation = hotel.createReservation(startDate, endDate, roomType, reservationNumber);

        // Assert
        assertNotNull(reservation);
        assertEquals(startDate, reservation.getStartDate());
        assertEquals(endDate, reservation.getEndDate());
        assertEquals(reservationNumber, reservation.getNumber());
    }

    @Test
    void testCreateReservationWithRoomTypeNotInHotel() {
        // Arrange
        RoomType roomType = new RoomType(RoomKind.SINGLE, new Money(100.0, Currency.getInstance("USD")));
        Date startDate = new Date(2024, 1, 5);
        Date endDate = new Date(2024, 1, 10);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            hotel.createReservation(startDate, endDate, roomType, 1);
        });
    }

    @Test
    void testAvailableWithAvailableRooms() {
        // Arrange
        RoomType roomType = new RoomType(RoomKind.SINGLE, new Money(100.0, Currency.getInstance("USD")));
        hotel.addRoomType(roomType);
        Room room = new Room(101);
        room.setRoomType(roomType);
        hotel.addRoom(room);
        Date startDate = new Date(2024, 1, 5);
        Date endDate = new Date(2024, 1, 10);

        // Act
        boolean available = hotel.available(roomType, startDate, endDate);

        // Assert
        assertTrue(available);
    }

    @Test
    void testAvailableWithNoRooms() {
        // Arrange
        RoomType roomType = new RoomType(RoomKind.SINGLE, new Money(100.0, Currency.getInstance("USD")));
        hotel.addRoomType(roomType);
        Date startDate = new Date(2024, 1, 5);
        Date endDate = new Date(2024, 1, 10);

        // Act
        boolean available = hotel.available(roomType, startDate, endDate);

        // Assert
        assertFalse(available);
    }

    @Test
    void testAvailableWithOccupiedRooms() {
        // Arrange
        RoomType roomType = new RoomType(RoomKind.SINGLE, new Money(100.0, Currency.getInstance("USD")));
        hotel.addRoomType(roomType);
        Room room = new Room(101);
        room.setRoomType(roomType);
        hotel.addRoom(room);
        Guest guest = Guest.create(new Name("John", "Doe"), 
                                   new Address("123 Main St", "NY", "NY", "10001", "USA"));
        room.setOccupant(guest);
        Date startDate = new Date(2024, 1, 5);
        Date endDate = new Date(2024, 1, 10);

        // Act
        boolean available = hotel.available(roomType, startDate, endDate);

        // Assert
        assertFalse(available);
    }
}

