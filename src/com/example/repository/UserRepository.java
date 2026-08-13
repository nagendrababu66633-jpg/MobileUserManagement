package com.example.repository;

import com.example.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserRepository implements GenericRepository<User, Integer> {

    private final Map<Integer, User> users = new HashMap<>();

    @Override
    public void save(User user) {

        if (users.containsKey(user.getId())) {
            throw new IllegalArgumentException(
                    "User with ID " + user.getId() + " already exists."
            );
        }

        users.put(user.getId(), user);
    }

    @Override
    public User findById(Integer id) {
        return users.get(id);
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }

    @Override
    public void update(Integer id, User user) {

        if (!users.containsKey(id)) {
            throw new IllegalArgumentException(
                    "User with ID " + id + " not found."
            );
        }

        users.put(id, user);
    }

    @Override
    public void delete(Integer id) {

        if (!users.containsKey(id)) {
            throw new IllegalArgumentException(
                    "User with ID " + id + " not found."
            );
        }

        users.remove(id);
    }
}