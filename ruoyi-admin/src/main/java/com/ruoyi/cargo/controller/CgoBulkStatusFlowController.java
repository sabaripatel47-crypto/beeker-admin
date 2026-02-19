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
import com.ruoyi.cargo.domain.CgoBulkStatusFlow;
import com.ruoyi.cargo.service.ICgoBulkStatusFlowService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

/**
 * 散货订单状态流转Controller
 *
 * @author
 * @date 2025-11-11
 */
@Api(tags = "散货订单状态流转管理")
@RestController
@RequestMapping("/cargo/bulkStatusFlow")
public class CgoBulkStatusFlowController extends BaseController
{
    @Autowired
    private ICgoBulkStatusFlowService cgoBulkStatusFlowService;

    /**
     * 查询散货订单状态流转列表
     */
    @ApiOperation("查询散货订单状态流转列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkStatusFlow:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoBulkStatusFlow cgoBulkStatusFlow)
    {
        try {
            startPage();
            List<CgoBulkStatusFlow> list = cgoBulkStatusFlowService.selectCgoBulkStatusFlowList(cgoBulkStatusFlow);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询散货订单状态流转列表时发生异常:", e);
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
            List<String> list = cgoBulkStatusFlowService.selectAvailableNextStatus(currentStatus, allowRoleKey);
            return success(list);
        } catch (Exception e) {
            logger.error("根据当前状态和角色key查询可用的下一个状态列表时发生异常:", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 导出散货订单状态流转列表
     */
    @ApiOperation("导出散货订单状态流转列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkStatusFlow:export')")
    @Log(title = "散货订单状态流转", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoBulkStatusFlow cgoBulkStatusFlow)
    {
        try {
            List<CgoBulkStatusFlow> list = cgoBulkStatusFlowService.selectCgoBulkStatusFlowList(cgoBulkStatusFlow);
            ExcelUtil<CgoBulkStatusFlow> util = new ExcelUtil<CgoBulkStatusFlow>(CgoBulkStatusFlow.class);
            util.exportExcel(response, list, "散货订单状态流转数据");
        } catch (Exception e) {
            logger.error("导出散货订单状态流转列表时发生异常:", e);
        }
    }

    /**
     * 获取散货订单状态流转详细信息
     */
    @ApiOperation("获取散货订单状态流转详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:bulkStatusFlow:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        try {
            return success(cgoBulkStatusFlowService.selectCgoBulkStatusFlowById(id));
        } catch (Exception e) {
            logger.error("获取散货订单状态流转详细信息时发生异常:", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 新增散货订单状态流转
     */
    @ApiOperation("新增散货订单状态流转")
    @PreAuthorize("@ss.hasPermi('cargo:bulkStatusFlow:add')")
    @Log(title = "散货订单状态流转", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoBulkStatusFlow cgoBulkStatusFlow)
    {
        try {
            return toAjax(cgoBulkStatusFlowService.insertCgoBulkStatusFlow(cgoBulkStatusFlow));
        } catch (Exception e) {
            logger.error("新增散货订单状态流转时发生异常:", e);
            return error("保存失败，请联系管理员");
        }
    }

    /**
     * 修改散货订单状态流转
     */
    @ApiOperation("修改散货订单状态流转")
    @PreAuthorize("@ss.hasPermi('cargo:bulkStatusFlow:edit')")
    @Log(title = "散货订单状态流转", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoBulkStatusFlow cgoBulkStatusFlow)
    {
        try {
            return toAjax(cgoBulkStatusFlowService.updateCgoBulkStatusFlow(cgoBulkStatusFlow));
        } catch (Exception e) {
            logger.error("修改散货订单状态流转时发生异常:", e);
            return error("更新失败，请联系管理员");
        }
    }

    /**
     * 删除散货订单状态流转
     */
    @ApiOperation("删除散货订单状态流转")
    @PreAuthorize("@ss.hasPermi('cargo:bulkStatusFlow:remove')")
    @Log(title = "散货订单状态流转", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        try {
            return toAjax(cgoBulkStatusFlowService.deleteCgoBulkStatusFlowByIds(ids));
        } catch (Exception e) {
            logger.error("删除散货订单状态流转时发生异常:", e);
            return error("删除失败，请联系管理员");
        }
    }
}