package com.foodorder.service;

import com.foodorder.entity.Address;

import java.util.List;

public interface AddressService {
    Address create(Address address);
    List<Address> findByUserId(Long userId);
    Address findById(Long id);
    Address update(Address address);
    void delete(Long id);
    Address setDefault(Long userId, Long addressId);
}