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
import com.ruoyi.cargo.domain.CgoBulkWeightLoadingMeter;
import com.ruoyi.cargo.service.ICgoBulkWeightLoadingMeterService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 散货weight与loading_meter对应值Controller
 * 
 * @author A1
 * @date 2025-01-24
 */
@Api(tags = "散货重量装载系数管理")
@RestController
@RequestMapping("/cargo/weightLoadingMeter")
public class CgoBulkWeightLoadingMeterController extends BaseController
{
    @Autowired
    private ICgoBulkWeightLoadingMeterService cgoBulkWeightLoadingMeterService;

    /**
     * 查询散货weight与loading_meter对应值列表
     */
    @ApiOperation("查询散货weight与loading_meter对应值列表")
    @PreAuthorize("@ss.hasPermi('cargo:weightLoadingMeter:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoBulkWeightLoadingMeter cgoBulkWeightLoadingMeter)
    {
        try {
            startPage();
            List<CgoBulkWeightLoadingMeter> list = cgoBulkWeightLoadingMeterService.selectCgoBulkWeightLoadingMeterList(cgoBulkWeightLoadingMeter);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询散货weight与loading_meter对应值列表时发生异常:", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 查询所有有效的weight与loading_meter对应值
     */
    @ApiOperation("查询所有有效的weight与loading_meter对应值")
    @PreAuthorize("@ss.hasPermi('cargo:weightLoadingMeter:list')")
    @GetMapping("/listAll")
    public AjaxResult listAll()
    {
        try {
            List<CgoBulkWeightLoadingMeter> list = cgoBulkWeightLoadingMeterService.selectAllValidCgoBulkWeightLoadingMeter();
            return success(list);
        } catch (Exception e) {
            logger.error("查询所有有效的weight与loading_meter对应值时发生异常:", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 导出散货weight与loading_meter对应值列表
     */
    @ApiOperation("导出散货weight与loading_meter对应值列表")
    @PreAuthorize("@ss.hasPermi('cargo:weightLoadingMeter:export')")
    @Log(title = "散货weight与loading_meter对应值", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoBulkWeightLoadingMeter cgoBulkWeightLoadingMeter)
    {
        try {
            List<CgoBulkWeightLoadingMeter> list = cgoBulkWeightLoadingMeterService.selectCgoBulkWeightLoadingMeterList(cgoBulkWeightLoadingMeter);
            ExcelUtil<CgoBulkWeightLoadingMeter> util = new ExcelUtil<CgoBulkWeightLoadingMeter>(CgoBulkWeightLoadingMeter.class);
            util.exportExcel(response, list, "散货weight与loading_meter对应值数据");
        } catch (Exception e) {
            logger.error("导出散货weight与loading_meter对应值列表时发生异常:", e);
        }
    }

    /**
     * 获取散货weight与loading_meter对应值详细信息
     */
    @ApiOperation("获取散货weight与loading_meter对应值详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:weightLoadingMeter:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoBulkWeightLoadingMeterService.selectCgoBulkWeightLoadingMeterById(id));
        } catch (Exception e) {
            logger.error("获取散货weight与loading_meter对应值详细信息时发生异常:", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 新增散货weight与loading_meter对应值
     */
    @ApiOperation("新增散货weight与loading_meter对应值")
    @PreAuthorize("@ss.hasPermi('cargo:weightLoadingMeter:add')")
    @Log(title = "散货weight与loading_meter对应值", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    public AjaxResult add(@RequestBody CgoBulkWeightLoadingMeter cgoBulkWeightLoadingMeter)
    {
        try {
            return toAjax(cgoBulkWeightLoadingMeterService.insertCgoBulkWeightLoadingMeter(cgoBulkWeightLoadingMeter));
        } catch (IllegalArgumentException e){
            return error(e.getMessage());
        } catch (Exception e) {
            logger.error("新增散货weight与loading_meter对应值时发生异常:", e);
            return error("保存失败，请联系管理员");
        }
    }

    /**
     * 批量新增散货weight与loading_meter对应值
     */
    @ApiOperation("批量新增散货weight与loading_meter对应值")
    @PreAuthorize("@ss.hasPermi('cargo:weightLoadingMeter:add')")
    @Log(title = "散货weight与loading_meter对应值", businessType = BusinessType.INSERT)
    @PostMapping("/addList")
    public AjaxResult addList(@RequestBody List<CgoBulkWeightLoadingMeter> cgoBulkWeightLoadingMeterList)
    {
        try {
            return toAjax(cgoBulkWeightLoadingMeterService.insertCgoBulkWeightLoadingMeterList(cgoBulkWeightLoadingMeterList));
        } catch (IllegalArgumentException e){
            return error(e.getMessage());
        } catch (Exception e) {
            logger.error("批量新增散货weight与loading_meter对应值时发生异常:", e);
            return error("批量保存失败，请联系管理员");
        }
    }

    /**
     * 修改散货weight与loading_meter对应值
     */
    @ApiOperation("修改散货weight与loading_meter对应值")
    @PreAuthorize("@ss.hasPermi('cargo:weightLoadingMeter:edit')")
    @Log(title = "散货weight与loading_meter对应值", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoBulkWeightLoadingMeter cgoBulkWeightLoadingMeter)
    {
        try {
            return toAjax(cgoBulkWeightLoadingMeterService.updateCgoBulkWeightLoadingMeter(cgoBulkWeightLoadingMeter));
        } catch (IllegalArgumentException e){
            return error(e.getMessage());
        } catch (Exception e) {
            logger.error("修改散货weight与loading_meter对应值时发生异常:", e);
            return error("更新失败，请联系管理员");
        }
    }

    /**
     * 删除散货weight与loading_meter对应值
     */
    @ApiOperation("删除散货weight与loading_meter对应值")
    @PreAuthorize("@ss.hasPermi('cargo:weightLoadingMeter:remove')")
    @Log(title = "散货weight与loading_meter对应值", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoBulkWeightLoadingMeterService.deleteCgoBulkWeightLoadingMeterByIds(ids));
        } catch (Exception e) {
            logger.error("删除散货weight与loading_meter对应值时发生异常:", e);
            return error("删除失败，请联系管理员");
        }
    }
}