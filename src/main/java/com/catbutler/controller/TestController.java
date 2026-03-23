package com.catbutler.controller;

import com.catbutler.common.result.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 测试控制器
 *
 * @author cat-butler
 * @since 2026-03-23
 */
@RestController
@RequestMapping("/api/test")
public class TestController {

    /**
     * 健康检查接口
     */
    @GetMapping("/health")
    public Result<String> health() {
        return Result.success("服务运行正常！");
    }

    /**
     * 欢迎接口
     */
    @GetMapping("/hello")
    public Result<String> hello() {
        return Result.success("欢迎来到猫咪管家！");
    }
}