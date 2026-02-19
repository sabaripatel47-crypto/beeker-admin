package com.ruoyi.cargo.service.impl;

import com.ruoyi.cargo.mapper.DashboardMapper;
import com.ruoyi.cargo.service.IDashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Dashboard数据统计Service业务层处理
 * 
 * @author A1
 * @date 2025-01-24
 */
@Service
public class DashboardServiceImpl implements IDashboardService
{
    @Autowired
    private DashboardMapper dashboardMapper;

    @Override
    public Map<String, Object> getBulkOrderStats(String companyName)
    {
        Map<String, Object> result = new HashMap<>();
        
        int totalCurrentMonth = dashboardMapper.getBulkOrderCountToday(companyName);
        result.put("totalCurrentMonth", totalCurrentMonth);
        
        int totalLastMonth = dashboardMapper.getBulkOrderCountLastMonth(companyName);
        double growthRate = calculateGrowthRate(totalCurrentMonth, totalLastMonth);
        result.put("growthRate", growthRate);
        
        Map<String, Integer> statusCounts = dashboardMapper.getBulkOrderStatusCounts(companyName);
//        Integer gotGoods = statusCounts.get("订单异常，请协助（已提货）");
//        Integer delivered = statusCounts.get("订单异常，请协助（已送达）");
//        Integer inTransit = statusCounts.get("订单异常，请协助（正在运输）");
//        int count = (gotGoods != null ? gotGoods : 0) + (delivered != null ? delivered : 0) + (inTransit != null ? inTransit : 0);
//        statusCounts = new HashMap<>(statusCounts);
//        statusCounts.put("订单异常，请协助", count);
        result.put("statusCounts", statusCounts);
        
        List<Map<String, Object>> latestOrders = dashboardMapper.getLatestBulkOrders(3, companyName);
        result.put("latestOrders", latestOrders);
        
        return result;
    }

    @Override
    public Map<String, Object> getTruckOrderStats(String companyName)
    {
        Map<String, Object> result = new HashMap<>();
        
        int totalCurrentMonth = dashboardMapper.getTruckOrderCountToday(companyName);
        result.put("totalCurrentMonth", totalCurrentMonth);
        
        int totalLastMonth = dashboardMapper.getTruckOrderCountLastMonth(companyName);
        double growthRate = calculateGrowthRate(totalCurrentMonth, totalLastMonth);
        result.put("growthRate", growthRate);
        
        Map<String, Integer> statusCounts = dashboardMapper.getTruckOrderStatusCounts(companyName);
//        Integer containerExtracted = statusCounts.get("订单异常，请协助（已提取集装箱）");
//        Integer arrived = statusCounts.get("订单异常，请协助（已到达收货地址）");
//        Integer unloaded = statusCounts.get("订单异常，请协助（已卸货）");
//        Integer inTransit = statusCounts.get("订单异常，请协助（正在运输）");
//        Integer containerReturned = statusCounts.get("订单异常，请协助（已还柜）");
//        int count = (containerExtracted != null ? containerExtracted : 0) +
//                (arrived != null ? arrived : 0) +
//                (unloaded != null ? unloaded : 0) +
//                (inTransit != null ? inTransit : 0) +
//                (containerReturned != null ? containerReturned : 0);
//        statusCounts = new HashMap<>(statusCounts);
//        statusCounts.put("订单异常，请协助", count);
        result.put("statusCounts", statusCounts);
        
        List<Map<String, Object>> latestOrders = dashboardMapper.getLatestTruckOrders(3, companyName);
        result.put("latestOrders", latestOrders);
        
        return result;
    }

