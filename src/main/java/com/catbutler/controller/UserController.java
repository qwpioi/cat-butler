package com.catbutler.controller;

import com.catbutler.common.result.Result;
import com.catbutler.dto.request.LoginRequest;
import com.catbutler.dto.response.LoginResponse;
import com.catbutler.service.impl.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 用户控制器
 *
 * @author cat-butler
 * @since 2026-03-23
 */
@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * 用户登录
     */
    @PostMapping("/login")
    public Result<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = userService.login(request);
        return Result.success(response);
    }

    /**
     * 用户注册
     */
    @PostMapping("/register")
    public Result<LoginResponse> register(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = userService.register(request);
        return Result.success(response);
    }
}