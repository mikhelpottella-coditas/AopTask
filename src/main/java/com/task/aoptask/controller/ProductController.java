package com.task.aoptask.controller;

import com.task.aoptask.entity.Products;
import com.task.aoptask.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;

    @PostMapping("addProduct")
    public Products addProduct(@RequestBody Products products){
        return productService.addProducts(products);
    }

}
