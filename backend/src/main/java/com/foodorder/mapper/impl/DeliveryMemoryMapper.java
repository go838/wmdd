package com.foodorder.mapper.impl;

import com.foodorder.entity.Delivery;
import com.foodorder.utils.MemoryStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DeliveryMemoryMapper {

    @Autowired
    private MemoryStorage storage;

    public Delivery selectById(Long id) {
        return storage.getDeliveryMap().get(id);
    }

    public void insert(Delivery delivery) {
        if (delivery == null) {
            return;
        }
        if (delivery.getId() == null) {
            delivery.setId(storage.generateDeliveryId());
        }
        storage.getDeliveryMap().put(delivery.getId(), delivery);
    }

    public void updateById(Delivery delivery) {
        if (delivery == null || delivery.getId() == null) {
            return;
        }
        storage.getDeliveryMap().put(delivery.getId(), delivery);
    }

    public void deleteById(Long id) {
        storage.getDeliveryMap().remove(id);
    }

    public List<Delivery> selectList() {
        return new ArrayList<>(storage.getDeliveryMap().values());
    }

    public Delivery selectByOrderId(Long orderId) {
        return storage.getDeliveryMap().values().stream()
                .filter(d -> orderId.equals(d.getOrderId()))
                .findFirst()
                .orElse(null);
    }

    public List<Delivery> selectByDeliverymanId(Long deliverymanId) {
        return storage.getDeliveryMap().values().stream()
                .filter(d -> deliverymanId.equals(d.getDeliverymanId()))
                .toList();
    }

    public List<Delivery> selectByStatus(String status) {
        return storage.getDeliveryMap().values().stream()
                .filter(d -> status.equals(d.getStatus()))
                .toList();
    }
}