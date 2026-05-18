package com.foodorder.service.impl;

import com.foodorder.entity.Dish;
import com.foodorder.mapper.impl.DishMemoryMapper;
import com.foodorder.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DishServiceImpl implements DishService {

    @Autowired
    private DishMemoryMapper dishMapper;

    @Override
    public Dish create(Dish dish) {
        dish.setStatus(1);
        dish.setMonthlySales(0);
        dish.setCreatedAt(LocalDateTime.now());
        dish.setUpdatedAt(LocalDateTime.now());
        dishMapper.insert(dish);
        return dish;
    }

    @Override
    public List<Dish> findByMerchantId(Long merchantId) {
        return dishMapper.selectByMerchantId(merchantId);
    }

    @Override
    public List<Dish> findByCategory(Long merchantId, String category) {
        return dishMapper.search(merchantId, category, null);
    }

    @Override
    public List<Dish> search(Long merchantId, String keyword) {
        return dishMapper.search(merchantId, null, keyword);
    }

    @Override
    public Dish findById(Long id) {
        return dishMapper.selectById(id);
    }

    @Override
    public Dish update(Dish dish) {
        dish.setUpdatedAt(LocalDateTime.now());
        dishMapper.updateById(dish);
        return dish;
    }

    @Override
    public void delete(Long id) {
        dishMapper.deleteById(id);
    }

    @Override
    public Dish updateStatus(Long id, Integer status) {
        Dish dish = dishMapper.selectById(id);
        if (dish == null) {
            throw new RuntimeException("菜品不存在");
        }
        dish.setStatus(status);
        dish.setUpdatedAt(LocalDateTime.now());
        dishMapper.updateById(dish);
        return dish;
    }

    @Override
    public List<String> getCategories(Long merchantId) {
        return dishMapper.selectByMerchantId(merchantId).stream()
                .map(Dish::getCategory)
                .distinct()
                .collect(Collectors.toList());
    }

    @Override
    public List<Dish> findAll() {
        return dishMapper.selectAll();
    }
}