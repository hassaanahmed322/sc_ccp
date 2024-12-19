package com.hotelreservation;

import com.hotelreservation.domain.*;

import java.util.Currency;

/**
 * Main program demonstrating all use cases of the hotel reservation system.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("Hotel Reservation System - Use Case Demo");
        System.out.println("==========================================\n");

        // Use Case 1: Create Hotel Chain
        System.out.println("USE CASE 1: Creating Hotel Chain");
        System.out.println("-----------------------------------");
        HotelChain hotelChain = new HotelChain("Grand Hotels International");
        System.out.println("Created Hotel Chain: " + hotelChain.getName());
        System.out.println();

        // Use Case 2: Create Hotels
        System.out.println("USE CASE 2: Creating Hotels");
        System.out.println("-----------------------------------");
        Hotel hotel1 = new Hotel(new Name("Grand", "Plaza"));
        Hotel hotel2 = new Hotel(new Name("Grand", "Tower"));
        hotelChain.addHotel(hotel1);
        hotelChain.addHotel(hotel2);
        System.out.println("Created Hotel 1: " + hotel1.getName().getFullName());
        System.out.println("Created Hotel 2: " + hotel2.getName().getFullName());
        System.out.println("Total Hotels in Chain: " + hotelChain.getHotels().size());
        System.out.println();

        // Use Case 3: Create Room Types
        System.out.println("USE CASE 3: Creating Room Types");
        System.out.println("-----------------------------------");
        RoomType singleRoom = new RoomType(RoomKind.SINGLE, new Money(100.0, Currency.getInstance("USD")));
        RoomType doubleRoom = new RoomType(RoomKind.DOUBLE, new Money(150.0, Currency.getInstance("USD")));
        RoomType suiteRoom = new RoomType(RoomKind.SUITE, new Money(250.0, Currency.getInstance("USD")));
        
        hotel1.addRoomType(singleRoom);
        hotel1.addRoomType(doubleRoom);
        hotel1.addRoomType(suiteRoom);
        
        System.out.println("Created Room Types for Hotel 1:");
        System.out.println("  - " + singleRoom.getKind() + " Room: " + singleRoom.getCost());
        System.out.println("  - " + doubleRoom.getKind() + " Room: " + doubleRoom.getCost());
        System.out.println("  - " + suiteRoom.getKind() + " Room: " + suiteRoom.getCost());
        System.out.println();

        // Use Case 4: Create Rooms
        System.out.println("USE CASE 4: Creating Rooms");
        System.out.println("-----------------------------------");
        Room room101 = new Room(101);
        Room room102 = new Room(102);
        Room room201 = new Room(201);
        Room room202 = new Room(202);
        Room room301 = new Room(301);
        
        room101.setRoomType(singleRoom);
        room102.setRoomType(singleRoom);
        room201.setRoomType(doubleRoom);
        room202.setRoomType(doubleRoom);
        room301.setRoomType(suiteRoom);
        
        hotel1.addRoom(room101);
        hotel1.addRoom(room102);
        hotel1.addRoom(room201);
        hotel1.addRoom(room202);
        hotel1.addRoom(room301);
        
        System.out.println("Created Rooms for Hotel 1:");
        System.out.println("  - Room " + room101.getNumber() + " (" + room101.getRoomType().getKind() + ")");
        System.out.println("  - Room " + room102.getNumber() + " (" + room102.getRoomType().getKind() + ")");
        System.out.println("  - Room " + room201.getNumber() + " (" + room201.getRoomType().getKind() + ")");
        System.out.println("  - Room " + room202.getNumber() + " (" + room202.getRoomType().getKind() + ")");
        System.out.println("  - Room " + room301.getNumber() + " (" + room301.getRoomType().getKind() + ")");
        System.out.println("Total Rooms: " + hotel1.getRooms().size());
        System.out.println();

        // Use Case 5: Create ReserverPayer
        System.out.println("USE CASE 5: Creating ReserverPayer");
        System.out.println("-----------------------------------");
        CreditCard creditCard = new CreditCard("4532123456789012", "John Smith", "12/25", "123");
        Identity identity = new Identity("P987654", Identity.IdentityType.PASSPORT);
        ReserverPayer reserverPayer = hotelChain.createReserverPayer(creditCard, identity);
        System.out.println("Created ReserverPayer:");
        System.out.println("  - ID: " + reserverPayer.getId().getIdNumber() + " (" + reserverPayer.getId().getType() + ")");
        System.out.println("  - Credit Card: ****" + creditCard.getCardNumber().substring(creditCard.getCardNumber().length() - 4));
        System.out.println();

        // Use Case 6: Check Room Availability
        System.out.println("USE CASE 6: Checking Room Availability");
        System.out.println("-----------------------------------");
        Date checkInDate = new Date(2024, 6, 15);
        Date checkOutDate = new Date(2024, 6, 20);
        
        boolean singleAvailable = hotel1.available(singleRoom, checkInDate, checkOutDate);
        boolean doubleAvailable = hotel1.available(doubleRoom, checkInDate, checkOutDate);
        boolean suiteAvailable = hotel1.available(suiteRoom, checkInDate, checkOutDate);
        
        System.out.println("Availability for " + checkInDate + " to " + checkOutDate + ":");
        System.out.println("  - Single Room: " + (singleAvailable ? "Available" : "Not Available"));
        System.out.println("  - Double Room: " + (doubleAvailable ? "Available" : "Not Available"));
        System.out.println("  - Suite Room: " + (suiteAvailable ? "Available" : "Not Available"));
        System.out.println();

        // Use Case 7: Make Reservation
        System.out.println("USE CASE 7: Making Reservation");
        System.out.println("-----------------------------------");
        Reservation reservation1 = hotelChain.makeReservation(
            reserverPayer, hotel1, singleRoom, checkInDate, checkOutDate, 1001
        );
        System.out.println("Created Reservation #" + reservation1.getNumber() + ":");
        System.out.println("  - Room Type: " + reservation1.getRoomType().getKind());
        System.out.println("  - Check-in: " + reservation1.getStartDate());
        System.out.println("  - Check-out: " + reservation1.getEndDate());
        System.out.println("  - Duration: " + reservation1.getDurationInDays() + " days");
        System.out.println("  - Rooms Assigned: " + reservation1.getRooms().size());
        System.out.println("  - Total Cost: " + reservation1.getRoomType().getCost().multiply(reservation1.getDurationInDays()));
        System.out.println();

        // Use Case 8: Create Guest
        System.out.println("USE CASE 8: Creating Guest");
        System.out.println("-----------------------------------");
        Guest guest1 = Guest.create(
            new Name("John", "Smith"),
            new Address("123 Main Street", "New York", "NY", "10001", "USA")
        );
        hotelChain.addGuest(guest1);
        System.out.println("Created Guest:");
        System.out.println("  - Name: " + guest1.getName().getFullName());
        System.out.println("  - Address: " + guest1.getAddressDetails());
        System.out.println();

        // Use Case 9: Check In Guest
        System.out.println("USE CASE 9: Checking In Guest");
        System.out.println("-----------------------------------");
        Room reservedRoom = reservation1.getRooms().get(0);
        hotelChain.checkInGuest(guest1, reservedRoom, reservation1);
        System.out.println("Checked In Guest:");
        System.out.println("  - Guest: " + guest1.getName().getFullName());
        System.out.println("  - Room: " + reservedRoom.getNumber());
        System.out.println("  - Room Type: " + reservedRoom.getRoomType().getKind());
        System.out.println("  - Room Status: " + (reservedRoom.isOccupied() ? "Occupied" : "Available"));
        System.out.println();

        // Use Case 10: Make Another Reservation
        System.out.println("USE CASE 10: Making Another Reservation");
        System.out.println("-----------------------------------");
        Date checkInDate2 = new Date(2024, 7, 1);
        Date checkOutDate2 = new Date(2024, 7, 5);
        
        Reservation reservation2 = hotelChain.makeReservation(
            reserverPayer, hotel1, doubleRoom, checkInDate2, checkOutDate2, 1002
        );
        System.out.println("Created Reservation #" + reservation2.getNumber() + ":");
        System.out.println("  - Room Type: " + reservation2.getRoomType().getKind());
        System.out.println("  - Check-in: " + reservation2.getStartDate());
        System.out.println("  - Check-out: " + reservation2.getEndDate());
        System.out.println("  - Duration: " + reservation2.getDurationInDays() + " days");
        System.out.println("  - Total Cost: " + reservation2.getRoomType().getCost().multiply(reservation2.getDurationInDays()));
        System.out.println();

        // Use Case 11: View All Reservations
        System.out.println("USE CASE 11: Viewing All Reservations");
        System.out.println("-----------------------------------");
        System.out.println("ReserverPayer has " + reserverPayer.getReservations().size() + " reservation(s):");
        for (Reservation reservation : reserverPayer.getReservations()) {
            System.out.println("  - Reservation #" + reservation.getNumber() + 
                             ": " + reservation.getRoomType().getKind() + 
                             " from " + reservation.getStartDate() + 
                             " to " + reservation.getEndDate());
        }
        System.out.println();

        // Use Case 12: Check Out Guest
        System.out.println("USE CASE 12: Checking Out Guest");
        System.out.println("-----------------------------------");
        hotelChain.checkOutGuest(guest1, reservedRoom);
        System.out.println("Checked Out Guest:");
        System.out.println("  - Guest: " + guest1.getName().getFullName());
        System.out.println("  - Room: " + reservedRoom.getNumber());
        System.out.println("  - Room Status: " + (reservedRoom.isOccupied() ? "Occupied" : "Available"));
        System.out.println("  - Guest Checked In: " + (guest1.isCheckedIn() ? "Yes" : "No"));
        System.out.println();

        // Use Case 13: Cancel Reservation
        System.out.println("USE CASE 13: Canceling Reservation");
        System.out.println("-----------------------------------");
        System.out.println("Before cancellation: " + reserverPayer.getReservations().size() + " reservation(s)");
        hotelChain.cancelReservation(reservation2);
        System.out.println("After cancellation: " + reserverPayer.getReservations().size() + " reservation(s)");
        System.out.println("Reservation #" + reservation2.getNumber() + " has been canceled.");
        System.out.println();

        // Use Case 14: Create HowMany
        System.out.println("USE CASE 14: Creating HowMany");
        System.out.println("-----------------------------------");
        HowMany howMany = new HowMany(5);
        hotel1.setHowMany(howMany);
        System.out.println("Created HowMany: " + howMany.getNumber());
        System.out.println("Associated with Hotel: " + hotel1.getName().getFullName());
        System.out.println();

        System.out.println("==========================================");
        System.out.println("All Use Cases Demonstrated Successfully!");
        System.out.println("==========================================");
    }
}

