package com.foodorder.service.impl;

import com.foodorder.entity.Delivery;
import com.foodorder.entity.Order;
import com.foodorder.mapper.impl.DeliveryMemoryMapper;
import com.foodorder.mapper.impl.OrderMemoryMapper;
import com.foodorder.service.DeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeliveryServiceImpl implements DeliveryService {

    @Autowired
    private DeliveryMemoryMapper deliveryMapper;

    @Autowired
    private OrderMemoryMapper orderMapper;

    @Override
    public Delivery create(Long orderId, Long deliverymanId) {
        Delivery delivery = new Delivery();
        delivery.setOrderId(orderId);
        delivery.setDeliverymanId(deliverymanId);
        delivery.setStatus("ASSIGNED");
        delivery.setCreatedAt(LocalDateTime.now());
        delivery.setUpdatedAt(LocalDateTime.now());
        deliveryMapper.insert(delivery);
        
        Order order = orderMapper.selectById(orderId);
        if (order != null) {
            order.setStatus("DELIVERING");
            order.setUpdatedAt(LocalDateTime.now());
            orderMapper.updateById(order);
        }
        
        return delivery;
    }

    @Override
    public Delivery findById(Long id) {
        return deliveryMapper.selectById(id);
    }

    @Override
    public Delivery findByOrderId(Long orderId) {
        return deliveryMapper.selectByOrderId(orderId);
    }

    @Override
    public List<Delivery> findByDeliverymanId(Long deliverymanId) {
        return deliveryMapper.selectByDeliverymanId(deliverymanId);
    }

    @Override
    public Delivery updateStatus(Long id, String status) {
        Delivery delivery = deliveryMapper.selectById(id);
        if (delivery == null) {
            throw new RuntimeException("配送记录不存在");
        }
        
        delivery.setStatus(status);
        delivery.setUpdatedAt(LocalDateTime.now());
        
        if ("PICKED_UP".equals(status)) {
            delivery.setPickUpTime(LocalDateTime.now());
        } else if ("DELIVERED".equals(status)) {
            delivery.setDeliverTime(LocalDateTime.now());
            
            Order order = orderMapper.selectById(delivery.getOrderId());
            if (order != null) {
                order.setStatus("COMPLETED");
                order.setUpdatedAt(LocalDateTime.now());
                orderMapper.updateById(order);
            }
        }
        
        deliveryMapper.updateById(delivery);
        return delivery;
    }

    @Override
    public Delivery assignDeliveryman(Long orderId, Long deliverymanId) {
        Delivery existing = deliveryMapper.selectByOrderId(orderId);
        if (existing != null) {
            existing.setDeliverymanId(deliverymanId);
            existing.setUpdatedAt(LocalDateTime.now());
            deliveryMapper.updateById(existing);
            return existing;
        }
        return create(orderId, deliverymanId);
    }
}