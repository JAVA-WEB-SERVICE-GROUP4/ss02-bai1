package com.k24.session02bai1.service;

import com.k24.session02bai1.entity.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    public List<Product> getHotProducts() {
        List<Product> products = new ArrayList<>();
        products.add(new Product("HP001", "Áo thun 'Code is Life'", 199000));
        products.add(new Product("HP002", "Móc khóa 'Bug Free'", 99000));
        return products;
    }
}