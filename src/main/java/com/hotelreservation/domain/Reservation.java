package com.hotelreservation.domain;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a hotel reservation.
 */
public class Reservation {
    private final Date reservationDate;
    private final Date startDate;
    private final Date endDate;
    private final int number;
    private ReserverPayer reserverPayer;
    private RoomType roomType;
    private final List<Room> rooms;
    private HowMany howMany;

    public Reservation(Date reservationDate, Date startDate, Date endDate, int number) {
        validateReservationDate(reservationDate);
        validateStartDate(startDate);
        validateEndDate(endDate);
        validateDateRange(startDate, endDate);
        validateNumber(number);
        
        this.reservationDate = reservationDate;
        this.startDate = startDate;
        this.endDate = endDate;
        this.number = number;
        this.rooms = new ArrayList<>();
    }

    private void validateReservationDate(Date reservationDate) {
        if (reservationDate == null) {
            throw new IllegalArgumentException("Reservation date cannot be null");
        }
    }

    private void validateStartDate(Date startDate) {
        if (startDate == null) {
            throw new IllegalArgumentException("Start date cannot be null");
        }
    }

    private void validateEndDate(Date endDate) {
        if (endDate == null) {
            throw new IllegalArgumentException("End date cannot be null");
        }
    }

    private void validateDateRange(Date startDate, Date endDate) {
        if (startDate.isAfter(endDate) || startDate.isEqual(endDate)) {
            throw new IllegalArgumentException("Start date must be before end date");
        }
    }

    private void validateNumber(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("Reservation number must be positive");
        }
    }

    public static Reservation create(Date reservationDate, Date startDate, Date endDate, int number) {
        return new Reservation(reservationDate, startDate, endDate, number);
    }

    public Date getReservationDate() {
        return reservationDate;
    }

    public Date getStartDate() {
        return startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public int getNumber() {
        return number;
    }

    public ReserverPayer getReserverPayer() {
        return reserverPayer;
    }

    public void setReserverPayer(ReserverPayer reserverPayer) {
        this.reserverPayer = reserverPayer;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public void setRoomType(RoomType roomType) {
        this.roomType = roomType;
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

    public HowMany getHowMany() {
        return howMany;
    }

    public void setHowMany(HowMany howMany) {
        this.howMany = howMany;
    }

    public long getDurationInDays() {
        return startDate.daysBetween(endDate);
    }
}

