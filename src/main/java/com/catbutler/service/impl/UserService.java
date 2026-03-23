package com.catbutler.service.impl;

import com.catbutler.common.exception.BusinessException;
import com.catbutler.dto.request.LoginRequest;
import com.catbutler.dto.response.LoginResponse;
import com.catbutler.entity.User;
import com.catbutler.mapper.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * 用户服务
 *
 * @author cat-butler
 * @since 2026-03-23
 */
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * 用户登录
     */
    public LoginResponse login(LoginRequest request) {
        // 1. 根据手机号查询用户
        User user = userRepository.findByPhone(request.getPhone())
                .orElseThrow(() -> new BusinessException("用户不存在"));

        // 2. 验证密码
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BusinessException("密码错误");
        }

        // 3. 生成 Token（暂时用简单实现，后面用 JWT）
        String token = "token_" + user.getId();

        // 4. 返回登录信息
        return LoginResponse.builder()
                .userId(user.getId())
                .phone(user.getPhone())
                .nickname(user.getNickname())
                .avatar(user.getAvatar())
                .token(token)
                .build();
    }

    /**
     * 用户注册
     */
    public LoginResponse register(LoginRequest request) {
        // 1. 检查手机号是否已存在
        if (userRepository.existsByPhone(request.getPhone())) {
            throw new BusinessException("手机号已注册");
        }

        // 2. 创建用户
        User user = new User();
        user.setPhone(request.getPhone());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setNickname("猫友_" + (System.currentTimeMillis() % 10000));

        // 3. 保存用户
        userRepository.save(user);

        // 4. 返回登录信息
        return LoginResponse.builder()
                .userId(user.getId())
                .phone(user.getPhone())
                .nickname(user.getNickname())
                .token("token_" + user.getId())
                .build();
    }
}