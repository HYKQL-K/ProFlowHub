package com.hykql.proflowhub.workflow.service;

import com.hykql.proflowhub.common.core.domain.PageQuery;
import com.hykql.proflowhub.common.core.page.Table2DataInfo;
import com.hykql.proflowhub.workflow.core.domain.ProcessQuery;
import com.hykql.proflowhub.workflow.domain.dto.ApprovalSetDTO;
import com.hykql.proflowhub.workflow.domain.dto.MaterialsApprovalSetDTO;
import com.hykql.proflowhub.workflow.domain.vo.MaterialsApprovalSetVO;
import com.hykql.proflowhub.workflow.domain.vo.WfDeployVo;
import com.hykql.proflowhub.workflow.domain.WfMaterialsScrappedProcess;
import com.hykql.proflowhub.workflow.domain.WfTaskProcess;

import java.util.List;

/**
 * @author canghe
 * @createTime 2022/6/30 9:03
 */
public interface IWfDeployService {

    Table2DataInfo<WfDeployVo> queryPageList(ProcessQuery processQuery, PageQuery pageQuery);

    Table2DataInfo<WfDeployVo> queryPublishList(String processKey, PageQuery pageQuery);

    void updateState(String definitionId, String stateCode);

    String queryBpmnXmlById(String definitionId);

    void deleteByIds(List<String> deployIds);

    void approvalSet(MaterialsApprovalSetDTO approvalSetDTO, String type);
    MaterialsApprovalSetVO queryApprovalSet(String type, String taskId);
    void updateApprovalSet(ApprovalSetDTO approvalSetDTO, String type);
    void updateApprovalSet2(ApprovalSetDTO approvalSetDTO, String type);
    void insertApprovalSet();
    WfTaskProcess insertWfTaskProcess(String extraId, String type, String approved, String definitionId, String deploymentId);
    void insertOrUpdateApprovalSet(String extraId, String type, String approved, String definitionId, String deploymentId);
    List<WfMaterialsScrappedProcess> insertScrappedProcess(List<String> ids, MaterialsApprovalSetVO materialsApprovalSetVO);
    List<WfTaskProcess> selectList(List<String> taskId);
    List<WfTaskProcess> selectWfTaskProcessList(List<String> extraId, String type);
    void updateProviderApproval(String providerId);
    List<WfMaterialsScrappedProcess> selectScrappedList(List<String> ids);
}
