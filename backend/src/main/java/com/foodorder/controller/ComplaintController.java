package com.foodorder.controller;

import com.foodorder.common.Result;
import com.foodorder.entity.Complaint;
import com.foodorder.service.ComplaintService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

@Tag(name = "投诉模块")
@RestController
@RequestMapping("/api/complaint")
public class ComplaintController {

    @Autowired
    private ComplaintService complaintService;

    @Operation(summary = "提交投诉")
    @PostMapping
    public Result<?> create(@RequestBody Complaint complaint, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        complaint.setUserId(userId);
        Complaint created = complaintService.create(complaint);
        return Result.success(created);
    }

    @Operation(summary = "获取所有投诉")
    @GetMapping("/all")
    public Result<?> getAll() {
        List<Complaint> complaints = complaintService.findAll();
        return Result.success(complaints);
    }

    @Operation(summary = "获取用户投诉")
    @GetMapping
    public Result<?> getByUser(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        List<Complaint> complaints = complaintService.findByUserId(userId);
        return Result.success(complaints);
    }

    @Operation(summary = "获取投诉详情")
    @GetMapping("/{id}")
    public Result<?> getById(@PathVariable Long id) {
        Complaint complaint = complaintService.findById(id);
        return Result.success(complaint);
    }

    @Operation(summary = "回复投诉")
    @PostMapping("/reply/{id}")
    public Result<?> reply(@PathVariable Long id, @RequestBody Complaint complaint) {
        Complaint updated = complaintService.reply(id, complaint.getReply());
        return Result.success(updated);
    }
}