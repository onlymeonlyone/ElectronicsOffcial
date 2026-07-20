package xyz.dzkjxh.service;

import xyz.dzkjxh.dto.LoginRequest;
import xyz.dzkjxh.dto.RegisterRequest;

public interface AuthService {

    // 注册
    public String register(RegisterRequest request);

    // 登录
    public String login(LoginRequest request);
}