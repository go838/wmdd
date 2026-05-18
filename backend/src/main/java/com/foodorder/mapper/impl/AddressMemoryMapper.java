package com.foodorder.mapper.impl;

import com.foodorder.entity.Address;
import com.foodorder.utils.MemoryStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class AddressMemoryMapper {

    @Autowired
    private MemoryStorage storage;

    public Address selectById(Long id) {
        return storage.getAddressMap().get(id);
    }

    public void insert(Address address) {
        if (address == null) {
            return;
        }
        if (address.getId() == null) {
            address.setId(storage.generateAddressId());
        }
        storage.getAddressMap().put(address.getId(), address);
    }

    public void updateById(Address address) {
        if (address == null || address.getId() == null) {
            return;
        }
        storage.getAddressMap().put(address.getId(), address);
    }

    public void deleteById(Long id) {
        storage.getAddressMap().remove(id);
    }

    public List<Address> selectByUserId(Long userId) {
        return storage.getAddressMap().values().stream()
                .filter(a -> userId.equals(a.getUserId()))
                .toList();
    }

    public Address selectDefaultByUserId(Long userId) {
        return storage.getAddressMap().values().stream()
                .filter(a -> userId.equals(a.getUserId()) && a.getIsDefault() == 1)
                .findFirst()
                .orElse(null);
    }
}