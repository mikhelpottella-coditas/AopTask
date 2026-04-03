package com.task.aoptask.service;

import com.task.aoptask.dao.ProductRepo;
import com.task.aoptask.entity.Products;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepo productRepo;

    public Products addProducts(Products products) {
        return productRepo.save(products);
    }
}
