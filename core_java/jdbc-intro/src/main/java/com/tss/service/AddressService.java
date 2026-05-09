package com.tss.service;

import com.tss.entity.Address;
import com.tss.entity.Student;

import java.util.List;

public interface AddressService {
    List<Address> getAllAddresses();
    int insertAddress(String city, String state, String pinCode);
    Address getAddressById(int id);
}
