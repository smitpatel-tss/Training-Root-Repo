package com.tss.service;

import com.tss.entity.Address;
import com.tss.repository.AddressRepository;
import com.tss.repository.AddressRepositoryImpl;

import java.util.List;

public class AddressServiceImpl implements AddressService{
    private AddressRepository repository;

    public AddressServiceImpl(){
        repository=new AddressRepositoryImpl();
    }
    @Override
    public List<Address> getAllAddresses() {
        return repository.getAllAddresses();
    }

    @Override
    public int insertAddress(String city, String state, String pinCode) {
        return repository.insertAddress(new Address(city,state,pinCode));
    }

    @Override
    public Address getAddressById(int id) {
        return repository.getAddressById(id);
    }
}
