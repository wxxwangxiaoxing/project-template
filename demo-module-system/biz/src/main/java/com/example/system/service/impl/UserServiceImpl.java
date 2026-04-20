package com.example.system.service.impl;

import com.example.common.DateUtils;
import com.example.common.exception.BusinessException;
import com.example.system.entity.User;
import com.example.system.service.UserService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class UserServiceImpl implements UserService {
    private static final Map<Long, User> USER_MAP = new ConcurrentHashMap<>();
    private static final AtomicLong ID_GENERATOR = new AtomicLong(1);

    static {
        User admin = new User();
        admin.setId(ID_GENERATOR.getAndIncrement());
        admin.setUsername("admin");
        admin.setPassword("admin123");
        admin.setNickname("管理员");
        admin.setEmail("admin@example.com");
        admin.setPhone("13800138000");
        admin.setStatus(1);
        admin.setCreateTime(DateUtils.now());
        admin.setUpdateTime(DateUtils.now());
        USER_MAP.put(admin.getId(), admin);
    }

    @Override
    public User getById(Long id) {
        if (id == null) {
            throw new BusinessException("用户ID不能为空");
        }
        return USER_MAP.get(id);
    }

    @Override
    public List<User> list() {
        return new ArrayList<>(USER_MAP.values());
    }

    @Override
    public boolean save(User user) {
        if (user == null) {
            throw new BusinessException("用户信息不能为空");
        }
        if (user.getUsername() == null || user.getUsername().isEmpty()) {
            throw new BusinessException("用户名不能为空");
        }
        user.setId(ID_GENERATOR.getAndIncrement());
        user.setCreateTime(DateUtils.now());
        user.setUpdateTime(DateUtils.now());
        user.setStatus(1);
        USER_MAP.put(user.getId(), user);
        return true;
    }

    @Override
    public boolean update(User user) {
        if (user == null || user.getId() == null) {
            throw new BusinessException("用户ID不能为空");
        }
        User existingUser = USER_MAP.get(user.getId());
        if (existingUser == null) {
            throw new BusinessException("用户不存在");
        }
        user.setUpdateTime(DateUtils.now());
        USER_MAP.put(user.getId(), user);
        return true;
    }

    @Override
    public boolean delete(Long id) {
        if (id == null) {
            throw new BusinessException("用户ID不能为空");
        }
        if (USER_MAP.get(id) == null) {
            throw new BusinessException("用户不存在");
        }
        USER_MAP.remove(id);
        return true;
    }
}
