package com.foodorder.mapper.impl;

import com.foodorder.entity.User;
import com.foodorder.utils.MemoryStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserMemoryMapper {

    @Autowired
    private MemoryStorage storage;

    public User findByPhone(String phone) {
        return storage.getUserMap().values().stream()
                .filter(u -> phone.equals(u.getPhone()))
                .findFirst()
                .orElse(null);
    }

    public User selectById(Long id) {
        return storage.getUserMap().get(id);
    }

    public void insert(User user) {
        if (user == null) {
            return;
        }
        if (user.getId() == null) {
            user.setId(storage.generateUserId());
        }
        storage.getUserMap().put(user.getId(), user);
    }

    public void updateById(User user) {
        if (user == null || user.getId() == null) {
            return;
        }
        storage.getUserMap().put(user.getId(), user);
    }

    public void deleteById(Long id) {
        storage.getUserMap().remove(id);
    }

    public List<User> selectList() {
        return new ArrayList<>(storage.getUserMap().values());
    }

    public List<User> selectByRole(String role) {
        return storage.getUserMap().values().stream()
                .filter(u -> role.equals(u.getRole()))
                .toList();
    }
}