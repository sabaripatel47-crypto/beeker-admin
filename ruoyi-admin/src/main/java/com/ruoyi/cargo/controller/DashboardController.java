package com.ruoyi.cargo.controller;

import com.ruoyi.cargo.service.IDashboardService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.user.domain.CgoCompanyUserInfo;
import com.ruoyi.user.service.ICgoCompanyUserInfoService;
import com.ruoyi.user.service.ICgoCompanyInfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Dashboard数据统计Controller
 * 
 * @author A1
 * @date 2025-01-24
 */
@Api(tags = "Dashboard")
@RestController
@RequestMapping("/cargo/dashboard")
public class DashboardController extends BaseController
{
    @Autowired
    private IDashboardService dashboardService;
    
    @Autowired
    private ICgoCompanyUserInfoService cgoCompanyUserInfoService;
    
    @Autowired
    private ICgoCompanyInfoService cgoCompanyInfoService;

    /**
     * 获取当前用户的企业名称，如果是企业用户则返回企业名称，如果是管理员则返回null
     */
    private String getCurrentUserCompanyName() {
        try {
            String username = SecurityUtils.getUsername();
            CgoCompanyUserInfo companyUser = cgoCompanyUserInfoService.selectCgoCompanyUserInfoByUserName(username);
            if (companyUser != null) {
                // 企业用户：获取企业名称
                return cgoCompanyInfoService.selectCgoCompanyInfoById(companyUser.getCompanyId()).getCompanyName();
            }
        } catch (Exception e) {
            // 如果获取失败，返回null
        }
        return null; // 管理员用户返回null，查询所有数据
    }

    /**
     * 获取散货订单今日数据概览
     */
    @ApiOperation("获取散货订单本月数据概览")
    @GetMapping("/bulkOrderStats")
    public AjaxResult getBulkOrderStats()
    {
        try {
            String companyName = getCurrentUserCompanyName();
            return success(dashboardService.getBulkOrderStats(companyName));
        } catch (Exception e) {
            return error("获取散货订单数据概览失败");
        }
    }

    /**
     * 获取集卡订单今日数据概览
     */
    @ApiOperation("获取集卡订单本月数据概览")
    @GetMapping("/truckOrderStats")
    public AjaxResult getTruckOrderStats()
    {
        try {
            String companyName = getCurrentUserCompanyName();
            return success(dashboardService.getTruckOrderStats(companyName));
        } catch (Exception e) {
            return error("获取集卡订单数据概览失败");
        }
    }

    /**
     * 获取订单占比数据（饼图）
     * @param month 月份，格式：2025-09
     */
    @ApiOperation("获取订单占比数据（饼图）")
    @GetMapping("/orderRatio")
    public AjaxResult getOrderRatio(@RequestParam String month)
    {
        try {
            String companyName = getCurrentUserCompanyName();
            return success(dashboardService.getOrderRatio(month, companyName));
        } catch (Exception e) {
            return error("获取订单占比数据失败");
        }
    }

    /**
     * 获取近半年订单增长数据（折线图）
     */
    @ApiOperation("获取近半年订单增长数据（折线图）")
    @GetMapping("/orderTrend")
    public AjaxResult getOrderTrend()
    {
        try {
            String companyName = getCurrentUserCompanyName();
            return success(dashboardService.getOrderTrend(companyName));
        } catch (Exception e) {
            return error("获取订单增长数据失败");
        }
    }

    /**
     * 全局模糊查询订单号
     * 根据输入的订单号模糊匹配所有订单类型（集卡、散货、项目）
     * @param orderNumber 订单号（支持模糊匹配）
     * @return 匹配的订单列表，包含订单号和订单类型
     */
    @ApiOperation("全局模糊查询订单号")
    @GetMapping("/searchOrders")
    public AjaxResult searchOrders(@RequestParam String orderNumber)
    {
        try {
            String companyName = getCurrentUserCompanyName();
            return success(dashboardService.searchOrdersByNumber(orderNumber, companyName));
        } catch (Exception e) {
            return error("查询订单号失败");
        }
    }
}