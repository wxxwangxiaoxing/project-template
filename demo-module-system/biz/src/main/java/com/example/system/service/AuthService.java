package com.example.system.service;

import com.example.system.dto.LoginRequest;

public interface AuthService {
    String login(LoginRequest loginRequest);
}
