package com.example.repository;
import com.example.model.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductRepository
        implements GenericRepository<Product, Integer> {

    private final Map<Integer, Product> products = new HashMap<>();

    @Override
    public void save(Product product) {

        if (products.containsKey(product.getId())) {
            throw new IllegalArgumentException(
                    "Product already exists."
            );
        }

        products.put(product.getId(), product);
    }

    @Override
    public Product findById(Integer id) {
        return products.get(id);
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    @Override
    public void update(Integer id, Product product) {

        if (!products.containsKey(id)) {
            throw new IllegalArgumentException(
                    "Product not found."
            );
        }

        products.put(id, product);
    }

    @Override
    public void delete(Integer id) {

        if (!products.containsKey(id)) {
            throw new IllegalArgumentException(
                    "Product not found."
            );
        }

        products.remove(id);
    }
}