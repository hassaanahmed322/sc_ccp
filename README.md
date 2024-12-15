# Hotel Reservation System

## Project Overview

This project implements a hotel reservation system based on a UML class diagram. The system follows object-oriented design principles, clean code practices, defensive programming techniques, and comprehensive unit testing strategies.

The system allows users to:
- Create and manage hotel chains
- Create hotels with different room types
- Make, view, and cancel reservations
- Check in and check out guests
- Manage room availability

## Project Structure

```
sc_ccp/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── hotelreservation/
│   │               ├── Main.java
│   │               └── domain/
│   │                   ├── Address.java
│   │                   ├── CreditCard.java
│   │                   ├── Date.java
│   │                   ├── Guest.java
│   │                   ├── Hotel.java
│   │                   ├── HotelChain.java
│   │                   ├── HowMany.java
│   │                   ├── Identity.java
│   │                   ├── Money.java
│   │                   ├── Name.java
│   │                   ├── Reservation.java
│   │                   ├── ReserverPayer.java
│   │                   ├── Room.java
│   │                   ├── RoomKind.java
│   │                   └── RoomType.java
│   └── test/
│       └── java/
│           └── com/
│               └── hotelreservation/
│                   └── domain/
│                       ├── AddressTest.java
│                       ├── CreditCardTest.java
│                       ├── DateTest.java
│                       ├── GuestTest.java
│                       ├── HotelChainTest.java
│                       ├── HotelTest.java
│                       ├── HowManyTest.java
│                       ├── IdentityTest.java
│                       ├── MoneyTest.java
│                       ├── NameTest.java
│                       ├── ReservationTest.java
│                       ├── ReserverPayerTest.java
│                       ├── RoomTest.java
│                       └── RoomTypeTest.java
├── pom.xml
└── README.md
```

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher

## Building the Project

To build the project, run the following command in the project root directory:

```bash
mvn clean compile
```

This will compile all source files and prepare the project for execution.

## Running the Main Program

To run the main program that demonstrates all use cases:

```bash
mvn exec:java -Dexec.mainClass="com.hotelreservation.Main"
```

Or if you prefer to compile and run manually:

```bash
mvn compile
java -cp target/classes com.hotelreservation.Main
```

## Executing Tests

To run all unit tests:

```bash
mvn test
```

To run tests with detailed output:

```bash
mvn test -X
```

To run a specific test class:

```bash
mvn test -Dtest=CreditCardTest
```

## Test Coverage

The project includes comprehensive unit tests for all domain classes:

- **Value Objects**: CreditCard, Identity, Name, Address, Money, Date
- **Domain Classes**: ReserverPayer, Guest, Hotel, HotelChain, Room, RoomType, Reservation, HowMany

All tests follow:
- **AAA (Arrange-Act-Assert) pattern**
- **Parameterized tests** for boundary conditions and invalid inputs
- **Normal cases, boundary conditions, and invalid input validation**

## Key Features

### Defensive Programming
- All constructor parameters are validated
- Invalid inputs throw appropriate exceptions
- Object states are protected from illegal transitions

### Clean Code Principles
- Meaningful class, method, and variable names
- Small, focused methods with single responsibilities
- Proper separation of concerns
- No code duplication

### Object-Oriented Design
- Proper encapsulation
- Value objects for domain concepts
- Clear relationships between classes
- Follows UML diagram specifications exactly

## Use Cases Demonstrated

The main program demonstrates the following use cases:

1. Creating Hotel Chain
2. Creating Hotels
3. Creating Room Types
4. Creating Rooms
5. Creating ReserverPayer
6. Checking Room Availability
7. Making Reservations
8. Creating Guests
9. Checking In Guests
10. Making Multiple Reservations
11. Viewing All Reservations
12. Checking Out Guests
13. Canceling Reservations
14. Creating HowMany

## GitHub Repository

Repository Link: https://github.com/hassaanahmed322/sc_ccp.git

## Author

- Name: [Your Name]
- Roll Number: [Your Roll Number]
- Program: [Your Program]
- Course: [Course Name]
- Semester: [Semester]
- Time: [Time]

## License

This project is created for educational purposes.

