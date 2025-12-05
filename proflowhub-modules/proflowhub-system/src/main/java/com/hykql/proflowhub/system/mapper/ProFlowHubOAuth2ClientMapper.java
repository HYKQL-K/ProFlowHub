package com.hykql.proflowhub.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hykql.proflowhub.system.domain.ProFlowHubOAuth2Client;
import org.apache.ibatis.annotations.Mapper;

/**
 * OAuth2客户端 数据层
 *
 * @author canghe
 */
@Mapper
public interface ProFlowHubOAuth2ClientMapper extends BaseMapper<ProFlowHubOAuth2Client> {

}
