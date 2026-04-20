package com.example.system.service;

import com.example.common.PageResult;
import com.example.system.entity.User;

import java.util.List;

public interface UserService {

    User getById(Long id);

    User getByUsername(String username);

    List<User> list();

    PageResult<User> page(int page, int size);

    boolean save(User user);

    boolean update(User user);

    boolean delete(Long id);
}
