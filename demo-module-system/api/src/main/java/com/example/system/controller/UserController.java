package com.example.system.controller;

import com.example.common.Result;
import com.example.system.entity.User;
import com.example.system.service.UserService;
import com.example.system.service.impl.UserServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {
    private final UserService userService = new UserServiceImpl();

    @GetMapping("/{id}")
    public Result<User> getById(@PathVariable Long id) {
        User user = userService.getById(id);
        return Result.success(user);
    }

    @GetMapping("/list")
    public Result<List<User>> list() {
        List<User> list = userService.list();
        return Result.success(list);
    }

    @PostMapping
    public Result<Boolean> save(@RequestBody User user) {
        boolean success = userService.save(user);
        return Result.success(success);
    }

    @PutMapping
    public Result<Boolean> update(@RequestBody User user) {
        boolean success = userService.update(user);
        return Result.success(success);
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        boolean success = userService.delete(id);
        return Result.success(success);
    }
}
