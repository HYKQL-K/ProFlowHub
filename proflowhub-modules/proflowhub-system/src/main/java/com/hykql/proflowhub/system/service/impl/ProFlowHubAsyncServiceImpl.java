package com.hykql.proflowhub.system.service.impl;


import cn.hutool.core.util.ObjectUtil;
import cn.hutool.log.LogFactory;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.hykql.proflowhub.base.core.utils.file.FileUtils;
import com.hykql.proflowhub.system.domain.ProFlowHubAsync;
import com.hykql.proflowhub.system.mapper.ProFlowHubAsyncMapper;
import com.hykql.proflowhub.system.service.IProFlowHubAsyncService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import java.util.List;

@Service
public class ProFlowHubAsyncServiceImpl implements IProFlowHubAsyncService {

    @Autowired
    ProFlowHubAsyncMapper proflowhubAsyncMapper;

    /**
     * 创建异步任务记录
     *
     * @param asyncName 异步任务名
     * @param asyncType 异步任务类型
     * @param createBy  创建者
     */
    @Override
    public ProFlowHubAsync addAsyncJob(String asyncName, String asyncType, String createBy) {
        ProFlowHubAsync proflowhubAsync = new ProFlowHubAsync(asyncName,asyncType,createBy);
        proflowhubAsyncMapper.insert(proflowhubAsync);
        return proflowhubAsync;
    }

    /**
     * 更新任务状态
     *
     * @param proflowhubAsync 任务信息
     */
    @Override
    public void updateAsyncJob(ProFlowHubAsync proflowhubAsync) {
        proflowhubAsync.setUpdateTime(new Date());
        proflowhubAsyncMapper.updateById(proflowhubAsync);
    }

    /**
     * 查询异步任务信息
     *
     * @param proflowhubAsync
     * @return {@link List}<{@link ProFlowHubAsync}>
     */
    @Override
    public List<ProFlowHubAsync> list(ProFlowHubAsync proflowhubAsync) {
        proflowhubAsync.setAsyncLog(null);
        QueryWrapper<ProFlowHubAsync> queryWrapper = new QueryWrapper<>();
        // 如果 asyncName 字段不为空，则添加模糊查询条件
        if (proflowhubAsync.getAsyncName() != null && !proflowhubAsync.getAsyncName().isEmpty()) {
            // 添加模糊查询条件
            queryWrapper.like("async_name", "%"+ proflowhubAsync.getAsyncName()+"%");
        }
        if (proflowhubAsync.getAsyncType() != null && !proflowhubAsync.getAsyncType().isEmpty()) {
            // 添加精确查询条件
            queryWrapper.eq("async_type", proflowhubAsync.getAsyncType());
        }
        if (proflowhubAsync.getAsyncStatus() != null) {
            // 添加精确查询条件
            queryWrapper.eq("async_status", proflowhubAsync.getAsyncStatus());
        }
        if (proflowhubAsync.getCreateBy() != null && !proflowhubAsync.getCreateBy().isEmpty()) {
            // 添加精确查询条件
            queryWrapper.eq("create_by", proflowhubAsync.getCreateBy());
        }
        if (proflowhubAsync.getId() != null && !proflowhubAsync.getId().isEmpty()) {
            // 添加精确查询条件
            queryWrapper.eq("id", proflowhubAsync.getId());
        }
        queryWrapper.orderByDesc("update_time"); // 添加根据 updateTime 字段的倒序排序
        // 查询所有记录
        return proflowhubAsyncMapper.selectList(queryWrapper);
    }

    /**
     * 查询单条异步任务信息
     *
     * @param id id
     * @return {@link List}<{@link ProFlowHubAsync}>
     */
    @Override
    public ProFlowHubAsync load(String id) {
        ProFlowHubAsync proflowhubAsync = new ProFlowHubAsync();
        proflowhubAsync.setId(id);
        List<ProFlowHubAsync> proflowhubAsyncs = list(proflowhubAsync);
        if (!proflowhubAsyncs.isEmpty()){
            return proflowhubAsyncs.get(0);
        }else {
            return null;
        }
    }


    /**
     * 删除
     * @param ids ids
     */
    @Transactional
    @Override
    public void delete(String[] ids) {
        for (String id:ids){
            ProFlowHubAsync proflowhubAsync = new ProFlowHubAsync();
            proflowhubAsync.setId(id);
            delete(proflowhubAsync);
        }
    }

    /**
     * 下载附件
     *
     * @param id       任务id
     * @param response Http
     */
    @Override
    public void downloadFile(String id, String user, HttpServletResponse response) {
        ProFlowHubAsync proflowhubAsync = load(id);
        if (proflowhubAsync ==null){
            throw new RuntimeException("不存在的任务");
        }else if (proflowhubAsync.getFile()==null|| proflowhubAsync.getFile().isEmpty()){
            throw new RuntimeException("不存在的附件");
        }else if (!proflowhubAsync.getCreateBy().equals(user)){
            throw new RuntimeException("非法操作");
        }else {
            // 单文件下载
            try {
                FileUtils.setAttachmentResponseHeader(response, proflowhubAsync.getFile());
                FileUtils.writeBytes(proflowhubAsync.getFile(), response);
            } catch (UnsupportedEncodingException e) {
                LogFactory.get().error(e);
                throw new RuntimeException(e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private void delete(ProFlowHubAsync proflowhubAsync) {
        proflowhubAsync = proflowhubAsyncMapper.selectById(proflowhubAsync.getId());

        if (proflowhubAsync ==null){
            return;
        }

        if (proflowhubAsync.getAsyncStatus()==0){
            throw new RuntimeException("任务进行中禁止删除");
        }

        // 文件路径
        String filePath = proflowhubAsync.getFile();
        if (ObjectUtil.isNotEmpty(filePath)){
            // 删除文件
            boolean result = new File(filePath).delete();

            if (result) {
                LogFactory.get().info("任务["+ proflowhubAsync.getId()+"]文件已被成功删除");
            } else {
                LogFactory.get().warn("任务["+ proflowhubAsync.getId()+"]文件删除失败，可能文件不存在或无法删除");
            }
        }
        proflowhubAsyncMapper.deleteById(proflowhubAsync);
    }

}
