package com.unitech.dao;

import com.unitech.model.Product;

import java.util.List;

public interface ProductDAO {
    List<Product> getAllProducts();
    void addProduct(Product product);

}
