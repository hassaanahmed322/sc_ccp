package com.hotelreservation.domain;

/**
 * Value object representing identity information.
 */
public class Identity {
    private final String idNumber;
    private final IdentityType type;

    public Identity(String idNumber, IdentityType type) {
        validateIdNumber(idNumber);
        validateType(type);
        
        this.idNumber = idNumber;
        this.type = type;
    }

    private void validateIdNumber(String idNumber) {
        if (idNumber == null || idNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("ID number cannot be null or empty");
        }
    }

    private void validateType(IdentityType type) {
        if (type == null) {
            throw new IllegalArgumentException("Identity type cannot be null");
        }
    }

    public String getIdNumber() {
        return idNumber;
    }

    public IdentityType getType() {
        return type;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Identity identity = (Identity) o;
        return idNumber.equals(identity.idNumber) && type == identity.type;
    }

    @Override
    public int hashCode() {
        return idNumber.hashCode() + type.hashCode();
    }

    public enum IdentityType {
        PASSPORT, DRIVERS_LICENSE, NATIONAL_ID
    }
}

