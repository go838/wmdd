package com.foodorder.controller;

import com.foodorder.common.Result;
import com.foodorder.entity.Delivery;
import com.foodorder.service.DeliveryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Tag(name = "配送模块")
@RestController
@RequestMapping("/api/delivery")
public class DeliveryController {

    @Autowired
    private DeliveryService deliveryService;

    @Operation(summary = "创建配送记录")
    @PostMapping
    public Result<?> create(@RequestBody Map<String, Object> params) {
        Long orderId = ((Number) params.get("orderId")).longValue();
        Long deliverymanId = ((Number) params.get("deliverymanId")).longValue();
        Delivery delivery = deliveryService.create(orderId, deliverymanId);
        return Result.success(delivery);
    }

    @Operation(summary = "获取配送详情")
    @GetMapping("/{id}")
    public Result<?> getById(@PathVariable Long id) {
        Delivery delivery = deliveryService.findById(id);
        return Result.success(delivery);
    }

    @Operation(summary = "获取订单配送信息")
    @GetMapping("/order/{orderId}")
    public Result<?> getByOrderId(@PathVariable Long orderId) {
        Delivery delivery = deliveryService.findByOrderId(orderId);
        return Result.success(delivery);
    }

    @Operation(summary = "获取配送员任务")
    @GetMapping("/deliveryman/{deliverymanId}")
    public Result<?> getByDeliveryman(@PathVariable Long deliverymanId) {
        List<Delivery> deliveries = deliveryService.findByDeliverymanId(deliverymanId);
        return Result.success(deliveries);
    }

    @Operation(summary = "更新配送状态")
    @PutMapping("/status/{id}")
    public Result<?> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> params) {
        String status = params.get("status");
        Delivery updated = deliveryService.updateStatus(id, status);
        return Result.success(updated);
    }

    @Operation(summary = "分配配送员")
    @PostMapping("/assign")
    public Result<?> assignDeliveryman(@RequestBody Map<String, Object> params) {
        Long orderId = ((Number) params.get("orderId")).longValue();
        Long deliverymanId = ((Number) params.get("deliverymanId")).longValue();
        Delivery delivery = deliveryService.assignDeliveryman(orderId, deliverymanId);
        return Result.success(delivery);
    }
}