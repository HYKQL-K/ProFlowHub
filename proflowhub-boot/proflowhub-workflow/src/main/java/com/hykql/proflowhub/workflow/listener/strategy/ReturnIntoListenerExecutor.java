package com.hykql.proflowhub.workflow.listener.strategy;

import com.alibaba.fastjson2.JSON;
import com.hykql.proflowhub.oa.domain.workWx.dto.body.action.ReturnIntoRemindDTO;
import com.hykql.proflowhub.oa.utils.RocketMqUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

/**
 * 归还入库监听
 * @author canghe
 * @date 2023-07-11 09:37
 */
@Slf4j
@Service("returnIntoListenerExecutor")
public class ReturnIntoListenerExecutor extends ListenerAbstractExecutor {
    @Override
    public void push2Wx(ListenerDTO listenerDTO) {
        log.info("归还入库审批发送消息:{}", JSON.toJSONString(listenerDTO));
        ReturnIntoRemindDTO returnIntoRemindDTO = new ReturnIntoRemindDTO();
        BeanUtils.copyProperties(listenerDTO, returnIntoRemindDTO);
        RocketMqUtils.push2Wx(returnIntoRemindDTO);
    }
}
