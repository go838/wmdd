package com.foodorder.service;

import com.foodorder.entity.Merchant;

import java.util.List;

public interface MerchantService {
    Merchant create(Merchant merchant);
    List<Merchant> findAll();
    List<Merchant> findPending();
    Merchant findById(Long id);
    Merchant update(Merchant merchant);
    void delete(Long id);
    Merchant audit(Long id, Integer status, String rejectReason);
    List<Merchant> findByStatus(Integer status);
}