    @Override
    public Map<String, Object> getOrderRatio(String month, String companyName)
    {
        Map<String, Object> result = new HashMap<>();
        
        // 解析月份参数
        String[] monthParts = month.split("-");
        int year = Integer.parseInt(monthParts[0]);
        int monthValue = Integer.parseInt(monthParts[1]);
        
        // 获取该月份的散货订单数量
        int bulkOrderCount = dashboardMapper.getBulkOrderCountByMonth(year, monthValue, companyName);
        
        // 获取该月份的集卡订单数量
        int truckOrderCount = dashboardMapper.getTruckOrderCountByMonth(year, monthValue, companyName);
        
        int totalCount = bulkOrderCount + truckOrderCount;
        
        // 计算占比
        double bulkRatio = totalCount > 0 ? (double) bulkOrderCount / totalCount * 100 : 0;
        double truckRatio = totalCount > 0 ? (double) truckOrderCount / totalCount * 100 : 0;
        
        result.put("bulkOrderCount", bulkOrderCount);
        result.put("bulkOrderRatio", Math.round(bulkRatio * 100.0) / 100.0);
        result.put("truckOrderCount", truckOrderCount);
        result.put("truckOrderRatio", Math.round(truckRatio * 100.0) / 100.0);
        result.put("totalCount", totalCount);
        
        return result;
    }

    @Override
    public Map<String, Object> getOrderTrend(String companyName)
    {
        Map<String, Object> result = new HashMap<>();
        
        // 获取近6个月的数据
        List<Map<String, Object>> trendData = new ArrayList<>();
        
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
        
        for (int i = 5; i >= 0; i--) {
            LocalDate monthDate = currentDate.minusMonths(i);
            String monthStr = monthDate.format(formatter);
            
            int year = monthDate.getYear();
            int month = monthDate.getMonthValue();
            
            int bulkOrderCount = dashboardMapper.getBulkOrderCountByMonth(year, month, companyName);
            int truckOrderCount = dashboardMapper.getTruckOrderCountByMonth(year, month, companyName);
            
            Map<String, Object> monthData = new HashMap<>();
            monthData.put("month", monthStr);
            monthData.put("bulkOrderCount", bulkOrderCount);
            monthData.put("truckOrderCount", truckOrderCount);
            
            trendData.add(monthData);
        }
        
        result.put("trendData", trendData);
        return result;
    }

    @Override
    public List<Map<String, Object>> searchOrdersByNumber(String orderNumber, String companyName)
    {
        List<Map<String, Object>> result = new ArrayList<>();
        
        // 查询集卡订单
        List<Map<String, Object>> truckOrders = dashboardMapper.searchTruckOrdersByNumber(orderNumber, companyName);
        for (Map<String, Object> order : truckOrders) {
            Map<String, Object> orderInfo = new HashMap<>();
            orderInfo.put("orderNumber", order.get("orderNumber"));
            orderInfo.put("orderType", "集卡");
            result.add(orderInfo);
        }
        
        // 查询散货订单
        List<Map<String, Object>> bulkOrders = dashboardMapper.searchBulkOrdersByNumber(orderNumber, companyName);
        for (Map<String, Object> order : bulkOrders) {
            Map<String, Object> orderInfo = new HashMap<>();
            orderInfo.put("orderNumber", order.get("orderNumber"));
            orderInfo.put("orderType", "散货");
            result.add(orderInfo);
        }
        
        // 查询项目订单
        List<Map<String, Object>> projectOrders = dashboardMapper.searchProjectOrdersByNumber(orderNumber, companyName);
        for (Map<String, Object> order : projectOrders) {
            Map<String, Object> orderInfo = new HashMap<>();
            orderInfo.put("orderNumber", order.get("orderNumber"));
            orderInfo.put("orderType", "项目");
            result.add(orderInfo);
        }
        
        return result;
    }

    /**
     * 计算增长率
     */
    private double calculateGrowthRate(int current, int previous)
    {
        if (previous == 0) {
            return current > 0 ? 100.0 : 0.0;
        }
        
        double rate = ((double) (current - previous) / previous) * 100;
        return Math.round(rate * 100.0) / 100.0;
    }
}
