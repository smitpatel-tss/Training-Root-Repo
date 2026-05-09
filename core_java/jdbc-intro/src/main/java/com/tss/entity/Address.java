package com.tss.entity;

public class Address {
    private int address_id;
    private String city;
    private String state;
    private String pinCode;

    public Address(int address_id, String city, String state, String pinCode) {
        this.address_id = address_id;
        this.city = city;
        this.state = state;
        this.pinCode = pinCode;
    }

    public Address( String city, String state, String pinCode) {
        this.city = city;
        this.state = state;
        this.pinCode = pinCode;
    }

    public int getAddress_id() {
        return address_id;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public String getPinCode() {
        return pinCode;
    }

    @Override
    public String toString() {
        return "ADDRESS -> address_id: " + address_id +
                " | city: " + city +
                " | state: " + state +
                " | pinCode: " + pinCode;
    }
}
