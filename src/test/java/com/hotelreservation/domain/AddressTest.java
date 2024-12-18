package com.hotelreservation.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Address class.
 */
class AddressTest {

    @Test
    void testCreateValidAddress() {
        // Arrange
        String street = "123 Main St";
        String city = "New York";
        String state = "NY";
        String zipCode = "10001";
        String country = "USA";

        // Act
        Address address = new Address(street, city, state, zipCode, country);

        // Assert
        assertNotNull(address);
        assertEquals(street, address.getStreet());
        assertEquals(city, address.getCity());
        assertEquals(state, address.getState());
        assertEquals(zipCode, address.getZipCode());
        assertEquals(country, address.getCountry());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void testCreateAddressWithNullOrEmptyStreet(String street) {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Address(street, "New York", "NY", "10001", "USA");
        });
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void testCreateAddressWithNullOrEmptyCity(String city) {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Address("123 Main St", city, "NY", "10001", "USA");
        });
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void testCreateAddressWithNullOrEmptyState(String state) {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Address("123 Main St", "New York", state, "10001", "USA");
        });
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void testCreateAddressWithNullOrEmptyZipCode(String zipCode) {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Address("123 Main St", "New York", "NY", zipCode, "USA");
        });
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void testCreateAddressWithNullOrEmptyCountry(String country) {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Address("123 Main St", "New York", "NY", "10001", country);
        });
    }

    @Test
    void testAddressEquality() {
        // Arrange
        Address address1 = new Address("123 Main St", "New York", "NY", "10001", "USA");
        Address address2 = new Address("123 Main St", "New York", "NY", "10001", "USA");

        // Act & Assert
        assertEquals(address1, address2);
        assertEquals(address1.hashCode(), address2.hashCode());
    }

    @Test
    void testAddressInequality() {
        // Arrange
        Address address1 = new Address("123 Main St", "New York", "NY", "10001", "USA");
        Address address2 = new Address("456 Oak Ave", "New York", "NY", "10001", "USA");

        // Act & Assert
        assertNotEquals(address1, address2);
    }

    @Test
    void testAddressToString() {
        // Arrange
        Address address = new Address("123 Main St", "New York", "NY", "10001", "USA");

        // Act & Assert
        assertTrue(address.toString().contains("123 Main St"));
        assertTrue(address.toString().contains("New York"));
    }
}

