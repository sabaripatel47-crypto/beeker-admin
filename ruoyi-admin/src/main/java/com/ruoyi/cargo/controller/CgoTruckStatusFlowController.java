package com.ruoyi.cargo.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.cargo.domain.CgoTruckStatusFlow;
import com.ruoyi.cargo.service.ICgoTruckStatusFlowService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

/**
 * 集卡订单状态流转Controller
 *
 * @author
 * @date 2025-11-11
 */
@Api(tags = "集卡订单状态流转管理")
@RestController
@RequestMapping("/cargo/truckStatusFlow")
public class CgoTruckStatusFlowController extends BaseController
{
    @Autowired
    private ICgoTruckStatusFlowService cgoTruckStatusFlowService;

    /**
     * 查询集卡订单状态流转列表
     */
    @ApiOperation("查询集卡订单状态流转列表")
    @PreAuthorize("@ss.hasPermi('cargo:truckStatusFlow:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoTruckStatusFlow cgoTruckStatusFlow)
    {
        try {
            startPage();
            List<CgoTruckStatusFlow> list = cgoTruckStatusFlowService.selectCgoTruckStatusFlowList(cgoTruckStatusFlow);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询集卡订单状态流转列表失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 根据当前状态和角色key查询可用的下一个状态列表
     */
    @ApiOperation("根据当前状态和角色key查询可用的下一个状态列表")
    @GetMapping("/availableNextStatus")
    public AjaxResult getAvailableNextStatus(
        @ApiParam("当前状态") @RequestParam String currentStatus,
        @ApiParam("允许的角色key") @RequestParam String allowRoleKey)
    {
        try {
            List<String> list = cgoTruckStatusFlowService.selectAvailableNextStatus(currentStatus, allowRoleKey);
            return success(list);
        } catch (Exception e) {
            logger.error("查询可用的下一个状态列表失败", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 导出集卡订单状态流转列表
     */
    @ApiOperation("导出集卡订单状态流转列表")
    @PreAuthorize("@ss.hasPermi('cargo:truckStatusFlow:export')")
    @Log(title = "集卡订单状态流转", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoTruckStatusFlow cgoTruckStatusFlow)
    {
        try {
            List<CgoTruckStatusFlow> list = cgoTruckStatusFlowService.selectCgoTruckStatusFlowList(cgoTruckStatusFlow);
            ExcelUtil<CgoTruckStatusFlow> util = new ExcelUtil<CgoTruckStatusFlow>(CgoTruckStatusFlow.class);
            util.exportExcel(response, list, "集卡订单状态流转数据");
        } catch (Exception e) {
            logger.error("导出集卡订单状态流转列表失败", e);
        }
    }

    /**
     * 获取集卡订单状态流转详细信息
     */
    @ApiOperation("获取集卡订单状态流转详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:truckStatusFlow:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        try {
            return success(cgoTruckStatusFlowService.selectCgoTruckStatusFlowById(id));
        } catch (Exception e) {
            logger.error("获取集卡订单状态流转详情失败", e);
            return error("获取详情失败，请联系管理员");
        }
    }

    /**
     * 新增集卡订单状态流转
     */
    @ApiOperation("新增集卡订单状态流转")
    @PreAuthorize("@ss.hasPermi('cargo:truckStatusFlow:add')")
    @Log(title = "集卡订单状态流转", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoTruckStatusFlow cgoTruckStatusFlow)
    {
        try {
            return toAjax(cgoTruckStatusFlowService.insertCgoTruckStatusFlow(cgoTruckStatusFlow));
        } catch (Exception e) {
            logger.error("新增集卡订单状态流转失败", e);
            return error("新增失败，请联系管理员");
        }
    }

    /**
     * 修改集卡订单状态流转
     */
    @ApiOperation("修改集卡订单状态流转")
    @PreAuthorize("@ss.hasPermi('cargo:truckStatusFlow:edit')")
    @Log(title = "集卡订单状态流转", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoTruckStatusFlow cgoTruckStatusFlow)
    {
        try {
            return toAjax(cgoTruckStatusFlowService.updateCgoTruckStatusFlow(cgoTruckStatusFlow));
        } catch (Exception e) {
            logger.error("修改集卡订单状态流转失败", e);
            return error("修改失败，请联系管理员");
        }
    }

    /**
     * 删除集卡订单状态流转
     */
    @ApiOperation("删除集卡订单状态流转")
    @PreAuthorize("@ss.hasPermi('cargo:truckStatusFlow:remove')")
    @Log(title = "集卡订单状态流转", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        try {
            return toAjax(cgoTruckStatusFlowService.deleteCgoTruckStatusFlowByIds(ids));
        } catch (Exception e) {
            logger.error("删除集卡订单状态流转失败", e);
            return error("删除失败，请联系管理员");
        }
    }
}