package com.foodorder.mapper.impl;

import com.foodorder.entity.Complaint;
import com.foodorder.utils.MemoryStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ComplaintMemoryMapper {

    @Autowired
    private MemoryStorage storage;

    public Complaint selectById(Long id) {
        return storage.getComplaintMap().get(id);
    }

    public void insert(Complaint complaint) {
        if (complaint == null) {
            return;
        }
        if (complaint.getId() == null) {
            complaint.setId(storage.generateComplaintId());
        }
        storage.getComplaintMap().put(complaint.getId(), complaint);
    }

    public void updateById(Complaint complaint) {
        if (complaint == null || complaint.getId() == null) {
            return;
        }
        storage.getComplaintMap().put(complaint.getId(), complaint);
    }

    public void deleteById(Long id) {
        storage.getComplaintMap().remove(id);
    }

    public List<Complaint> selectList() {
        return new ArrayList<>(storage.getComplaintMap().values());
    }

    public List<Complaint> selectByUserId(Long userId) {
        return storage.getComplaintMap().values().stream()
                .filter(c -> userId.equals(c.getUserId()))
                .toList();
    }

    public List<Complaint> selectByStatus(String status) {
        return storage.getComplaintMap().values().stream()
                .filter(c -> status.equals(c.getStatus()))
                .toList();
    }
}