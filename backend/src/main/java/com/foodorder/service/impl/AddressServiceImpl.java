package com.foodorder.service.impl;

import com.foodorder.entity.Address;
import com.foodorder.mapper.impl.AddressMemoryMapper;
import com.foodorder.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AddressServiceImpl implements AddressService {

    @Autowired
    private AddressMemoryMapper addressMapper;

    @Override
    public Address create(Address address) {
        address.setCreatedAt(LocalDateTime.now());
        address.setUpdatedAt(LocalDateTime.now());
        if (address.getIsDefault() == null) {
            address.setIsDefault(0);
        }
        if (address.getIsDefault() == 1) {
            clearDefault(address.getUserId());
        }
        addressMapper.insert(address);
        return address;
    }

    @Override
    public List<Address> findByUserId(Long userId) {
        return addressMapper.selectByUserId(userId);
    }

    @Override
    public Address findById(Long id) {
        return addressMapper.selectById(id);
    }

    @Override
    public Address update(Address address) {
        address.setUpdatedAt(LocalDateTime.now());
        if (address.getIsDefault() == 1) {
            clearDefault(address.getUserId());
        }
        addressMapper.updateById(address);
        return address;
    }

    @Override
    public void delete(Long id) {
        addressMapper.deleteById(id);
    }

    @Override
    public Address setDefault(Long userId, Long addressId) {
        clearDefault(userId);
        
        Address address = addressMapper.selectById(addressId);
        if (address != null) {
            address.setIsDefault(1);
            address.setUpdatedAt(LocalDateTime.now());
            addressMapper.updateById(address);
        }
        return address;
    }

    private void clearDefault(Long userId) {
        List<Address> addresses = addressMapper.selectByUserId(userId);
        for (Address addr : addresses) {
            if (addr.getIsDefault() == 1) {
                addr.setIsDefault(0);
                addressMapper.updateById(addr);
            }
        }
    }
}