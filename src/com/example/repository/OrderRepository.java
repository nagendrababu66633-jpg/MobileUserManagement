package com.example.repository;

import com.example.model.Order;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

    public class OrderRepository
            implements GenericRepository<Order, Integer> {

        private final Map<Integer, Order> orders = new HashMap<>();

        @Override
        public void save(Order order) {

            if (orders.containsKey(order.getId())) {
                throw new IllegalArgumentException(
                        "Order already exists."
                );
            }

            orders.put(order.getId(), order);
        }

        @Override
        public Order findById(Integer id) {
            return orders.get(id);
        }

        @Override
        public List<Order> findAll() {
            return new ArrayList<>(orders.values());
        }

        @Override
        public void update(Integer id, Order order) {

            if (!orders.containsKey(id)) {
                throw new IllegalArgumentException(
                        "Order not found."
                );
            }

            orders.put(id, order);
        }

        @Override
        public void delete(Integer id) {

            if (!orders.containsKey(id)) {
                throw new IllegalArgumentException(
                        "Order not found."
                );
            }

            orders.remove(id);
        }
    }