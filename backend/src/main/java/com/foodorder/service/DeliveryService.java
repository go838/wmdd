package com.foodorder.service;

import com.foodorder.entity.Delivery;

import java.util.List;

public interface DeliveryService {
    Delivery create(Long orderId, Long deliverymanId);
    Delivery findById(Long id);
    Delivery findByOrderId(Long orderId);
    List<Delivery> findByDeliverymanId(Long deliverymanId);
    Delivery updateStatus(Long id, String status);
    Delivery assignDeliveryman(Long orderId, Long deliverymanId);
}