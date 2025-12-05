package com.hykql.proflowhub.web.controller.system;

import com.hykql.proflowhub.common.config.ProFlowHubConfig;
import com.hykql.proflowhub.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 首页
 *
 * @author canghe
 */
@RestController
public class SysIndexController {
    /**
     * 系统基础配置
     */
    @Autowired
    private ProFlowHubConfig hykqlConfig;

    /**
     * 访问首页，提示语
     */
    @RequestMapping("/")
    public String index() {
        return StringUtils.format("欢迎使用 ProFlowHub，当前版本：v{}，请通过前端地址访问。", hykqlConfig.getName(), hykqlConfig.getVersion());
    }
}
