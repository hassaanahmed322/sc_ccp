package com.hotelreservation.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for CreditCard class.
 */
class CreditCardTest {

    @Test
    void testCreateValidCreditCard() {
        // Arrange
        String cardNumber = "1234567890123456";
        String cardHolderName = "John Doe";
        String expiryDate = "12/25";
        String cvv = "123";

        // Act
        CreditCard creditCard = new CreditCard(cardNumber, cardHolderName, expiryDate, cvv);

        // Assert
        assertNotNull(creditCard);
        assertEquals(cardNumber, creditCard.getCardNumber());
        assertEquals(cardHolderName, creditCard.getCardHolderName());
        assertEquals(expiryDate, creditCard.getExpiryDate());
        assertEquals(cvv, creditCard.getCvv());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void testCreateCreditCardWithNullOrEmptyCardNumber(String cardNumber) {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new CreditCard(cardNumber, "John Doe", "12/25", "123");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"123", "12345678901234567890", "abc123", "1234-5678-9012-3456"})
    void testCreateCreditCardWithInvalidCardNumber(String cardNumber) {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new CreditCard(cardNumber, "John Doe", "12/25", "123");
        });
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void testCreateCreditCardWithNullOrEmptyCardHolderName(String name) {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new CreditCard("1234567890123456", name, "12/25", "123");
        });
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "12-25", "1225", "25/12"})
    void testCreateCreditCardWithInvalidExpiryDate(String expiryDate) {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new CreditCard("1234567890123456", "John Doe", expiryDate, "123");
        });
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "12", "12345", "abc"})
    void testCreateCreditCardWithInvalidCvv(String cvv) {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new CreditCard("1234567890123456", "John Doe", "12/25", cvv);
        });
    }

    @Test
    void testCreditCardEquality() {
        // Arrange
        CreditCard card1 = new CreditCard("1234567890123456", "John Doe", "12/25", "123");
        CreditCard card2 = new CreditCard("1234567890123456", "Jane Doe", "01/26", "456");

        // Act & Assert
        assertEquals(card1, card2);
        assertEquals(card1.hashCode(), card2.hashCode());
    }

    @Test
    void testCreditCardInequality() {
        // Arrange
        CreditCard card1 = new CreditCard("1234567890123456", "John Doe", "12/25", "123");
        CreditCard card2 = new CreditCard("6543210987654321", "John Doe", "12/25", "123");

        // Act & Assert
        assertNotEquals(card1, card2);
    }
}

