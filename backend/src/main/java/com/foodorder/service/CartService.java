package com.foodorder.service;

import com.foodorder.entity.CartItem;

import java.util.List;
import java.util.Map;

public interface CartService {
    void addItem(Long userId, Long merchantId, Long dishId, Integer quantity);
    void updateQuantity(Long userId, Long dishId, Integer quantity);
    void deleteItem(Long userId, Long dishId);
    void clearCart(Long userId);
    List<CartItem> findByUserId(Long userId);
    Map<Long, List<CartItem>> groupByMerchant(Long userId);
}