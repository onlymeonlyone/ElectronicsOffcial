package xyz.dzkjxh.controller;

import org.springframework.web.bind.annotation.*;
import xyz.dzkjxh.dto.LoginRequest;
import xyz.dzkjxh.dto.RegisterRequest;
import xyz.dzkjxh.dto.Result;
import xyz.dzkjxh.service.AuthService;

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
}
