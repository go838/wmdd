package com.foodorder.service.impl;

import com.foodorder.entity.Merchant;
import com.foodorder.mapper.impl.MerchantMemoryMapper;
import com.foodorder.service.MerchantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MerchantServiceImpl implements MerchantService {

    @Autowired
    private MerchantMemoryMapper merchantMapper;

    @Override
    public Merchant create(Merchant merchant) {
        merchant.setStatus(0);
        merchant.setCreatedAt(LocalDateTime.now());
        merchant.setUpdatedAt(LocalDateTime.now());
        merchantMapper.insert(merchant);
        return merchant;
    }

    @Override
    public List<Merchant> findAll() {
        return merchantMapper.selectList();
    }

    @Override
    public List<Merchant> findPending() {
        return merchantMapper.selectByStatus(0);
    }

    @Override
    public Merchant findById(Long id) {
        return merchantMapper.selectById(id);
    }

    @Override
    public Merchant update(Merchant merchant) {
        merchant.setUpdatedAt(LocalDateTime.now());
        merchantMapper.updateById(merchant);
        return merchant;
    }

    @Override
    public void delete(Long id) {
        merchantMapper.deleteById(id);
    }

    @Override
    public Merchant audit(Long id, Integer status, String rejectReason) {
        Merchant merchant = merchantMapper.selectById(id);
        if (merchant == null) {
            throw new RuntimeException("商户不存在");
        }
        merchant.setStatus(status);
        merchant.setRejectReason(rejectReason);
        merchant.setUpdatedAt(LocalDateTime.now());
        merchantMapper.updateById(merchant);
        return merchant;
    }

    @Override
    public List<Merchant> findByStatus(Integer status) {
        return merchantMapper.selectByStatus(status);
    }
}