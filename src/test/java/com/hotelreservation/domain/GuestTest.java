package com.hotelreservation.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Guest class.
 */
class GuestTest {

    private Name name;
    private Address address;

    @BeforeEach
    void setUp() {
        name = new Name("John", "Doe");
        address = new Address("123 Main St", "New York", "NY", "10001", "USA");
    }

    @Test
    void testCreateGuest() {
        // Arrange & Act
        Guest guest = Guest.create(name, address);

        // Assert
        assertNotNull(guest);
        assertEquals(name, guest.getName());
        assertEquals(address, guest.getAddressDetails());
        assertFalse(guest.isCheckedIn());
        assertNull(guest.getOccupiedRoom());
    }

    @Test
    void testCreateGuestWithNullName() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Guest(null, address);
        });
    }

    @Test
    void testCreateGuestWithNullAddress() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Guest(name, null);
        });
    }

    @Test
    void testSetOccupiedRoom() {
        // Arrange
        Guest guest = Guest.create(name, address);
        Room room = new Room(101);

        // Act
        guest.setOccupiedRoom(room);

        // Assert
        assertEquals(room, guest.getOccupiedRoom());
        assertTrue(guest.isCheckedIn());
    }

    @Test
    void testIsCheckedIn() {
        // Arrange
        Guest guest = Guest.create(name, address);
        Room room = new Room(101);

        // Act
        guest.setOccupiedRoom(room);

        // Assert
        assertTrue(guest.isCheckedIn());
    }

    @Test
    void testSetHotelChain() {
        // Arrange
        Guest guest = Guest.create(name, address);
        HotelChain hotelChain = new HotelChain("Test Chain");

        // Act
        guest.setHotelChain(hotelChain);

        // Assert
        assertEquals(hotelChain, guest.getHotelChain());
    }
}

