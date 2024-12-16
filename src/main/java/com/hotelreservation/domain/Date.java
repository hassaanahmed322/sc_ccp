package com.hotelreservation.domain;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Value object representing a date.
 */
public class Date {
    private final LocalDate localDate;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public Date(LocalDate localDate) {
        validateDate(localDate);
        this.localDate = localDate;
    }

    public Date(int year, int month, int day) {
        this(LocalDate.of(year, month, day));
    }

    public Date(String dateString) {
        this(LocalDate.parse(dateString, FORMATTER));
    }

    private void validateDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }
    }

    public LocalDate getLocalDate() {
        return localDate;
    }

    public boolean isBefore(Date other) {
        return this.localDate.isBefore(other.localDate);
    }

    public boolean isAfter(Date other) {
        return this.localDate.isAfter(other.localDate);
    }

    public boolean isEqual(Date other) {
        return this.localDate.isEqual(other.localDate);
    }

    public long daysBetween(Date other) {
        return Math.abs(java.time.temporal.ChronoUnit.DAYS.between(this.localDate, other.localDate));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Date date = (Date) o;
        return localDate.equals(date.localDate);
    }

    @Override
    public int hashCode() {
        return localDate.hashCode();
    }

    @Override
    public String toString() {
        return localDate.format(FORMATTER);
    }
}

