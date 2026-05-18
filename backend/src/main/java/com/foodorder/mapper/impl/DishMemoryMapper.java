package com.foodorder.mapper.impl;

import com.foodorder.entity.Dish;
import com.foodorder.utils.MemoryStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DishMemoryMapper {

    @Autowired
    private MemoryStorage storage;

    public Dish selectById(Long id) {
        return storage.getDishMap().get(id);
    }

    public void insert(Dish dish) {
        if (dish == null) {
            return;
        }
        if (dish.getId() == null) {
            dish.setId(storage.generateDishId());
        }
        storage.getDishMap().put(dish.getId(), dish);
    }

    public void updateById(Dish dish) {
        if (dish == null || dish.getId() == null) {
            return;
        }
        storage.getDishMap().put(dish.getId(), dish);
    }

    public void deleteById(Long id) {
        storage.getDishMap().remove(id);
    }

    public List<Dish> selectList() {
        return new ArrayList<>(storage.getDishMap().values());
    }

    public List<Dish> selectAll() {
        return new ArrayList<>(storage.getDishMap().values());
    }

    public List<Dish> selectByMerchantId(Long merchantId) {
        return storage.getDishMap().values().stream()
                .filter(d -> merchantId.equals(d.getMerchantId()))
                .toList();
    }

    public List<Dish> selectByMerchantIdAndStatus(Long merchantId, Integer status) {
        return storage.getDishMap().values().stream()
                .filter(d -> merchantId.equals(d.getMerchantId()) && status.equals(d.getStatus()))
                .toList();
    }

    public List<Dish> selectByCategory(String category) {
        return storage.getDishMap().values().stream()
                .filter(d -> category.equals(d.getCategory()))
                .toList();
    }

    public List<Dish> selectByName(String name) {
        return storage.getDishMap().values().stream()
                .filter(d -> d.getName().contains(name))
                .toList();
    }

    public List<Dish> search(Long merchantId, String category, String keyword) {
        return storage.getDishMap().values().stream()
                .filter(d -> {
                    boolean match = true;
                    if (merchantId != null && !merchantId.equals(d.getMerchantId())) {
                        match = false;
                    }
                    if (category != null && !category.equals(d.getCategory())) {
                        match = false;
                    }
                    if (keyword != null && !d.getName().contains(keyword)) {
                        match = false;
                    }
                    return match;
                })
                .toList();
    }
}