package xyz.dzkjxh.controller;

import org.springframework.web.bind.annotation.*;
import xyz.dzkjxh.dto.LoginRequest;
import xyz.dzkjxh.dto.RegisterRequest;
import xyz.dzkjxh.dto.Result;
import xyz.dzkjxh.service.AuthService;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public Result register(@RequestBody RegisterRequest request) {
        return Result.success(authService.register(request));
    }

    @PostMapping("/login")
    public Result login(@RequestBody LoginRequest request) {
        return Result.success(authService.login(request));
    }

    @GetMapping("/me")
    public Result me(@RequestAttribute Long userId) {
        return Result.success(authService.getUser(userId));
    }

    @PutMapping("/nickname")
    public Result updateNickname(
            @RequestBody Map<String, String> body,
            @RequestAttribute Long userId) {
        String nickname = body.get("nickname");
        if (nickname == null || nickname.isBlank())
            return Result.error("昵称不能为空");
        authService.updateNickname(userId, nickname);
        return Result.success(null);
    }
}
