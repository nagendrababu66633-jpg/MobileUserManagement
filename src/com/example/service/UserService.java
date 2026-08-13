package com.example.service;

import com.example.model.User;
import com.example.repository.UserRepository;
import com.example.util.PaginationUtility;
import com.example.util.SearchUtility;
import com.example.util.SortUtility;

import java.util.Comparator;
import java.util.List;

public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    // CREATE
    public void createUser(User user) {
        validateUser(user);
        repository.save(user);
    }

    // FIND
    public User findUser(int id) {
        return repository.findById(id);
    }

    // UPDATE
    public void updateUser(User user) {
        validateUser(user);
        repository.update(user.getId(), user);
    }

    // DELETE
    public void deleteUser(int id) {
        repository.delete(id);
    }

    // GET ALL
    public List<User> getAllUsers() {
        return repository.findAll();
    }

    // SEARCH
    public List<User> searchUsers(String keyword) {

        return SearchUtility.search(
                repository.findAll(),
                user ->
                        user.getName()
                                .toLowerCase()
                                .contains(keyword.toLowerCase())
                                ||
                                user.getEmail()
                                        .toLowerCase()
                                        .contains(keyword.toLowerCase())
        );
    }

    // FILTER
    public List<User> filterUsersByStatus(String status) {

        return SearchUtility.search(
                repository.findAll(),
                user ->
                        user.getStatus()
                                .equalsIgnoreCase(status)
        );
    }

    // SORT BY NAME
    public List<User> sortByName() {

        return SortUtility.sort(
                repository.findAll(),
                Comparator.comparing(User::getName)
        );
    }

    // SORT BY AGE
    public List<User> sortByAge() {

        return SortUtility.sort(
                repository.findAll(),
                Comparator.comparingInt(User::getAge)
        );
    }

    // PAGINATION
    public List<User> getUsersByPage(
            int pageNumber,
            int pageSize) {

        return PaginationUtility.paginate(
                repository.findAll(),
                pageNumber,
                pageSize
        );
    }

    private void validateUser(User user) {

        if (user == null) {
            throw new IllegalArgumentException(
                    "User cannot be null."
            );
        }

        if (user.getName() == null ||
                user.getName().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Name cannot be empty."
            );
        }

        if (user.getEmail() == null ||
                user.getEmail().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Email cannot be empty."
            );
        }

        if (user.getAge() <= 0) {
            throw new IllegalArgumentException(
                    "Age must be greater than 0."
            );
        }
    }
}