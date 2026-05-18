package com.foodorder.controller;

import com.foodorder.common.Result;
import com.foodorder.entity.Order;
import com.foodorder.entity.OrderItem;
import com.foodorder.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Tag(name = "订单模块")
@RestController
@RequestMapping("/api/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Operation(summary = "创建订单")
    @PostMapping
    public Result<?> create(@RequestBody Map<String, Object> params, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        Long merchantId = ((Number) params.get("merchantId")).longValue();
        Long addressId = ((Number) params.get("addressId")).longValue();
        BigDecimal totalAmount = new BigDecimal(params.get("totalAmount").toString());
        BigDecimal deliveryFee = new BigDecimal(params.get("deliveryFee").toString());
        
        List<Map<String, Object>> itemsData = (List<Map<String, Object>>) params.get("items");
        List<OrderItem> items = itemsData.stream().map(item -> {
            OrderItem orderItem = new OrderItem();
            orderItem.setDishId(((Number) item.get("dishId")).longValue());
            orderItem.setDishName((String) item.get("dishName"));
            orderItem.setDishImage((String) item.get("dishImage"));
            orderItem.setPrice(new BigDecimal(item.get("price").toString()));
            orderItem.setQuantity((Integer) item.get("quantity"));
            return orderItem;
        }).toList();
        
        Order order = orderService.create(userId, merchantId, addressId, items, totalAmount, deliveryFee);
        return Result.success(order);
    }

    @Operation(summary = "获取订单信息")
    @GetMapping("/{id}")
    public Result<?> getById(@PathVariable Long id) {
        Order order = orderService.findById(id);
        return Result.success(order);
    }

    @Operation(summary = "获取订单详情（含商品和地址）")
    @GetMapping("/detail/{id}")
    public Result<?> getOrderDetail(@PathVariable Long id) {
        Map<String, Object> detail = orderService.getOrderDetail(id);
        return Result.success(detail);
    }

    @Operation(summary = "获取用户订单")
    @GetMapping("/user")
    public Result<?> getUserOrders(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        List<Order> orders = orderService.findByUserId(userId);
        return Result.success(orders);
    }

    @Operation(summary = "获取商户订单")
    @GetMapping("/merchant/{merchantId}")
    public Result<?> getMerchantOrders(@PathVariable Long merchantId) {
        List<Order> orders = orderService.findByMerchantId(merchantId);
        return Result.success(orders);
    }

    @Operation(summary = "支付订单")
    @PostMapping("/pay/{id}")
    public Result<?> payOrder(@PathVariable Long id, @RequestBody Map<String, String> params) {
        String payType = params.get("payType");
        Order order = orderService.payOrder(id, payType);
        return Result.success(order);
    }

    @Operation(summary = "接单")
    @PostMapping("/accept/{id}")
    public Result<?> acceptOrder(@PathVariable Long id) {
        Order order = orderService.acceptOrder(id);
        return Result.success(order);
    }

    @Operation(summary = "拒单")
    @PostMapping("/reject/{id}")
    public Result<?> rejectOrder(@PathVariable Long id) {
        Order order = orderService.rejectOrder(id);
        return Result.success(order);
    }

    @Operation(summary = "取消订单")
    @PostMapping("/cancel/{id}")
    public Result<?> cancelOrder(@PathVariable Long id) {
        Order order = orderService.cancelOrder(id);
        return Result.success(order);
    }

    @Operation(summary = "申请退款")
    @PostMapping("/refund/{id}")
    public Result<?> applyRefund(@PathVariable Long id, @RequestBody Map<String, String> params) {
        String reason = params.get("reason");
        Order order = orderService.applyRefund(id, reason);
        return Result.success(order);
    }
}