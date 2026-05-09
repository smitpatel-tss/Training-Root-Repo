package com.tss.repository;

import com.tss.entity.Address;

import java.util.List;

public interface AddressRepository {
    List<Address> getAllAddresses();
    int insertAddress(Address address);
    Address getAddressById(int id);
}
