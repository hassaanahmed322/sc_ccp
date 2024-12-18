package com.hotelreservation.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Identity class.
 */
class IdentityTest {

    @Test
    void testCreateValidIdentity() {
        // Arrange
        String idNumber = "P123456";
        Identity.IdentityType type = Identity.IdentityType.PASSPORT;

        // Act
        Identity identity = new Identity(idNumber, type);

        // Assert
        assertNotNull(identity);
        assertEquals(idNumber, identity.getIdNumber());
        assertEquals(type, identity.getType());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void testCreateIdentityWithNullOrEmptyIdNumber(String idNumber) {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Identity(idNumber, Identity.IdentityType.PASSPORT);
        });
    }

    @Test
    void testCreateIdentityWithNullType() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Identity("P123456", null);
        });
    }

    @ParameterizedTest
    @EnumSource(Identity.IdentityType.class)
    void testCreateIdentityWithAllTypes(Identity.IdentityType type) {
        // Arrange
        String idNumber = "ID123";

        // Act
        Identity identity = new Identity(idNumber, type);

        // Assert
        assertNotNull(identity);
        assertEquals(type, identity.getType());
    }

    @Test
    void testIdentityEquality() {
        // Arrange
        Identity identity1 = new Identity("P123456", Identity.IdentityType.PASSPORT);
        Identity identity2 = new Identity("P123456", Identity.IdentityType.PASSPORT);

        // Act & Assert
        assertEquals(identity1, identity2);
        assertEquals(identity1.hashCode(), identity2.hashCode());
    }

    @Test
    void testIdentityInequality() {
        // Arrange
        Identity identity1 = new Identity("P123456", Identity.IdentityType.PASSPORT);
        Identity identity2 = new Identity("P123456", Identity.IdentityType.DRIVERS_LICENSE);

        // Act & Assert
        assertNotEquals(identity1, identity2);
    }
}

