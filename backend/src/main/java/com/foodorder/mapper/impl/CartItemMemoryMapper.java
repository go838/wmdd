package com.foodorder.mapper.impl;

import com.foodorder.entity.CartItem;
import com.foodorder.utils.MemoryStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CartItemMemoryMapper {

    @Autowired
    private MemoryStorage storage;

    public CartItem selectById(Long id) {
        return storage.getCartItemMap().get(id);
    }

    public void insert(CartItem cartItem) {
        if (cartItem == null) {
            return;
        }
        if (cartItem.getId() == null) {
            cartItem.setId(storage.generateCartItemId());
        }
        storage.getCartItemMap().put(cartItem.getId(), cartItem);
    }

    public void updateById(CartItem cartItem) {
        if (cartItem == null || cartItem.getId() == null) {
            return;
        }
        storage.getCartItemMap().put(cartItem.getId(), cartItem);
    }

    public void deleteById(Long id) {
        storage.getCartItemMap().remove(id);
    }

    public List<CartItem> selectByUserId(Long userId) {
        return storage.getCartItemMap().values().stream()
                .filter(c -> userId.equals(c.getUserId()))
                .toList();
    }

    public List<CartItem> selectByUserIdAndMerchantId(Long userId, Long merchantId) {
        return storage.getCartItemMap().values().stream()
                .filter(c -> userId.equals(c.getUserId()) && merchantId.equals(c.getMerchantId()))
                .toList();
    }

    public CartItem selectByUserIdAndDishId(Long userId, Long dishId) {
        return storage.getCartItemMap().values().stream()
                .filter(c -> userId.equals(c.getUserId()) && dishId.equals(c.getDishId()))
                .findFirst()
                .orElse(null);
    }

    public void deleteByUserId(Long userId) {
        storage.getCartItemMap().entrySet().removeIf(entry -> userId.equals(entry.getValue().getUserId()));
    }

    public void deleteByUserIdAndMerchantId(Long userId, Long merchantId) {
        storage.getCartItemMap().entrySet().removeIf(entry -> 
            userId.equals(entry.getValue().getUserId()) && merchantId.equals(entry.getValue().getMerchantId()));
    }
}