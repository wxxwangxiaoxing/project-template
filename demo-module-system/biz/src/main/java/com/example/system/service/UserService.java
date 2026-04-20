package com.example.system.service;

import com.example.system.entity.User;

import java.util.List;

public interface UserService {
    User getById(Long id);
    List<User> list();
    boolean save(User user);
    boolean update(User user);
    boolean delete(Long id);
}
