package com.foodorder.mapper.impl;

import com.foodorder.entity.Deliveryman;
import com.foodorder.utils.MemoryStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DeliverymanMemoryMapper {

    @Autowired
    private MemoryStorage storage;

    public Deliveryman selectById(Long id) {
        return storage.getDeliverymanMap().get(id);
    }

    public void insert(Deliveryman deliveryman) {
        if (deliveryman == null) {
            return;
        }
        if (deliveryman.getId() == null) {
            deliveryman.setId(storage.generateDeliverymanId());
        }
        storage.getDeliverymanMap().put(deliveryman.getId(), deliveryman);
    }

    public void updateById(Deliveryman deliveryman) {
        if (deliveryman == null || deliveryman.getId() == null) {
            return;
        }
        storage.getDeliverymanMap().put(deliveryman.getId(), deliveryman);
    }

    public void deleteById(Long id) {
        storage.getDeliverymanMap().remove(id);
    }

    public List<Deliveryman> selectList() {
        return new ArrayList<>(storage.getDeliverymanMap().values());
    }

    public List<Deliveryman> selectByStatus(Integer status) {
        return storage.getDeliverymanMap().values().stream()
                .filter(d -> status.equals(d.getStatus()))
                .toList();
    }

    public Deliveryman selectByPhone(String phone) {
        return storage.getDeliverymanMap().values().stream()
                .filter(d -> phone.equals(d.getPhone()))
                .findFirst()
                .orElse(null);
    }
}