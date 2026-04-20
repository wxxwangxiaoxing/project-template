package com.example.system.service.impl;

import com.example.common.DateUtils;
import com.example.common.PageResult;
import com.example.common.exception.BusinessException;
import com.example.redis.util.RedisUtil;
import com.example.system.entity.User;
import com.example.system.mapper.UserMapper;
import com.example.system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private static final String REDIS_KEY_PREFIX = "user:";

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private RedisUtil redisUtil;

    @Override
    public User getById(Long id) {
        if (id == null) {
            return null;
        }
        String key = REDIS_KEY_PREFIX + id;
        User user = (User) redisUtil.get(key);
        if (user != null) {
            return user;
        }
        user = userMapper.selectById(id);
        if (user != null) {
            redisUtil.set(key, user, 3600);
        }
        return user;
    }

    @Override
    public User getByUsername(String username) {
        if (username == null || username.isEmpty()) {
            return null;
        }
        return userMapper.selectByUsername(username);
    }

    @Override
    public List<User> list() {
        List<User> users = userMapper.selectList();
        return users != null ? users : Collections.emptyList();
    }

    @Override
    public PageResult<User> page(int page, int size) {
        if (page < 1) {
            page = 1;
        }
        if (size < 1) {
            size = 10;
        }
        int offset = (page - 1) * size;
        List<User> list = userMapper.selectPage(offset, size);
        long total = userMapper.selectCount();
        return PageResult.of(list, total, page, size);
    }

    @Override
    public boolean save(User user) {
        if (user == null) {
            throw new BusinessException("用户信息不能为空");
        }
        if (user.getUsername() == null || user.getUsername().isEmpty()) {
            throw new BusinessException("用户名不能为空");
        }
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            throw new BusinessException("密码不能为空");
        }
        if (getByUsername(user.getUsername()) != null) {
            throw new BusinessException("用户名已存在");
        }
        user.setCreateTime(DateUtils.now());
        user.setUpdateTime(DateUtils.now());
        user.setStatus(1);
        int result = userMapper.insert(user);
        return result > 0;
    }

    @Override
    public boolean update(User user) {
        if (user == null || user.getId() == null) {
            throw new BusinessException("用户ID不能为空");
        }
        User existingUser = getById(user.getId());
        if (existingUser == null) {
            throw new BusinessException("用户不存在");
        }
        user.setUpdateTime(DateUtils.now());
        int result = userMapper.updateById(user);
        if (result > 0) {
            redisUtil.del(REDIS_KEY_PREFIX + user.getId());
        }
        return result > 0;
    }

    @Override
    public boolean delete(Long id) {
        if (id == null) {
            throw new BusinessException("用户ID不能为空");
        }
        User user = getById(id);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        int result = userMapper.deleteById(id);
        if (result > 0) {
            redisUtil.del(REDIS_KEY_PREFIX + id);
        }
        return result > 0;
    }
}
