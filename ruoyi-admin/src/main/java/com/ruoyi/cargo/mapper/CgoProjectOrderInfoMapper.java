package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoProjectOrderInfo;
import org.apache.ibatis.annotations.Param;

/**
 * 项目订单信息Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoProjectOrderInfoMapper 
{
    /**
     * 查询项目订单信息
     * 
     * @param id 项目订单信息主键
     * @return 项目订单信息
     */
    public CgoProjectOrderInfo selectCgoProjectOrderInfoById(Long id);

    /**
     * 根据项目订单号查询项目订单详细信息
     * 
     * @param projectOrderNo 项目订单号
     * @return 项目订单信息
     */
    public CgoProjectOrderInfo selectCgoProjectOrderInfoByOrderNo(String projectOrderNo);

    /**
     * 查询项目订单信息列表
     * 
     * @param cgoProjectOrderInfo 项目订单信息
     * @return 项目订单信息集合
     */
    public List<CgoProjectOrderInfo> selectCgoProjectOrderInfoList(CgoProjectOrderInfo cgoProjectOrderInfo);

    /**
     * 新增项目订单信息
     * 
     * @param cgoProjectOrderInfo 项目订单信息
     * @return 结果
     */
    public int insertCgoProjectOrderInfo(CgoProjectOrderInfo cgoProjectOrderInfo);

    /**
     * 修改项目订单信息
     * 
     * @param cgoProjectOrderInfo 项目订单信息
     * @return 结果
     */
    public int updateCgoProjectOrderInfo(CgoProjectOrderInfo cgoProjectOrderInfo);

    /**
     * 删除项目订单信息
     * 
     * @param id 项目订单信息主键
     * @return 结果
     */
    public int deleteCgoProjectOrderInfoById(Long id);

    /**
     * 批量删除项目订单信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoProjectOrderInfoByIds(Long[] ids);

    /**
     * 模糊匹配订单号查询订单列表
     * 
     * @param orderNoKeyword 订单号关键词（模糊匹配）
     * @param companyName 企业名称（如果为null则查询所有订单）
     * @return 项目订单信息集合
     */
    public List<CgoProjectOrderInfo> selectCgoProjectOrderInfoByOrderNoLike(@Param("orderNoKeyword") String orderNoKeyword, @Param("companyName") String companyName);
}
