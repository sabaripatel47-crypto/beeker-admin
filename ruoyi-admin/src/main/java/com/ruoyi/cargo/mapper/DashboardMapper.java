package com.ruoyi.cargo.mapper;

import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * Dashboard数据统计Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
@Mapper
public interface DashboardMapper
{
    /**
     * 获取本月散货订单总数
     * @param companyName 用户所属企业名称，如果为null则查询所有数据（管理员）
     */
    int getBulkOrderCountToday(@Param("companyName") String companyName);

    /**
     * 获取上月散货订单总数
     * @param companyName 用户所属企业名称，如果为null则查询所有数据（管理员）
     */
    int getBulkOrderCountLastMonth(@Param("companyName") String companyName);

    /**
     * 获取散货订单各状态数量
     * @param companyName 用户所属企业名称，如果为null则查询所有数据（管理员）
     */
    @MapKey("status")
    Map<String, Integer> getBulkOrderStatusCounts(@Param("companyName") String companyName);

    /**
     * 获取最新的散货订单
     * @param limit 限制数量
     * @param companyName 用户所属企业名称，如果为null则查询所有数据（管理员）
     */
    @MapKey("orderId")
    List<Map<String, Object>> getLatestBulkOrders(@Param("limit") int limit, @Param("companyName") String companyName);

    /**
     * 获取本月集卡订单总数
     * @param companyName 用户所属企业名称，如果为null则查询所有数据（管理员）
     */
    int getTruckOrderCountToday(@Param("companyName") String companyName);

    /**
     * 获取上月集卡订单总数
     * @param companyName 用户所属企业名称，如果为null则查询所有数据（管理员）
     */
    int getTruckOrderCountLastMonth(@Param("companyName") String companyName);

    /**
     * 获取集卡订单各状态数量
     * @param companyName 用户所属企业名称，如果为null则查询所有数据（管理员）
     */
    @MapKey("status")
    Map<String, Integer> getTruckOrderStatusCounts(@Param("companyName") String companyName);

    /**
     * 获取最新的集卡订单
     * @param limit 限制数量
     * @param companyName 用户所属企业名称，如果为null则查询所有数据（管理员）
     */
    @MapKey("orderId")
    List<Map<String, Object>> getLatestTruckOrders(@Param("limit") int limit, @Param("companyName") String companyName);

    /**
     * 获取指定月份的散货订单数量
     * @param year 年份
     * @param month 月份
     * @param companyName 用户所属企业名称，如果为null则查询所有数据（管理员）
     */
    int getBulkOrderCountByMonth(@Param("year") int year, @Param("month") int month, @Param("companyName") String companyName);

    /**
     * 获取指定月份的集卡订单数量
     * @param year 年份
     * @param month 月份
     * @param companyName 用户所属企业名称，如果为null则查询所有数据（管理员）
     */
    int getTruckOrderCountByMonth(@Param("year") int year, @Param("month") int month, @Param("companyName") String companyName);

    /**
     * 根据订单号模糊查询集卡订单
     * @param orderNumber 订单号
     * @param companyName 用户所属企业名称，如果为null则查询所有数据（管理员）
     * @return 订单列表，包含订单号
     */
    List<Map<String, Object>> searchTruckOrdersByNumber(@Param("orderNumber") String orderNumber, @Param("companyName") String companyName);

    /**
     * 根据订单号模糊查询散货订单
     * @param orderNumber 订单号
     * @param companyName 用户所属企业名称，如果为null则查询所有数据（管理员）
     * @return 订单列表，包含订单号
     */
    List<Map<String, Object>> searchBulkOrdersByNumber(@Param("orderNumber") String orderNumber, @Param("companyName") String companyName);

    /**
     * 根据订单号模糊查询项目订单
     * @param orderNumber 订单号
     * @param companyName 用户所属企业名称，如果为null则查询所有数据（管理员）
     * @return 订单列表，包含订单号
     */
    List<Map<String, Object>> searchProjectOrdersByNumber(@Param("orderNumber") String orderNumber, @Param("companyName") String companyName);
}
