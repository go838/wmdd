package com.foodorder.controller;

import com.foodorder.common.Result;
import com.foodorder.entity.Deliveryman;
import com.foodorder.service.DeliverymanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Tag(name = "配送员模块")
@RestController
@RequestMapping("/api/deliveryman")
public class DeliverymanController {

    @Autowired
    private DeliverymanService deliverymanService;

    @Operation(summary = "创建配送员")
    @PostMapping
    public Result<?> create(@RequestBody Deliveryman deliveryman) {
        Deliveryman created = deliverymanService.create(deliveryman);
        return Result.success(created);
    }

    @Operation(summary = "获取所有配送员")
    @GetMapping
    public Result<?> list() {
        List<Deliveryman> deliverymen = deliverymanService.findAll();
        return Result.success(deliverymen);
    }

    @Operation(summary = "获取配送员详情")
    @GetMapping("/{id}")
    public Result<?> getById(@PathVariable Long id) {
        Deliveryman deliveryman = deliverymanService.findById(id);
        return Result.success(deliveryman);
    }

    @Operation(summary = "更新配送员信息")
    @PutMapping("/{id}")
    public Result<?> update(@PathVariable Long id, @RequestBody Deliveryman deliveryman) {
        deliveryman.setId(id);
        Deliveryman updated = deliverymanService.update(deliveryman);
        return Result.success(updated);
    }

    @Operation(summary = "删除配送员")
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        deliverymanService.delete(id);
        return Result.success();
    }

    @Operation(summary = "更新配送员状态")
    @PutMapping("/status/{id}")
    public Result<?> updateStatus(@PathVariable Long id, @RequestBody Map<String, Integer> params) {
        Integer status = params.get("status");
        Deliveryman updated = deliverymanService.updateStatus(id, status);
        return Result.success(updated);
    }
}