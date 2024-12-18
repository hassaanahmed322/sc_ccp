package com.hotelreservation.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;
import java.util.Currency;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Money class.
 */
class MoneyTest {

    @Test
    void testCreateValidMoney() {
        // Arrange
        BigDecimal amount = new BigDecimal("100.50");
        Currency currency = Currency.getInstance("USD");

        // Act
        Money money = new Money(amount, currency);

        // Assert
        assertNotNull(money);
        assertEquals(amount, money.getAmount());
        assertEquals(currency, money.getCurrency());
    }

    @Test
    void testCreateMoneyWithDouble() {
        // Arrange
        double amount = 100.50;
        Currency currency = Currency.getInstance("USD");

        // Act
        Money money = new Money(amount, currency);

        // Assert
        assertNotNull(money);
        assertEquals(new BigDecimal("100.50"), money.getAmount());
    }

    @Test
    void testCreateMoneyWithNullAmount() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Money((BigDecimal) null, Currency.getInstance("USD"));
        });
    }

    @Test
    void testCreateMoneyWithNullCurrency() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Money(new BigDecimal("100.50"), null);
        });
    }

    @ParameterizedTest
    @ValueSource(doubles = {-1.0, -100.0, -0.01})
    void testCreateMoneyWithNegativeAmount(double amount) {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new Money(amount, Currency.getInstance("USD"));
        });
    }

    @Test
    void testAddMoney() {
        // Arrange
        Money money1 = new Money(100.50, Currency.getInstance("USD"));
        Money money2 = new Money(50.25, Currency.getInstance("USD"));

        // Act
        Money result = money1.add(money2);

        // Assert
        assertEquals(new BigDecimal("150.75"), result.getAmount());
    }

    @Test
    void testAddMoneyWithDifferentCurrencies() {
        // Arrange
        Money money1 = new Money(100.50, Currency.getInstance("USD"));
        Money money2 = new Money(50.25, Currency.getInstance("EUR"));

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            money1.add(money2);
        });
    }

    @Test
    void testMultiplyMoney() {
        // Arrange
        Money money = new Money(100.50, Currency.getInstance("USD"));

        // Act
        Money result = money.multiply(2.0);

        // Assert
        assertEquals(new BigDecimal("201.00"), result.getAmount());
    }

    @Test
    void testMoneyEquality() {
        // Arrange
        Money money1 = new Money(100.50, Currency.getInstance("USD"));
        Money money2 = new Money(100.50, Currency.getInstance("USD"));

        // Act & Assert
        assertEquals(money1, money2);
        assertEquals(money1.hashCode(), money2.hashCode());
    }

    @Test
    void testMoneyInequality() {
        // Arrange
        Money money1 = new Money(100.50, Currency.getInstance("USD"));
        Money money2 = new Money(200.50, Currency.getInstance("USD"));

        // Act & Assert
        assertNotEquals(money1, money2);
    }
}

