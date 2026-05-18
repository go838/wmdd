package com.foodorder.service;

import com.foodorder.entity.Deliveryman;

import java.util.List;

public interface DeliverymanService {
    Deliveryman create(Deliveryman deliveryman);
    List<Deliveryman> findAll();
    Deliveryman findById(Long id);
    Deliveryman update(Deliveryman deliveryman);
    void delete(Long id);
    Deliveryman updateStatus(Long id, Integer status);
}