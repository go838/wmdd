package com.foodorder.controller;

import com.foodorder.common.Result;
import com.foodorder.entity.CartItem;
import com.foodorder.service.CartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

@Tag(name = "购物车模块")
@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Operation(summary = "添加购物车")
    @PostMapping("/add")
    public Result<?> addItem(@RequestBody Map<String, Object> params, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        Long merchantId = ((Number) params.get("merchantId")).longValue();
        Long dishId = ((Number) params.get("dishId")).longValue();
        Integer quantity = (Integer) params.get("quantity");
        cartService.addItem(userId, merchantId, dishId, quantity);
        return Result.success();
    }

    @Operation(summary = "更新数量")
    @PutMapping("/update")
    public Result<?> updateQuantity(@RequestBody Map<String, Object> params, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        Long dishId = ((Number) params.get("dishId")).longValue();
        Integer quantity = (Integer) params.get("quantity");
        cartService.updateQuantity(userId, dishId, quantity);
        return Result.success();
    }

    @Operation(summary = "删除购物车项")
    @DeleteMapping("/{dishId}")
    public Result<?> deleteItem(@PathVariable Long dishId, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        cartService.deleteItem(userId, dishId);
        return Result.success();
    }

    @Operation(summary = "清空购物车")
    @DeleteMapping("/clear")
    public Result<?> clearCart(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        cartService.clearCart(userId);
        return Result.success();
    }

    @Operation(summary = "获取购物车")
    @GetMapping
    public Result<?> getCart(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        List<CartItem> items = cartService.findByUserId(userId);
        return Result.success(items);
    }

    @Operation(summary = "按商户分组")
    @GetMapping("/group")
    public Result<?> groupByMerchant(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        Map<Long, List<CartItem>> grouped = cartService.groupByMerchant(userId);
        return Result.success(grouped);
    }
}