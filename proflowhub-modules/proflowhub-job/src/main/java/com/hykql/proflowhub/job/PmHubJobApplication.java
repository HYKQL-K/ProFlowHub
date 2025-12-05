package com.hykql.proflowhub.job;

import com.hykql.proflowhub.base.security.annotation.EnableCustomConfig;
import com.hykql.proflowhub.base.security.annotation.EnablePmFeignClients;
import com.hykql.proflowhub.base.swagger.annotation.EnableCustomSwagger2;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author canghe
 * @description 定时任务
 * @create 2024-04-25-15:13
 */
@EnableCustomConfig
@EnablePmFeignClients
@EnableCustomSwagger2
@SpringBootApplication
public class ProFlowHubJobApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProFlowHubJobApplication.class, args);
    }
}