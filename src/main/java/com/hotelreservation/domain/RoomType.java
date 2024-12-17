package com.hotelreservation.domain;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a type of room with its characteristics.
 */
public class RoomType {
    private final RoomKind kind;
    private final Money cost;
    private Hotel hotel;
    private final List<Room> rooms;
    private final List<Reservation> reservations;

    public RoomType(RoomKind kind, Money cost) {
        validateKind(kind);
        validateCost(cost);
        
        this.kind = kind;
        this.cost = cost;
        this.rooms = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    private void validateKind(RoomKind kind) {
        if (kind == null) {
            throw new IllegalArgumentException("Room kind cannot be null");
        }
    }

    private void validateCost(Money cost) {
        if (cost == null) {
            throw new IllegalArgumentException("Cost cannot be null");
        }
    }

    public RoomKind getKind() {
        return kind;
    }

    public Money getCost() {
        return cost;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public List<Room> getRooms() {
        return new ArrayList<>(rooms);
    }

    public void addRoom(Room room) {
        if (room == null) {
            throw new IllegalArgumentException("Room cannot be null");
        }
        if (!rooms.contains(room)) {
            rooms.add(room);
        }
    }

    public void removeRoom(Room room) {
        rooms.remove(room);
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
}

