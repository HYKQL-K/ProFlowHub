package com.hykql.proflowhub.web.controller.system;

import com.hykql.proflowhub.common.core.controller.BaseController;
import com.hykql.proflowhub.common.core.domain.AjaxResult;
import com.hykql.proflowhub.common.core.domain.model.RegisterBody;
import com.hykql.proflowhub.common.utils.StringUtils;
import com.hykql.proflowhub.framework.web.service.SysRegisterService;
import com.hykql.proflowhub.system.service.ISysConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * 注册验证
 *
 * @author canghe
 */
@RestController
public class SysRegisterController extends BaseController {
    @Autowired
    private SysRegisterService registerService;

    @Autowired
    private ISysConfigService configService;

    @PostMapping("/register")
    public AjaxResult register(@RequestBody RegisterBody user) {
        if (!("true".equals(configService.selectConfigByKey("sys.account.registerUser")))) {
            return error("当前系统没有开启注册功能！");
        }
        String msg = registerService.register(user);
        return StringUtils.isEmpty(msg) ? success() : error(msg);
    }
}
