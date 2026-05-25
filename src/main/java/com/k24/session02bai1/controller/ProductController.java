package com.k24.session02bai1.controller;

import com.k24.session02bai1.entity.Product;
import com.k24.session02bai1.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/hot")
    public List<Product> getHotProducts() {
        return productService.getHotProducts();
    }
}
