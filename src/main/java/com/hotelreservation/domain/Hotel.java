package com.hotelreservation.domain;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a hotel in the hotel chain.
 */
public class Hotel {
    private final Name name;
    private HotelChain hotelChain;
    private HowMany howMany;
    private final List<RoomType> roomTypes;
    private final List<Room> rooms;

    public Hotel(Name name) {
        validateName(name);
        this.name = name;
        this.roomTypes = new ArrayList<>();
        this.rooms = new ArrayList<>();
    }

    private void validateName(Name name) {
        if (name == null) {
            throw new IllegalArgumentException("Hotel name cannot be null");
        }
    }

    public Name getName() {
        return name;
    }

    public HotelChain getHotelChain() {
        return hotelChain;
    }

    public void setHotelChain(HotelChain hotelChain) {
        this.hotelChain = hotelChain;
    }

    public HowMany getHowMany() {
        return howMany;
    }

    public void setHowMany(HowMany howMany) {
        this.howMany = howMany;
    }

    public List<RoomType> getRoomTypes() {
        return new ArrayList<>(roomTypes);
    }

    public void addRoomType(RoomType roomType) {
        if (roomType == null) {
            throw new IllegalArgumentException("Room type cannot be null");
        }
        if (!roomTypes.contains(roomType)) {
            roomTypes.add(roomType);
            roomType.setHotel(this);
        }
    }

    public void removeRoomType(RoomType roomType) {
        roomTypes.remove(roomType);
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
            room.setHotel(this);
        }
    }

    public void removeRoom(Room room) {
        rooms.remove(room);
    }

    public Reservation createReservation(Date startDate, Date endDate, RoomType roomType, int reservationNumber) {
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Start date and end date cannot be null");
        }
        if (roomType == null) {
            throw new IllegalArgumentException("Room type cannot be null");
        }
        if (!roomTypes.contains(roomType)) {
            throw new IllegalArgumentException("Room type does not belong to this hotel");
        }
        
        Date reservationDate = new Date(java.time.LocalDate.now());
        return Reservation.create(reservationDate, startDate, endDate, reservationNumber);
    }

    public boolean available(RoomType roomType, Date startDate, Date endDate) {
        if (roomType == null || startDate == null || endDate == null) {
            return false;
        }
        if (!roomTypes.contains(roomType)) {
            return false;
        }
        
        List<Room> availableRooms = getAvailableRooms(roomType, startDate, endDate);
        return !availableRooms.isEmpty();
    }

    private List<Room> getAvailableRooms(RoomType roomType, Date startDate, Date endDate) {
        List<Room> availableRooms = new ArrayList<>();
        for (Room room : rooms) {
            if (room.getRoomType().equals(roomType) && room.isAvailable()) {
                // Check if room has conflicting reservations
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
}

