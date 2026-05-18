package com.foodorder.service;

import com.foodorder.entity.Complaint;

import java.util.List;

public interface ComplaintService {
    Complaint create(Complaint complaint);
    List<Complaint> findAll();
    List<Complaint> findByUserId(Long userId);
    Complaint findById(Long id);
    Complaint reply(Long id, String reply);
}