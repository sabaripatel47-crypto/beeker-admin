package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoBulkStatusFlow;
import org.apache.ibatis.annotations.Param;

/**
 * 散货订单状态流转Mapper接口
 *
 * @author
 * @date 2025-11-11
 */
public interface CgoBulkStatusFlowMapper
{
    /**
     * 查询状态流转是否允许
     *
     * @param currentStatus 当前状态
     * @param nextStatus 下一个状态
     * @param allowRoleKey 允许的角色key
     * @return 状态流转记录
     */
    CgoBulkStatusFlow selectStatusFlow(@Param("currentStatus") String currentStatus, @Param("nextStatus") String nextStatus, @Param("allowRoleKey") String allowRoleKey);

    /**
     * 查询状态流转列表
     *
     * @param cgoBulkStatusFlow 查询条件
     * @return 状态流转记录集合
     */
    List<CgoBulkStatusFlow> selectCgoBulkStatusFlowList(CgoBulkStatusFlow cgoBulkStatusFlow);

    /**
     * 根据ID查询状态流转
     *
     * @param id 主键
     * @return 状态流转记录
     */
    CgoBulkStatusFlow selectCgoBulkStatusFlowById(Integer id);

    /**
     * 根据当前状态和角色key查询可用的下一个状态列表
     *
     * @param currentStatus 当前状态
     * @param allowRoleKey 允许的角色key
     * @return 可用的下一个状态列表
     */
    List<String> selectAvailableNextStatus(@Param("currentStatus") String currentStatus, @Param("allowRoleKey") String allowRoleKey);

    /**
     * 新增状态流转
     *
     * @param cgoBulkStatusFlow 状态流转记录
     * @return 结果
     */
    int insertCgoBulkStatusFlow(CgoBulkStatusFlow cgoBulkStatusFlow);

    /**
     * 修改状态流转
     *
     * @param cgoBulkStatusFlow 状态流转记录
     * @return 结果
     */
    int updateCgoBulkStatusFlow(CgoBulkStatusFlow cgoBulkStatusFlow);

    /**
     * 删除状态流转
     *
     * @param id 主键
     * @return 结果
     */
    int deleteCgoBulkStatusFlowById(Integer id);

    /**
     * 批量删除状态流转
     *
     * @param ids 主键集合
     * @return 结果
     */
    int deleteCgoBulkStatusFlowByIds(Integer[] ids);
}

