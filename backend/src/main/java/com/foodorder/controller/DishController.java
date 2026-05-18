package com.foodorder.controller;

import com.foodorder.common.Result;
import com.foodorder.entity.Dish;
import com.foodorder.service.DishService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Tag(name = "菜品模块")
@RestController
@RequestMapping("/api/dish")
public class DishController {

    @Autowired
    private DishService dishService;

    @Operation(summary = "创建菜品")
    @PostMapping
    public Result<?> create(@RequestBody Dish dish) {
        Dish created = dishService.create(dish);
        return Result.success(created);
    }

    @Operation(summary = "获取商户菜品")
    @GetMapping("/merchant/{merchantId}")
    public Result<?> getByMerchant(@PathVariable Long merchantId) {
        List<Dish> dishes = dishService.findByMerchantId(merchantId);
        return Result.success(dishes);
    }

    @Operation(summary = "按分类筛选")
    @GetMapping("/category")
    public Result<?> getByCategory(@RequestParam Long merchantId, @RequestParam String category) {
        List<Dish> dishes = dishService.findByCategory(merchantId, category);
        return Result.success(dishes);
    }

    @Operation(summary = "搜索菜品")
    @GetMapping("/search")
    public Result<?> search(@RequestParam Long merchantId, @RequestParam String keyword) {
        List<Dish> dishes = dishService.search(merchantId, keyword);
        return Result.success(dishes);
    }

    @Operation(summary = "获取菜品详情")
    @GetMapping("/{id}")
    public Result<?> getById(@PathVariable Long id) {
        Dish dish = dishService.findById(id);
        return Result.success(dish);
    }

    @Operation(summary = "更新菜品")
    @PutMapping("/{id}")
    public Result<?> update(@PathVariable Long id, @RequestBody Dish dish) {
        dish.setId(id);
        Dish updated = dishService.update(dish);
        return Result.success(updated);
    }

    @Operation(summary = "删除菜品")
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        dishService.delete(id);
        return Result.success();
    }

    @Operation(summary = "上下架菜品")
    @PutMapping("/status/{id}")
    public Result<?> updateStatus(@PathVariable Long id, @RequestBody Map<String, Integer> params) {
        Integer status = params.get("status");
        Dish updated = dishService.updateStatus(id, status);
        return Result.success(updated);
    }

    @Operation(summary = "获取菜品分类")
    @GetMapping("/categories/{merchantId}")
    public Result<?> getCategories(@PathVariable Long merchantId) {
        List<String> categories = dishService.getCategories(merchantId);
        return Result.success(categories);
    }

    @Operation(summary = "获取所有菜品列表")
    @GetMapping("/list")
    public Result<?> list() {
        List<Dish> dishes = dishService.findAll();
        return Result.success(dishes);
    }
}