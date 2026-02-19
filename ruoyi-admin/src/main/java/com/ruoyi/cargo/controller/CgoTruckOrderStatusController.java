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
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.cargo.domain.CgoTruckOrderStatus;
import com.ruoyi.cargo.service.ICgoTruckOrderStatusService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 集卡订单状态Controller
 * 
 * @author A1
 * @date 2025-01-24
 */
@Api(tags = "集卡订单状态管理")
@RestController
@RequestMapping("/cargo/truckOrderStatus")
public class CgoTruckOrderStatusController extends BaseController
{
    @Autowired
    private ICgoTruckOrderStatusService cgoTruckOrderStatusService;

    /**
     * 查询集卡订单状态列表
     */
    @ApiOperation("查询集卡订单状态列表")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrderStatus:list')")
    @GetMapping("/list")
    public AjaxResult list(CgoTruckOrderStatus cgoTruckOrderStatus)
    {
        try {
            startPage();
            List<CgoTruckOrderStatus> list = cgoTruckOrderStatusService.selectCgoTruckOrderStatusList(cgoTruckOrderStatus);
            return success(getDataTable(list));
        } catch (Exception e) {
            return error("查询集卡订单状态列表失败");
        }
    }

    /**
     * 导出集卡订单状态列表
     */
    @ApiOperation("导出集卡订单状态列表")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrderStatus:export')")
    @Log(title = "集卡订单状态", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoTruckOrderStatus cgoTruckOrderStatus)
    {
        try {
            List<CgoTruckOrderStatus> list = cgoTruckOrderStatusService.selectCgoTruckOrderStatusList(cgoTruckOrderStatus);
            ExcelUtil<CgoTruckOrderStatus> util = new ExcelUtil<CgoTruckOrderStatus>(CgoTruckOrderStatus.class);
            util.exportExcel(response, list, "集卡订单状态数据");
        } catch (Exception e) {
            // 导出操作在响应流中进行，无法返回标准AjaxResult
            // 异常处理由框架全局异常处理器完成
            throw new RuntimeException("导出集卡订单状态失败", e);
        }
    }

    /**
     * 获取集卡订单状态详细信息
     */
    @ApiOperation("获取集卡订单状态详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrderStatus:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoTruckOrderStatusService.selectCgoTruckOrderStatusById(id));
        } catch (Exception e) {
            return error("获取集卡订单状态失败");
        }
    }

    /**
     * 新增集卡订单状态
     */
    @ApiOperation("新增集卡订单状态")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrderStatus:add')")
    @Log(title = "集卡订单状态", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoTruckOrderStatus cgoTruckOrderStatus)
    {
        try {
            return toAjax(cgoTruckOrderStatusService.insertCgoTruckOrderStatus(cgoTruckOrderStatus));
        } catch (Exception e) {
            return error("新增集卡订单状态失败");
        }
    }

    /**
     * 修改集卡订单状态
     */
    @ApiOperation("修改集卡订单状态")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrderStatus:edit')")
    @Log(title = "集卡订单状态", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoTruckOrderStatus cgoTruckOrderStatus)
    {
        try {
            return toAjax(cgoTruckOrderStatusService.updateCgoTruckOrderStatus(cgoTruckOrderStatus));
        } catch (Exception e) {
            return error("修改集卡订单状态失败");
        }
    }

    /**
     * 删除集卡订单状态
     */
    @ApiOperation("删除集卡订单状态")
    @PreAuthorize("@ss.hasPermi('cargo:truckOrderStatus:remove')")
    @Log(title = "集卡订单状态", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoTruckOrderStatusService.deleteCgoTruckOrderStatusByIds(ids));
        } catch (Exception e) {
            return error("删除集卡订单状态失败");
        }
    }
}