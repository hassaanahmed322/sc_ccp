package com.hotelreservation.domain;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a physical room in a hotel.
 */
public class Room {
    private final int number;
    private Hotel hotel;
    private RoomType roomType;
    private Guest occupant;
    private final List<Reservation> reservations;

    public Room(int number) {
        validateNumber(number);
        this.number = number;
        this.reservations = new ArrayList<>();
    }

    private void validateNumber(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("Room number must be positive");
        }
    }

    public int getNumber() {
        return number;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public void setRoomType(RoomType roomType) {
        this.roomType = roomType;
    }

    public Guest getOccupant() {
        return occupant;
    }

    public void setOccupant(Guest occupant) {
        this.occupant = occupant;
    }

    public boolean isOccupied() {
        return occupant != null;
    }

    public boolean isAvailable() {
        return !isOccupied();
    }

    public Guest createGuest() {
        if (isOccupied()) {
            throw new IllegalStateException("Room is already occupied");
        }
        return null; // This method creates a guest, but the actual creation should be done by HotelChain
    }

    public List<Reservation> getReservations() {
        return new ArrayList<>(reservations);
    }

    public void addReservation(Reservation reservation) {
        if (reservation == null) {
            throw new IllegalArgumentException("Reservation cannot be null");
        }
        if (!reservations.contains(reservation)) {
            reservations.add(reservation);
        }
    }

    public void removeReservation(Reservation reservation) {
        reservations.remove(reservation);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Room room = (Room) o;
        return number == room.number;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(number);
    }

    @Override
    public String toString() {
        return "Room " + number;
    }
}

