package com.hykql.proflowhub.system.service;

import com.hykql.proflowhub.system.domain.ProFlowHubAsync;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 异步任务管理 服务层
 *
 * @author canghe
 */
public interface IProFlowHubAsyncService {

    /**
     * 创建异步任务记录
     *
     * @param asyncName 异步任务名
     * @param asyncType 异步任务类型
     * @param createBy  创建者
     * @return id
     */
    ProFlowHubAsync addAsyncJob(String asyncName, String asyncType, String createBy);

    /**
     * 更新任务状态
     * @param proflowhubAsync 任务信息
     */
    void updateAsyncJob(ProFlowHubAsync proflowhubAsync);


    /**
     * 查询异步任务信息
     * @param proflowhubAsync
     * @return {@link List}<{@link ProFlowHubAsync}>
     */
    List<ProFlowHubAsync> list(ProFlowHubAsync proflowhubAsync);

    /**
     * 查询单条异步任务信息
     * @param id id
     * @return {@link List}<{@link ProFlowHubAsync}>
     */
    ProFlowHubAsync load(String id);

    /**
     * 删除
     * @param ids ids
     */
    void delete(String[] ids);



    void downloadFile(String id, String user, HttpServletResponse response);
}
