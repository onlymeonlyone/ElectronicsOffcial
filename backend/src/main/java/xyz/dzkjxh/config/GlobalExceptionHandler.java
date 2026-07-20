package xyz.dzkjxh.config;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import xyz.dzkjxh.dto.Result;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public Result handle(RuntimeException e) {
        return Result.error(e.getMessage());
    }

    @ExceptionHandler(AuthenticationException.class)
    public Result handleAuth(AuthenticationException e) {
        return Result.error("未登录或token已过期");
    }

    @ExceptionHandler(AccessDeniedException.class)
    public Result handleAccess(AccessDeniedException e) {
        return Result.error("无权限访问");
    }
}
