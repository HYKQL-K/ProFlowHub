package com.hykql.proflowhub.auth;

import com.hykql.proflowhub.base.security.annotation.EnablePmFeignClients;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

/**
 * @author canghe
 * @description 认证授权中心
 * @create 2024-04-23-15:00
 */
@EnablePmFeignClients
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class })
public class ProFlowHubAuthApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProFlowHubAuthApplication.class, args);
    }
}