package com.foodorder.mapper.impl;

import com.foodorder.entity.Merchant;
import com.foodorder.utils.MemoryStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class MerchantMemoryMapper {

    @Autowired
    private MemoryStorage storage;

    public Merchant selectById(Long id) {
        return storage.getMerchantMap().get(id);
    }

    public void insert(Merchant merchant) {
        if (merchant == null) {
            return;
        }
        if (merchant.getId() == null) {
            merchant.setId(storage.generateMerchantId());
        }
        storage.getMerchantMap().put(merchant.getId(), merchant);
    }

    public void updateById(Merchant merchant) {
        if (merchant == null || merchant.getId() == null) {
            return;
        }
        storage.getMerchantMap().put(merchant.getId(), merchant);
    }

    public void deleteById(Long id) {
        storage.getMerchantMap().remove(id);
    }

    public List<Merchant> selectList() {
        return new ArrayList<>(storage.getMerchantMap().values());
    }

    public List<Merchant> selectByStatus(Integer status) {
        return storage.getMerchantMap().values().stream()
                .filter(m -> status.equals(m.getStatus()))
                .toList();
    }

    public Merchant selectByUserId(Long userId) {
        return storage.getMerchantMap().values().stream()
                .filter(m -> userId.equals(m.getUserId()))
                .findFirst()
                .orElse(null);
    }

    public List<Merchant> selectByName(String name) {
        return storage.getMerchantMap().values().stream()
                .filter(m -> m.getName().contains(name))
                .toList();
    }
}