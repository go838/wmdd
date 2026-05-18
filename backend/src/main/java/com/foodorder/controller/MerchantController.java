package com.foodorder.controller;

import com.foodorder.common.Result;
import com.foodorder.entity.Merchant;
import com.foodorder.service.MerchantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Tag(name = "商户模块")
@RestController
@RequestMapping("/api/merchant")
public class MerchantController {

    @Autowired
    private MerchantService merchantService;

    @Operation(summary = "商户入驻申请")
    @PostMapping("/apply")
    public Result<?> apply(@RequestBody Merchant merchant) {
        Merchant created = merchantService.create(merchant);
        return Result.success(created);
    }

    @Operation(summary = "获取所有商户")
    @GetMapping("/list")
    public Result<?> list() {
        List<Merchant> merchants = merchantService.findAll();
        return Result.success(merchants);
    }

    @Operation(summary = "获取待审核商户")
    @GetMapping("/pending")
    public Result<?> pending() {
        List<Merchant> merchants = merchantService.findPending();
        return Result.success(merchants);
    }

    @Operation(summary = "获取商户详情")
    @GetMapping("/{id}")
    public Result<?> getById(@PathVariable Long id) {
        Merchant merchant = merchantService.findById(id);
        return Result.success(merchant);
    }

    @Operation(summary = "审核商户")
    @PostMapping("/audit/{id}")
    public Result<?> audit(@PathVariable Long id, @RequestBody Map<String, Object> params) {
        Integer status = (Integer) params.get("status");
        String rejectReason = (String) params.get("rejectReason");
        Merchant updated = merchantService.audit(id, status, rejectReason);
        return Result.success(updated);
    }

    @Operation(summary = "更新商户信息")
    @PutMapping("/{id}")
    public Result<?> update(@PathVariable Long id, @RequestBody Merchant merchant) {
        merchant.setId(id);
        Merchant updated = merchantService.update(merchant);
        return Result.success(updated);
    }

    @Operation(summary = "删除商户")
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        merchantService.delete(id);
        return Result.success();
    }

    @Operation(summary = "获取营业中商户")
    @GetMapping("/active")
    public Result<?> active() {
        List<Merchant> merchants = merchantService.findByStatus(1);
        return Result.success(merchants);
    }
}