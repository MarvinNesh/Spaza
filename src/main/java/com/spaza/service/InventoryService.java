package com.spaza.service;

import com.spaza.model.Product;

public class InventoryService {

    public void reduceStock(Product product, int quantity) {
        product.setStock(product.getStock() - quantity);
    }

    public boolean isLowStock(Product product) {
        return product.getStock() < 5;
    }
}