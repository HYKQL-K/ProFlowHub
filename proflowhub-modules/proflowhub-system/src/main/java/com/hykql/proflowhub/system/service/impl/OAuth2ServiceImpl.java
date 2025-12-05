package com.hykql.proflowhub.system.service.impl;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.hykql.proflowhub.base.core.config.redis.RedisService;
import com.hykql.proflowhub.base.core.core.domain.entity.SysUser;
import com.hykql.proflowhub.system.domain.ProFlowHubOAuth2Agree;
import com.hykql.proflowhub.system.domain.ProFlowHubOAuth2Client;
import com.hykql.proflowhub.system.domain.ProFlowHubOAuth2User;
import com.hykql.proflowhub.system.mapper.ProFlowHubOAuth2AgreeMapper;
import com.hykql.proflowhub.system.mapper.ProFlowHubOAuth2ClientMapper;
import com.hykql.proflowhub.system.service.IOAuth2Service;
import com.hykql.proflowhub.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class OAuth2ServiceImpl implements IOAuth2Service {

    @Autowired
    private ProFlowHubOAuth2AgreeMapper proflowhubOAuth2AgreeMapper;

    @Autowired
    private ProFlowHubOAuth2ClientMapper proflowhubOAuth2ClientMapper;

    @Autowired
    private RedisService redisService;

    @Autowired
    private ISysUserService iSysUserService;

    /**
     * redis中code作为key的前缀
     */
    private static final String CODE_TITLE = "auth2_code:";

    /**
     * redis中token作为key的前缀
     */
    private static final String TOKEN_TITLE = "auth2_token:";


    /**
     * 是否已被用户授权登录
     *
     * @param userId   用户id
     * @param clientId 客户端id
     * @return {@link Boolean}
     */
    @Override
    public Boolean isAgree(Long userId, String clientId) {

        QueryWrapper<ProFlowHubOAuth2Agree> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        queryWrapper.eq("client_id", clientId);

        // 数据库中如果有这个授权就返回true
        long count = proflowhubOAuth2AgreeMapper.selectCount(queryWrapper);
        return count > 0;
    }

    /**
     * 允许授权登录
     *
     * @param userId   用户id
     * @param clientId 客户端id
     */
    @Override
    public void agree(Long userId, String clientId) {
        if (ObjectUtil.isNotEmpty(clientId)){
            ProFlowHubOAuth2Agree proflowhubOAuth2Agree = new ProFlowHubOAuth2Agree();
            proflowhubOAuth2Agree.setId(IdUtil.fastUUID());

            proflowhubOAuth2Agree.setClientId(clientId);
            proflowhubOAuth2Agree.setUserId(userId);

            proflowhubOAuth2AgreeMapper.insert(proflowhubOAuth2Agree);
        }else {
            throw new RuntimeException("ClientID can not null!");
        }
    }

    /**
     * 创建用于授权的用户code
     *
     * @param userId 用户id
     * @return {@link String}
     */
    @Override
    public String createCode(Long userId) {
        String code = IdUtil.simpleUUID();
        // 授权码1分钟过期
        redisService.setCacheObject(CODE_TITLE+code,userId,1, TimeUnit.MINUTES);
        return code;
    }

    /**
     * 创建用于授权的用户token
     *
     * @param code 用户code
     * @return {@link String}
     */
    @Override
    public String createToken(String code) {
        Long userId = redisService.getCacheObject(CODE_TITLE+code);
        // 清除code
        redisService.deleteObject(CODE_TITLE+code);
        if (ObjectUtil.isNotEmpty(userId)){
            String token = IdUtil.randomUUID();
            // token 15分钟过期
            redisService.setCacheObject(TOKEN_TITLE+token,userId,15, TimeUnit.MINUTES);
            return token;
        }else {
            return null;
        }
    }

    /**
     * 更加token获取用户信息
     * @param token token
     * @return {@link ProFlowHubOAuth2User}
     */
    @Override
    public ProFlowHubOAuth2User getUser(String token){
        Long userId = redisService.getCacheObject(TOKEN_TITLE+token);
        if (ObjectUtil.isNotEmpty(userId)){
            SysUser sysUser = iSysUserService.selectUserById(userId);
            ProFlowHubOAuth2User proflowhubOAuth2User = new ProFlowHubOAuth2User();
            proflowhubOAuth2User.setSub(sysUser.getUserName());
            proflowhubOAuth2User.setName(sysUser.getNickName());
            proflowhubOAuth2User.setPreferred_username(sysUser.getUserName());
            proflowhubOAuth2User.setEmail(sysUser.getEmail());
            proflowhubOAuth2User.setUpdated_at(sysUser.getCreateTime().toString());
            return proflowhubOAuth2User;
        }else {
            return null;
        }
    }

    /**
     * 获取客户端logo
     *
     * @param clientId clientId
     * @return {@link ProFlowHubOAuth2User}
     */
    @Override
    public ProFlowHubOAuth2Client getClientInfo(String clientId) {

        QueryWrapper<ProFlowHubOAuth2Client> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("client_id", clientId);
        ProFlowHubOAuth2Client proflowhubOAuth2Client =  proflowhubOAuth2ClientMapper.selectOne(queryWrapper);
        if (ObjectUtil.isNotEmpty(proflowhubOAuth2Client)){
            proflowhubOAuth2Client.setClientSecret(null);
        }
        return proflowhubOAuth2Client;
    }

    /**
     * 验证客户端的Secret
     *
     * @param clientId
     * @param clientSecret
     * @return {@link Boolean}
     */
    @Override
    public Boolean checkClientSecret(String clientId, String clientSecret) {

        QueryWrapper<ProFlowHubOAuth2Client> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("client_id", clientId);
        return proflowhubOAuth2ClientMapper.selectOne(queryWrapper).getClientSecret().equals(clientSecret);

    }
}
