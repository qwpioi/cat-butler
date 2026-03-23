package com.catbutler.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Spring Security 配置
 *
 * @author cat-butler
 * @since 2026-03-23
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * 密码编码器
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * 安全过滤链配置
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 禁用 CSRF（API 项目用 JWT，不需要 CSRF）
                .csrf(csrf -> csrf.disable())

                // 配置请求授权
                .authorizeHttpRequests(auth -> auth
                        // 放开测试接口
                        .requestMatchers("/api/test/**").permitAll()
                        // 放开登录接口（后面会实现）
                        .requestMatchers("/api/user/**").permitAll()
                        // 其他接口需要认证
                        .anyRequest().authenticated()
                )

                // 禁用 Session（我们用 JWT，无状态）
                .sessionManagement(session -> session.disable())

                // 禁用 HTTP Basic（我们用自定义登录）
                .httpBasic(basic -> basic.disable())

                // 禁用登录表单（我们用自定义登录页面）
                .formLogin(form -> form.disable());

        return http.build();
    }
}