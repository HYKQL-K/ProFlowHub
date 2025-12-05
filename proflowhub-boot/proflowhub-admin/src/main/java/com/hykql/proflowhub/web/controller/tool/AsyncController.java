package com.hykql.proflowhub.web.controller.tool;

import com.hykql.proflowhub.common.core.controller.BaseController;
import com.hykql.proflowhub.common.core.domain.AjaxResult;
import com.hykql.proflowhub.common.core.page.TableDataInfo;
import com.hykql.proflowhub.system.domain.ProFlowHubAsync;
import com.hykql.proflowhub.system.service.IProFlowHubAsyncService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;

/**
 * swagger 接口
 *
 * @author canghe
 */
@RestController
@RequestMapping("/tool/async")
public class AsyncController extends BaseController {

    @Autowired
    IProFlowHubAsyncService iProFlowHubAsyncService;


    /**
     * 查询异步任务
     * @param proflowhubAsync
     * @return {@link TableDataInfo}
     */
    @GetMapping("/list")
    public TableDataInfo list(ProFlowHubAsync proflowhubAsync) {
        startPage();
        proflowhubAsync.setCreateBy(getUsername());
        return getDataTable(iProFlowHubAsyncService.list(proflowhubAsync));
    }

    /**
     * 删除异步任务
     * @param asyncIds
     * @return {@link TableDataInfo}
     */
    @DeleteMapping("/delete/{asyncIds}")
    public AjaxResult delete(@PathVariable String[] asyncIds) {
        iProFlowHubAsyncService.delete(asyncIds);
        return AjaxResult.success("success");
    }

    /**
     * 下载附件
     *
     * @param id       包含任务id
     * @param response HttpServletResponse
     */
    @PostMapping("/download")
    public void downloadPost(String id, HttpServletResponse response) {
        iProFlowHubAsyncService.downloadFile(id,getUsername(),response);
    }

}
