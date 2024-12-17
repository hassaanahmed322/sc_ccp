package com.hotelreservation.domain;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a person who makes reservations and pays for them.
 */
public class ReserverPayer {
    private final CreditCard creditCardDetails;
    private final Identity id;
    private final List<Reservation> reservations;
    private HotelChain hotelChain;

    public ReserverPayer(CreditCard creditCardDetails, Identity id) {
        validateCreditCard(creditCardDetails);
        validateIdentity(id);
        
        this.creditCardDetails = creditCardDetails;
        this.id = id;
        this.reservations = new ArrayList<>();
    }

    private void validateCreditCard(CreditCard creditCard) {
        if (creditCard == null) {
            throw new IllegalArgumentException("Credit card details cannot be null");
        }
    }

    private void validateIdentity(Identity identity) {
        if (identity == null) {
            throw new IllegalArgumentException("Identity cannot be null");
        }
    }

    public static ReserverPayer create(CreditCard creditCardDetails, Identity id) {
        return new ReserverPayer(creditCardDetails, id);
    }

    public CreditCard getCreditCardDetails() {
        return creditCardDetails;
    }

    public Identity getId() {
        return id;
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

    public HotelChain getHotelChain() {
        return hotelChain;
    }

    public void setHotelChain(HotelChain hotelChain) {
        this.hotelChain = hotelChain;
    }
}

