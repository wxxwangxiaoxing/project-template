package com.example.system.service.impl;

import com.example.common.exception.BusinessException;
import com.example.common.ResponseCode;
import com.example.security.util.JwtUtil;
import com.example.system.dto.LoginRequest;
import com.example.system.entity.User;
import com.example.system.service.AuthService;
import com.example.system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public String login(LoginRequest loginRequest) {
        if (loginRequest == null) {
            throw new BusinessException(ResponseCode.PARAM_ERROR);
        }
        if (loginRequest.getUsername() == null || loginRequest.getUsername().isEmpty()) {
            throw new BusinessException("用户名不能为空");
        }
        if (loginRequest.getPassword() == null || loginRequest.getPassword().isEmpty()) {
            throw new BusinessException("密码不能为空");
        }

        User user = userService.getByUsername(loginRequest.getUsername());
        if (user == null) {
            throw new BusinessException(ResponseCode.LOGIN_ERROR);
        }
        if (!loginRequest.getPassword().equals(user.getPassword())) {
            throw new BusinessException(ResponseCode.LOGIN_ERROR);
        }
        if (user.getStatus() != 1) {
            throw new BusinessException("用户已被禁用");
        }

        return jwtUtil.generateToken(user.getId(), user.getUsername());
    }
}
