package com.catbutler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 猫咪管家后端服务启动类
 *
 * @author cat-butler
 * @since 2026-03-23
 */
@SpringBootApplication
public class CatButlerApplication {

    public static void main(String[] args) {
        SpringApplication.run(CatButlerApplication.class, args);
        System.out.println("========================================");
        System.out.println("   猫咪管家服务启动成功！");
        System.out.println("   访问地址：http://localhost:8066");
        System.out.println("========================================");
    }
}