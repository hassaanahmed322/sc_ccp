package com.hotelreservation.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Currency;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for HotelChain class.
 */
class HotelChainTest {

    private HotelChain hotelChain;

    @BeforeEach
    void setUp() {
        hotelChain = new HotelChain("Grand Hotels");
    }

    @Test
    void testCreateValidHotelChain() {
        // Arrange & Act
        HotelChain chain = new HotelChain("Test Chain");

        // Assert
        assertNotNull(chain);
        assertEquals("Test Chain", chain.getName());
        assertTrue(chain.getHotels().isEmpty());
        assertTrue(chain.getReserverPayers().isEmpty());
        assertTrue(chain.getGuests().isEmpty());
    }

    @Test
    void testCreateHotelChainWithNullName() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new HotelChain(null);
        });
    }

    @Test
    void testCreateHotelChainWithEmptyName() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new HotelChain("   ");
        });
    }

    @Test
    void testAddHotel() {
        // Arrange
        Hotel hotel = new Hotel(new Name("Grand", "Hotel"));

        // Act
        hotelChain.addHotel(hotel);

        // Assert
        assertEquals(1, hotelChain.getHotels().size());
        assertTrue(hotelChain.getHotels().contains(hotel));
        assertEquals(hotelChain, hotel.getHotelChain());
    }

    @Test
    void testAddNullHotel() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            hotelChain.addHotel(null);
        });
    }

    @Test
    void testCreateReserverPayer() {
        // Arrange
        CreditCard creditCard = new CreditCard("1234567890123456", "John Doe", "12/25", "123");
        Identity identity = new Identity("P123456", Identity.IdentityType.PASSPORT);

        // Act
        ReserverPayer reserverPayer = hotelChain.createReserverPayer(creditCard, identity);

        // Assert
        assertNotNull(reserverPayer);
        assertEquals(1, hotelChain.getReserverPayers().size());
        assertTrue(hotelChain.getReserverPayers().contains(reserverPayer));
    }

    @Test
    void testMakeReservation() {
        // Arrange
        CreditCard creditCard = new CreditCard("1234567890123456", "John Doe", "12/25", "123");
        Identity identity = new Identity("P123456", Identity.IdentityType.PASSPORT);
        ReserverPayer reserverPayer = hotelChain.createReserverPayer(creditCard, identity);
        
        Hotel hotel = new Hotel(new Name("Grand", "Hotel"));
        hotelChain.addHotel(hotel);
        
        RoomType roomType = new RoomType(RoomKind.SINGLE, new Money(100.0, Currency.getInstance("USD")));
        hotel.addRoomType(roomType);
        
        Room room = new Room(101);
        room.setRoomType(roomType);
        hotel.addRoom(room);
        
        Date startDate = new Date(2024, 1, 5);
        Date endDate = new Date(2024, 1, 10);

        // Act
        Reservation reservation = hotelChain.makeReservation(
            reserverPayer, hotel, roomType, startDate, endDate, 1
        );

        // Assert
        assertNotNull(reservation);
        assertEquals(reserverPayer, reservation.getReserverPayer());
        assertEquals(roomType, reservation.getRoomType());
        assertEquals(1, reserverPayer.getReservations().size());
    }

    @Test
    void testMakeReservationWithUnavailableRoom() {
        // Arrange
        CreditCard creditCard = new CreditCard("1234567890123456", "John Doe", "12/25", "123");
        Identity identity = new Identity("P123456", Identity.IdentityType.PASSPORT);
        ReserverPayer reserverPayer = hotelChain.createReserverPayer(creditCard, identity);
        
        Hotel hotel = new Hotel(new Name("Grand", "Hotel"));
        hotelChain.addHotel(hotel);
        
        RoomType roomType = new RoomType(RoomKind.SINGLE, new Money(100.0, Currency.getInstance("USD")));
        hotel.addRoomType(roomType);
        
        Date startDate = new Date(2024, 1, 5);
        Date endDate = new Date(2024, 1, 10);

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> {
            hotelChain.makeReservation(reserverPayer, hotel, roomType, startDate, endDate, 1);
        });
    }

    @Test
    void testCancelReservation() {
        // Arrange
        CreditCard creditCard = new CreditCard("1234567890123456", "John Doe", "12/25", "123");
        Identity identity = new Identity("P123456", Identity.IdentityType.PASSPORT);
        ReserverPayer reserverPayer = hotelChain.createReserverPayer(creditCard, identity);
        
        Hotel hotel = new Hotel(new Name("Grand", "Hotel"));
        hotelChain.addHotel(hotel);
        
        RoomType roomType = new RoomType(RoomKind.SINGLE, new Money(100.0, Currency.getInstance("USD")));
        hotel.addRoomType(roomType);
        
        Room room = new Room(101);
        room.setRoomType(roomType);
        hotel.addRoom(room);
        
        Date startDate = new Date(2024, 1, 5);
        Date endDate = new Date(2024, 1, 10);
        
        Reservation reservation = hotelChain.makeReservation(
            reserverPayer, hotel, roomType, startDate, endDate, 1
        );

        // Act
        hotelChain.cancelReservation(reservation);

        // Assert
        assertTrue(reserverPayer.getReservations().isEmpty());
    }

    @Test
    void testCheckInGuest() {
        // Arrange
        Guest guest = Guest.create(new Name("John", "Doe"), 
                                   new Address("123 Main St", "NY", "NY", "10001", "USA"));
        hotelChain.addGuest(guest);
        
        Hotel hotel = new Hotel(new Name("Grand", "Hotel"));
        hotelChain.addHotel(hotel);
        
        RoomType roomType = new RoomType(RoomKind.SINGLE, new Money(100.0, Currency.getInstance("USD")));
        hotel.addRoomType(roomType);
        
        Room room = new Room(101);
        room.setRoomType(roomType);
        hotel.addRoom(room);
        
        CreditCard creditCard = new CreditCard("1234567890123456", "John Doe", "12/25", "123");
        Identity identity = new Identity("P123456", Identity.IdentityType.PASSPORT);
        ReserverPayer reserverPayer = hotelChain.createReserverPayer(creditCard, identity);
        
        Date startDate = new Date(2024, 1, 5);
        Date endDate = new Date(2024, 1, 10);
        
        Reservation reservation = hotelChain.makeReservation(
            reserverPayer, hotel, roomType, startDate, endDate, 1
        );
        reservation.addRoom(room);

        // Act
        hotelChain.checkInGuest(guest, room, reservation);

        // Assert
        assertTrue(room.isOccupied());
        assertEquals(guest, room.getOccupant());
        assertTrue(guest.isCheckedIn());
    }

    @Test
    void testCheckOutGuest() {
        // Arrange
        Guest guest = Guest.create(new Name("John", "Doe"), 
                                   new Address("123 Main St", "NY", "NY", "10001", "USA"));
        hotelChain.addGuest(guest);
        
        Room room = new Room(101);
        room.setOccupant(guest);
        guest.setOccupiedRoom(room);

        // Act
        hotelChain.checkOutGuest(guest, room);

        // Assert
        assertFalse(room.isOccupied());
        assertNull(room.getOccupant());
        assertFalse(guest.isCheckedIn());
    }
}

