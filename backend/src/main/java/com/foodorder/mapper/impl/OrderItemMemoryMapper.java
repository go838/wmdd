package com.foodorder.mapper.impl;

import com.foodorder.entity.OrderItem;
import com.foodorder.utils.MemoryStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class OrderItemMemoryMapper {

    @Autowired
    private MemoryStorage storage;

    public OrderItem selectById(Long id) {
        return storage.getOrderItemMap().get(id);
    }

    public void insert(OrderItem orderItem) {
        if (orderItem == null) {
            return;
        }
        if (orderItem.getId() == null) {
            orderItem.setId(storage.generateOrderItemId());
        }
        storage.getOrderItemMap().put(orderItem.getId(), orderItem);
    }

    public void updateById(OrderItem orderItem) {
        if (orderItem == null || orderItem.getId() == null) {
            return;
        }
        storage.getOrderItemMap().put(orderItem.getId(), orderItem);
    }

    public void deleteById(Long id) {
        storage.getOrderItemMap().remove(id);
    }

    public List<OrderItem> selectByOrderId(Long orderId) {
        return storage.getOrderItemMap().values().stream()
                .filter(oi -> orderId.equals(oi.getOrderId()))
                .toList();
    }

    public void deleteByOrderId(Long orderId) {
        storage.getOrderItemMap().entrySet().removeIf(entry -> orderId.equals(entry.getValue().getOrderId()));
    }
}