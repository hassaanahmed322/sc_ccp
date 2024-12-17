package com.hotelreservation.domain;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a hotel chain managing multiple hotels.
 */
public class HotelChain {
    private final String name;
    private final List<ReserverPayer> reserverPayers;
    private final List<Hotel> hotels;
    private final List<Guest> guests;

    public HotelChain(String name) {
        validateName(name);
        this.name = name;
        this.reserverPayers = new ArrayList<>();
        this.hotels = new ArrayList<>();
        this.guests = new ArrayList<>();
    }

    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Hotel chain name cannot be null or empty");
        }
    }

    public String getName() {
        return name;
    }

    public List<ReserverPayer> getReserverPayers() {
        return new ArrayList<>(reserverPayers);
    }

    public List<Hotel> getHotels() {
        return new ArrayList<>(hotels);
    }

    public List<Guest> getGuests() {
        return new ArrayList<>(guests);
    }

    public void addReserverPayer(ReserverPayer reserverPayer) {
        if (reserverPayer == null) {
            throw new IllegalArgumentException("ReserverPayer cannot be null");
        }
        if (!reserverPayers.contains(reserverPayer)) {
            reserverPayers.add(reserverPayer);
            reserverPayer.setHotelChain(this);
        }
    }

    public void addHotel(Hotel hotel) {
        if (hotel == null) {
            throw new IllegalArgumentException("Hotel cannot be null");
        }
        if (!hotels.contains(hotel)) {
            hotels.add(hotel);
            hotel.setHotelChain(this);
        }
    }

    public void addGuest(Guest guest) {
        if (guest == null) {
            throw new IllegalArgumentException("Guest cannot be null");
        }
        if (!guests.contains(guest)) {
            guests.add(guest);
            guest.setHotelChain(this);
        }
    }

    public ReserverPayer createReserverPayer(CreditCard creditCard, Identity identity) {
        if (creditCard == null || identity == null) {
            throw new IllegalArgumentException("Credit card and identity cannot be null");
        }
        
        ReserverPayer reserverPayer = ReserverPayer.create(creditCard, identity);
        addReserverPayer(reserverPayer);
        return reserverPayer;
    }

    public Reservation makeReservation(ReserverPayer reserverPayer, Hotel hotel, 
                                      RoomType roomType, Date startDate, Date endDate, 
                                      int reservationNumber) {
        if (!canMakeReservation(reserverPayer, hotel, roomType, startDate, endDate)) {
            throw new IllegalStateException("Cannot make reservation: validation failed");
        }
        
        if (!hotel.available(roomType, startDate, endDate)) {
            throw new IllegalStateException("No available rooms of the requested type for the specified dates");
        }
        
        Reservation reservation = hotel.createReservation(startDate, endDate, roomType, reservationNumber);
        reservation.setReserverPayer(reserverPayer);
        reservation.setRoomType(roomType);
        reserverPayer.addReservation(reservation);
        roomType.addReservation(reservation);
        
        // Assign available rooms to the reservation
        List<Room> availableRooms = getAvailableRooms(hotel, roomType, startDate, endDate);
        for (Room room : availableRooms) {
            reservation.addRoom(room);
            room.addReservation(reservation);
        }
        
        return reservation;
    }

    private List<Room> getAvailableRooms(Hotel hotel, RoomType roomType, Date startDate, Date endDate) {
        List<Room> availableRooms = new ArrayList<>();
        for (Room room : hotel.getRooms()) {
            if (room.getRoomType().equals(roomType) && room.isAvailable()) {
                boolean hasConflict = false;
                for (Reservation reservation : room.getReservations()) {
                    if (datesOverlap(reservation.getStartDate(), reservation.getEndDate(), startDate, endDate)) {
                        hasConflict = true;
                        break;
                    }
                }
                if (!hasConflict) {
                    availableRooms.add(room);
                }
            }
        }
        return availableRooms;
    }

    private boolean datesOverlap(Date start1, Date end1, Date start2, Date end2) {
        return !(start1.isAfter(end2) || end1.isBefore(start2));
    }

    public void cancelReservation(Reservation reservation) {
        if (!canCancelReservation(reservation)) {
            throw new IllegalStateException("Cannot cancel reservation: validation failed");
        }
        
        if (reservation.getReserverPayer() != null) {
            reservation.getReserverPayer().removeReservation(reservation);
        }
        
        if (reservation.getRoomType() != null) {
            reservation.getRoomType().removeReservation(reservation);
        }
        
        for (Room room : reservation.getRooms()) {
            room.removeReservation(reservation);
        }
    }

    public void checkInGuest(Guest guest, Room room, Reservation reservation) {
        if (!canCheckInGuest(guest, room, reservation)) {
            throw new IllegalStateException("Cannot check in guest: validation failed");
        }
        
        if (room.isOccupied()) {
            throw new IllegalStateException("Room is already occupied");
        }
        
        room.setOccupant(guest);
        guest.setOccupiedRoom(room);
    }

    public void checkOutGuest(Guest guest, Room room) {
        if (!canCheckOutGuest(guest, room)) {
            throw new IllegalStateException("Cannot check out guest: validation failed");
        }
        
        if (!room.isOccupied() || !room.getOccupant().equals(guest)) {
            throw new IllegalStateException("Guest is not occupying this room");
        }
        
        room.setOccupant(null);
        guest.setOccupiedRoom(null);
    }

    private boolean canMakeReservation(ReserverPayer reserverPayer, Hotel hotel, 
                                      RoomType roomType, Date startDate, Date endDate) {
        if (reserverPayer == null || hotel == null || roomType == null || 
            startDate == null || endDate == null) {
            return false;
        }
        if (!reserverPayers.contains(reserverPayer)) {
            return false;
        }
        if (!hotels.contains(hotel)) {
            return false;
        }
        if (!hotel.getRoomTypes().contains(roomType)) {
            return false;
        }
        if (startDate.isAfter(endDate) || startDate.isEqual(endDate)) {
            return false;
        }
        return true;
    }

    private boolean canCancelReservation(Reservation reservation) {
        if (reservation == null) {
            return false;
        }
        // Check if reservation exists in the system
        for (ReserverPayer rp : reserverPayers) {
            if (rp.getReservations().contains(reservation)) {
                return true;
            }
        }
        return false;
    }

    private boolean canCheckInGuest(Guest guest, Room room, Reservation reservation) {
        if (guest == null || room == null || reservation == null) {
            return false;
        }
        if (!guests.contains(guest)) {
            return false;
        }
        if (!reservation.getRooms().contains(room)) {
            return false;
        }
        if (room.isOccupied()) {
            return false;
        }
        return true;
    }

    private boolean canCheckOutGuest(Guest guest, Room room) {
        if (guest == null || room == null) {
            return false;
        }
        if (!guests.contains(guest)) {
            return false;
        }
        if (!room.isOccupied()) {
            return false;
        }
        if (!room.getOccupant().equals(guest)) {
            return false;
        }
        return true;
    }
}

