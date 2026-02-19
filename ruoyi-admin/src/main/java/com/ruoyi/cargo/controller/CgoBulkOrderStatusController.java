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
import com.ruoyi.cargo.domain.CgoBulkOrderStatus;
import com.ruoyi.cargo.service.ICgoBulkOrderStatusService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 散货订单状态Controller
 * 
 * @author A1
 * @date 2025-01-24
 */
@Api(tags = "散货订单状态管理")
@RestController
@RequestMapping("/cargo/bulkOrderStatus")
public class CgoBulkOrderStatusController extends BaseController
{
    @Autowired
    private ICgoBulkOrderStatusService cgoBulkOrderStatusService;

    /**
     * 查询散货订单状态列表
     */
    @ApiOperation("查询散货订单状态列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrderStatus:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoBulkOrderStatus cgoBulkOrderStatus)
    {
        try {
            startPage();
            List<CgoBulkOrderStatus> list = cgoBulkOrderStatusService.selectCgoBulkOrderStatusList(cgoBulkOrderStatus);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询散货订单状态列表时发生异常:", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 导出散货订单状态列表
     */
    @ApiOperation("导出散货订单状态列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrderStatus:export')")
    @Log(title = "散货订单状态", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoBulkOrderStatus cgoBulkOrderStatus)
    {
        try {
            List<CgoBulkOrderStatus> list = cgoBulkOrderStatusService.selectCgoBulkOrderStatusList(cgoBulkOrderStatus);
            ExcelUtil<CgoBulkOrderStatus> util = new ExcelUtil<CgoBulkOrderStatus>(CgoBulkOrderStatus.class);
            util.exportExcel(response, list, "散货订单状态数据");
        } catch (Exception e) {
            logger.error("导出散货订单状态列表时发生异常:", e);
        }
    }

    /**
     * 获取散货订单状态详细信息
     */
    @ApiOperation("获取散货订单状态详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrderStatus:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoBulkOrderStatusService.selectCgoBulkOrderStatusById(id));
        } catch (Exception e) {
            logger.error("获取散货订单状态详细信息时发生异常:", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 新增散货订单状态
     */
    @ApiOperation("新增散货订单状态")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrderStatus:add')")
    @Log(title = "散货订单状态", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoBulkOrderStatus cgoBulkOrderStatus)
    {
        try {
            return toAjax(cgoBulkOrderStatusService.insertCgoBulkOrderStatus(cgoBulkOrderStatus));
        } catch (Exception e) {
            logger.error("新增散货订单状态时发生异常:", e);
            return error("保存失败，请联系管理员");
        }
    }

    /**
     * 修改散货订单状态
     */
    @ApiOperation("修改散货订单状态")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrderStatus:edit')")
    @Log(title = "散货订单状态", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoBulkOrderStatus cgoBulkOrderStatus)
    {
        try {
            return toAjax(cgoBulkOrderStatusService.updateCgoBulkOrderStatus(cgoBulkOrderStatus));
        } catch (Exception e) {
            logger.error("修改散货订单状态时发生异常:", e);
            return error("更新失败，请联系管理员");
        }
    }

    /**
     * 删除散货订单状态
     */
    @ApiOperation("删除散货订单状态")
    @PreAuthorize("@ss.hasPermi('cargo:bulkOrderStatus:remove')")
    @Log(title = "散货订单状态", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoBulkOrderStatusService.deleteCgoBulkOrderStatusByIds(ids));
        } catch (Exception e) {
            logger.error("删除散货订单状态时发生异常:", e);
            return error("删除失败，请联系管理员");
        }
    }
}