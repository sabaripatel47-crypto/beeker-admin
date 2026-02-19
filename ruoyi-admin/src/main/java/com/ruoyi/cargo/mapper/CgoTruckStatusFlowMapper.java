package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoTruckStatusFlow;
import org.apache.ibatis.annotations.Param;

/**
 * 集卡订单状态流转Mapper接口
 *
 * @author
 * @date 2025-11-11
 */
public interface CgoTruckStatusFlowMapper
{
    /**
     * 查询状态流转是否允许
     *
     * @param currentStatus 当前状态
     * @param nextStatus 下一个状态
     * @param allowRoleKey 允许的角色key
     * @return 状态流转记录
     */
    CgoTruckStatusFlow selectStatusFlow(@Param("currentStatus") String currentStatus, @Param("nextStatus") String nextStatus, @Param("allowRoleKey") String allowRoleKey);

    /**
     * 查询状态流转列表
     *
     * @param cgoTruckStatusFlow 查询条件
     * @return 状态流转记录集合
     */
    List<CgoTruckStatusFlow> selectCgoTruckStatusFlowList(CgoTruckStatusFlow cgoTruckStatusFlow);

    /**
     * 根据ID查询状态流转
     *
     * @param id 主键
     * @return 状态流转记录
     */
    CgoTruckStatusFlow selectCgoTruckStatusFlowById(Integer id);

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
     * @param cgoTruckStatusFlow 状态流转记录
     * @return 结果
     */
    int insertCgoTruckStatusFlow(CgoTruckStatusFlow cgoTruckStatusFlow);

    /**
     * 修改状态流转
     *
     * @param cgoTruckStatusFlow 状态流转记录
     * @return 结果
     */
    int updateCgoTruckStatusFlow(CgoTruckStatusFlow cgoTruckStatusFlow);

    /**
     * 删除状态流转
     *
     * @param id 主键
     * @return 结果
     */
    int deleteCgoTruckStatusFlowById(Integer id);

    /**
     * 批量删除状态流转
     *
     * @param ids 主键集合
     * @return 结果
     */
    int deleteCgoTruckStatusFlowByIds(Integer[] ids);
}

