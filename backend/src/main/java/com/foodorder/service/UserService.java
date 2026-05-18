package com.foodorder.service;

import com.foodorder.entity.User;

public interface UserService {
    User register(String phone, String password);
    User login(String phone, String password);
    User findById(Long id);
    User update(User user);
}