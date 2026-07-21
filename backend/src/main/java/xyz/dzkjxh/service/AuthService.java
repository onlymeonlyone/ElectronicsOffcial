package xyz.dzkjxh.service;

import xyz.dzkjxh.dto.LoginRequest;
import xyz.dzkjxh.dto.RegisterRequest;
import xyz.dzkjxh.entity.AllUser;

public interface AuthService {

    // 注册
    public String register(RegisterRequest request);

    // 登录
    public String login(LoginRequest request);

    // 获取用户信息
    public AllUser getUser(Long userId);

    // 修改昵称
    public void updateNickname(Long userId, String nickname);
}