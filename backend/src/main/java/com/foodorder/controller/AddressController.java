package com.foodorder.controller;

import com.foodorder.common.Result;
import com.foodorder.entity.Address;
import com.foodorder.service.AddressService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

@Tag(name = "地址模块")
@RestController
@RequestMapping("/api/address")
public class AddressController {

    @Autowired
    private AddressService addressService;

    @Operation(summary = "创建地址")
    @PostMapping
    public Result<?> create(@RequestBody Address address, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        address.setUserId(userId);
        Address created = addressService.create(address);
        return Result.success(created);
    }

    @Operation(summary = "获取用户地址")
    @GetMapping
    public Result<?> getByUser(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        List<Address> addresses = addressService.findByUserId(userId);
        return Result.success(addresses);
    }

    @Operation(summary = "获取地址详情")
    @GetMapping("/{id}")
    public Result<?> getById(@PathVariable Long id) {
        Address address = addressService.findById(id);
        return Result.success(address);
    }

    @Operation(summary = "更新地址")
    @PutMapping("/{id}")
    public Result<?> update(@PathVariable Long id, @RequestBody Address address, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        address.setId(id);
        address.setUserId(userId);
        Address updated = addressService.update(address);
        return Result.success(updated);
    }

    @Operation(summary = "删除地址")
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        addressService.delete(id);
        return Result.success();
    }

    @Operation(summary = "设置默认地址")
    @PostMapping("/default/{addressId}")
    public Result<?> setDefault(@PathVariable Long addressId, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        Address updated = addressService.setDefault(userId, addressId);
        return Result.success(updated);
    }
}