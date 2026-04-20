package com.example.system.controller;

import com.example.common.PageResult;
import com.example.common.Result;
import com.example.security.annotation.RequireLogin;
import com.example.system.entity.User;
import com.example.system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequireLogin
public class UserController {

    @Autowired
    private UserService userService;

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

    @GetMapping("/page")
    public Result<PageResult<User>> page(@RequestParam(defaultValue = "1") int page,
                                         @RequestParam(defaultValue = "10") int size) {
        PageResult<User> result = userService.page(page, size);
        return Result.success(result);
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
