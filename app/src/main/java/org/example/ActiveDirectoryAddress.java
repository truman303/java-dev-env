package org.example;

public record ActiveDirectoryAddress(String fullAddress) {

    public ActiveDirectoryAddress {
        if (fullAddress == null) {
            throw new IllegalArgumentException("Full address cannot be null");
        }
    }

    public String getFullAddress() {
        return fullAddress;
    }

    public String getDomain() {
        return fullAddress.split("@")[1];
    }

    public String getUsername() {
        return fullAddress.split("@")[0];
    }
}