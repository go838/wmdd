package com.foodorder.service;

import com.foodorder.entity.Dish;

import java.util.List;

public interface DishService {
    Dish create(Dish dish);
    List<Dish> findByMerchantId(Long merchantId);
    List<Dish> findByCategory(Long merchantId, String category);
    List<Dish> search(Long merchantId, String keyword);
    Dish findById(Long id);
    Dish update(Dish dish);
    void delete(Long id);
    Dish updateStatus(Long id, Integer status);
    List<String> getCategories(Long merchantId);
    List<Dish> findAll();
}