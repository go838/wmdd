package com.foodorder.service.impl;

import com.foodorder.entity.Deliveryman;
import com.foodorder.mapper.impl.DeliverymanMemoryMapper;
import com.foodorder.service.DeliverymanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeliverymanServiceImpl implements DeliverymanService {

    @Autowired
    private DeliverymanMemoryMapper deliverymanMapper;

    @Override
    public Deliveryman create(Deliveryman deliveryman) {
        deliveryman.setStatus(1);
        deliveryman.setCreatedAt(LocalDateTime.now());
        deliveryman.setUpdatedAt(LocalDateTime.now());
        deliverymanMapper.insert(deliveryman);
        return deliveryman;
    }

    @Override
    public List<Deliveryman> findAll() {
        return deliverymanMapper.selectList();
    }

    @Override
    public Deliveryman findById(Long id) {
        return deliverymanMapper.selectById(id);
    }

    @Override
    public Deliveryman update(Deliveryman deliveryman) {
        deliveryman.setUpdatedAt(LocalDateTime.now());
        deliverymanMapper.updateById(deliveryman);
        return deliveryman;
    }

    @Override
    public void delete(Long id) {
        deliverymanMapper.deleteById(id);
    }

    @Override
    public Deliveryman updateStatus(Long id, Integer status) {
        Deliveryman deliveryman = deliverymanMapper.selectById(id);
        if (deliveryman == null) {
            throw new RuntimeException("配送员不存在");
        }
        deliveryman.setStatus(status);
        deliveryman.setUpdatedAt(LocalDateTime.now());
        deliverymanMapper.updateById(deliveryman);
        return deliveryman;
    }
}