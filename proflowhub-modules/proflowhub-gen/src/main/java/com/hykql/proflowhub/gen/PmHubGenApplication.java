package com.hykql.proflowhub.gen;

import com.hykql.proflowhub.base.security.annotation.EnableCustomConfig;
import com.hykql.proflowhub.base.security.annotation.EnablePmFeignClients;
import com.hykql.proflowhub.base.swagger.annotation.EnableCustomSwagger2;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author canghe
 * @description 代码生成
 * @create 2024-04-25-14:18
 */
@EnableCustomConfig
@EnablePmFeignClients
@EnableCustomSwagger2
@SpringBootApplication
public class ProFlowHubGenApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProFlowHubGenApplication.class, args);
    }
}