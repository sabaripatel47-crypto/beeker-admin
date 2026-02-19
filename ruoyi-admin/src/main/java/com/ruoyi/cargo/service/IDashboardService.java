package com.ruoyi.cargo.service;

import java.util.List;
import java.util.Map;

/**
 * Dashboard数据统计Service接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface IDashboardService
{
    /**
     * 获取散货订单本月数据概览
     * @param companyName 用户所属企业名称，如果为null则查询所有数据（管理员）
     * @return 散货订单统计数据
     */
    Map<String, Object> getBulkOrderStats(String companyName);

    /**
     * 获取集卡订单本月数据概览
     * @param companyName 用户所属企业名称，如果为null则查询所有数据（管理员）
     * @return 集卡订单统计数据
     */
    Map<String, Object> getTruckOrderStats(String companyName);

    /**
     * 获取订单占比数据（饼图）
     * @param month 月份，格式：2025-09
     * @param companyName 用户所属企业名称，如果为null则查询所有数据（管理员）
     * @return 订单占比数据
     */
    Map<String, Object> getOrderRatio(String month, String companyName);

    /**
     * 获取近半年订单增长数据（折线图）
     * @param companyName 用户所属企业名称，如果为null则查询所有数据（管理员）
     * @return 订单趋势数据
     */
    Map<String, Object> getOrderTrend(String companyName);

    /**
     * 全局模糊查询订单号
     * 根据输入的订单号模糊匹配所有订单类型（集卡、散货、项目）
     * @param orderNumber 订单号（支持模糊匹配）
     * @param companyName 用户所属企业名称，如果为null则查询所有数据（管理员）
     * @return 匹配的订单列表，每个订单包含订单号和订单类型
     */
    List<Map<String, Object>> searchOrdersByNumber(String orderNumber, String companyName);
}
