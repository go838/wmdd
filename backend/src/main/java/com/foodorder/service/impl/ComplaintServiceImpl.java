package com.foodorder.service.impl;

import com.foodorder.entity.Complaint;
import com.foodorder.mapper.impl.ComplaintMemoryMapper;
import com.foodorder.service.ComplaintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ComplaintServiceImpl implements ComplaintService {

    @Autowired
    private ComplaintMemoryMapper complaintMapper;

    @Override
    public Complaint create(Complaint complaint) {
        complaint.setStatus("PENDING");
        complaint.setCreatedAt(LocalDateTime.now());
        complaint.setUpdatedAt(LocalDateTime.now());
        complaintMapper.insert(complaint);
        return complaint;
    }

    @Override
    public List<Complaint> findAll() {
        return complaintMapper.selectList();
    }

    @Override
    public List<Complaint> findByUserId(Long userId) {
        return complaintMapper.selectByUserId(userId);
    }

    @Override
    public Complaint findById(Long id) {
        return complaintMapper.selectById(id);
    }

    @Override
    public Complaint reply(Long id, String reply) {
        Complaint complaint = complaintMapper.selectById(id);
        if (complaint == null) {
            throw new RuntimeException("投诉不存在");
        }
        complaint.setReply(reply);
        complaint.setStatus("RESOLVED");
        complaint.setUpdatedAt(LocalDateTime.now());
        complaintMapper.updateById(complaint);
        return complaint;
    }
}