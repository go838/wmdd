package com.foodorder.service.impl;

import com.foodorder.entity.CartItem;
import com.foodorder.entity.Dish;
import com.foodorder.mapper.impl.CartItemMemoryMapper;
import com.foodorder.mapper.impl.DishMemoryMapper;
import com.foodorder.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartItemMemoryMapper cartItemMapper;

    @Autowired
    private DishMemoryMapper dishMapper;

    @Override
    public void addItem(Long userId, Long merchantId, Long dishId, Integer quantity) {
        CartItem existing = cartItemMapper.selectByUserIdAndDishId(userId, dishId);
        
        Dish dish = dishMapper.selectById(dishId);
        if (dish == null) {
            throw new RuntimeException("菜品不存在");
        }
        
        if (existing != null) {
            int newQuantity = existing.getQuantity() + quantity;
            if (newQuantity > dish.getStock()) {
                throw new RuntimeException("超出库存");
            }
            existing.setQuantity(newQuantity);
            existing.setUpdatedAt(LocalDateTime.now());
            cartItemMapper.updateById(existing);
        } else {
            if (quantity > dish.getStock()) {
                throw new RuntimeException("超出库存");
            }
            CartItem item = new CartItem();
            item.setUserId(userId);
            item.setMerchantId(merchantId);
            item.setDishId(dishId);
            item.setQuantity(quantity);
            item.setCreatedAt(LocalDateTime.now());
            item.setUpdatedAt(LocalDateTime.now());
            cartItemMapper.insert(item);
        }
    }

    @Override
    public void updateQuantity(Long userId, Long dishId, Integer quantity) {
        CartItem item = cartItemMapper.selectByUserIdAndDishId(userId, dishId);
        if (item == null) {
            throw new RuntimeException("购物车项不存在");
        }
        
        Dish dish = dishMapper.selectById(dishId);
        if (quantity > dish.getStock()) {
            throw new RuntimeException("超出库存");
        }
        
        item.setQuantity(quantity);
        item.setUpdatedAt(LocalDateTime.now());
        cartItemMapper.updateById(item);
    }

    @Override
    public void deleteItem(Long userId, Long dishId) {
        CartItem item = cartItemMapper.selectByUserIdAndDishId(userId, dishId);
        if (item != null) {
            cartItemMapper.deleteById(item.getId());
        }
    }

    @Override
    public void clearCart(Long userId) {
        cartItemMapper.deleteByUserId(userId);
    }

    @Override
    public List<CartItem> findByUserId(Long userId) {
        return cartItemMapper.selectByUserId(userId);
    }

    @Override
    public Map<Long, List<CartItem>> groupByMerchant(Long userId) {
        return cartItemMapper.selectByUserId(userId).stream()
                .collect(Collectors.groupingBy(CartItem::getMerchantId));
    }
}