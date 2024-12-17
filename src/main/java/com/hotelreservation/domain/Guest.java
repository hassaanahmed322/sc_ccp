package com.hotelreservation.domain;

/**
 * Represents a guest staying at a hotel.
 */
public class Guest {
    private final Name name;
    private final Address addressDetails;
    private Room occupiedRoom;
    private HotelChain hotelChain;

    public Guest(Name name, Address addressDetails) {
        validateName(name);
        validateAddress(addressDetails);
        
        this.name = name;
        this.addressDetails = addressDetails;
    }

    private void validateName(Name name) {
        if (name == null) {
            throw new IllegalArgumentException("Name cannot be null");
        }
    }

    private void validateAddress(Address address) {
        if (address == null) {
            throw new IllegalArgumentException("Address cannot be null");
        }
    }

    public static Guest create(Name name, Address addressDetails) {
        return new Guest(name, addressDetails);
    }

    public Name getName() {
        return name;
    }

    public Address getAddressDetails() {
        return addressDetails;
    }

    public Room getOccupiedRoom() {
        return occupiedRoom;
    }

    public void setOccupiedRoom(Room occupiedRoom) {
        this.occupiedRoom = occupiedRoom;
    }

    public HotelChain getHotelChain() {
        return hotelChain;
    }

    public void setHotelChain(HotelChain hotelChain) {
        this.hotelChain = hotelChain;
    }

    public boolean isCheckedIn() {
        return occupiedRoom != null;
    }
}

