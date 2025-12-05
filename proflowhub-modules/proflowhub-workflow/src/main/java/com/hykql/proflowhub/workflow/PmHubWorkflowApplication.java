package com.hykql.proflowhub.workflow;

import com.hykql.proflowhub.base.security.annotation.EnableCustomConfig;
import com.hykql.proflowhub.base.security.annotation.EnableDistributedLock;
import com.hykql.proflowhub.base.security.annotation.EnablePmFeignClients;
import com.hykql.proflowhub.base.swagger.annotation.EnableCustomSwagger2;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author canghe
 * @description 工作流服务
 * @create 2024-04-25-17:45
 */
@EnableCustomConfig
@EnablePmFeignClients
@EnableCustomSwagger2
@EnableDistributedLock // 启用Redisson分布式锁
@SpringBootApplication
public class ProFlowHubWorkflowApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProFlowHubWorkflowApplication.class, args);
    }
}