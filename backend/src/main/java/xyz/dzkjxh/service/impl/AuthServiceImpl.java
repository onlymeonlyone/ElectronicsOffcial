package xyz.dzkjxh.service.impl;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import xyz.dzkjxh.config.JwtUtil;
import xyz.dzkjxh.dto.LoginRequest;
import xyz.dzkjxh.dto.RegisterRequest;
import xyz.dzkjxh.entity.AllUser;
import xyz.dzkjxh.mapper.UserMapper;
import xyz.dzkjxh.service.AuthService;

import java.util.Optional;
import java.util.Map;
import java.util.HashMap;

@Service
public class AuthServiceImpl implements AuthService {
    private final UserMapper userMapper;
    private final BCryptPasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public AuthServiceImpl(UserMapper userMapper, BCryptPasswordEncoder encoder, JwtUtil jwtUtil) {
        this.userMapper = userMapper;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public String register(RegisterRequest request) {
        Optional<AllUser> existing = userMapper.findByUsername(request.getUsername());
        if (existing.isPresent())
            throw new RuntimeException("用户名已存在");

        AllUser user = new AllUser(
                request.getUsername(),
                encoder.encode(request.getPassword()),
                request.getNickname());
        userMapper.save(user);

        return "注册成功";
    }

    @Override
    public String login(LoginRequest request) {
        AllUser user = userMapper.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("用户不存在"));

        if (!encoder.matches(request.getPassword(), user.getPassword()))
            throw new RuntimeException("密码错误");

        return jwtUtil.generateToken(user.getId(), user.getRole() != null ? user.getRole() : "USER");
    }

    @Override
    public AllUser getUser(Long userId) {
        AllUser user = userMapper.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        user.setPassword(null);
        return user;
    }

    @Override
    public void updateNickname(Long userId, String nickname) {
        AllUser user = userMapper.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        user.setNickname(nickname);
        userMapper.save(user);
    }
}
