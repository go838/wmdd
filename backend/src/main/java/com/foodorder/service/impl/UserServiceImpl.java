package com.foodorder.service.impl;

import com.foodorder.entity.User;
import com.foodorder.mapper.impl.UserMemoryMapper;
import com.foodorder.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMemoryMapper userMapper;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public User register(String phone, String password) {
        if (userMapper.findByPhone(phone) != null) {
            throw new RuntimeException("手机号已注册");
        }
        User user = new User();
        user.setPhone(phone);
        user.setPassword(encoder.encode(password));
        user.setNickname("用户" + phone.substring(7));
        user.setRole("USER");
        user.setStatus(1);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        userMapper.insert(user);
        return user;
    }

    @Override
    public User login(String phone, String password) {
        User user = userMapper.findByPhone(phone);
        if (user == null || !encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("手机号或密码错误");
        }
        if (user.getStatus() != 1) {
            throw new RuntimeException("账号已禁用");
        }
        return user;
    }

    @Override
    public User findById(Long id) {
        return userMapper.selectById(id);
    }

    @Override
    public User update(User user) {
        user.setUpdatedAt(LocalDateTime.now());
        userMapper.updateById(user);
        return user;
    }
}