package com.foodorder.entity;

import java.time.LocalDateTime;

public class Delivery {
    private Long id;
    private Long orderId;
    private Long deliverymanId;
    private String status;
    private LocalDateTime pickUpTime;
    private LocalDateTime deliverTime;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    public Long getDeliverymanId() { return deliverymanId; }
    public void setDeliverymanId(Long deliverymanId) { this.deliverymanId = deliverymanId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getPickUpTime() { return pickUpTime; }
    public void setPickUpTime(LocalDateTime pickUpTime) { this.pickUpTime = pickUpTime; }
    public LocalDateTime getDeliverTime() { return deliverTime; }
    public void setDeliverTime(LocalDateTime deliverTime) { this.deliverTime = deliverTime; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}