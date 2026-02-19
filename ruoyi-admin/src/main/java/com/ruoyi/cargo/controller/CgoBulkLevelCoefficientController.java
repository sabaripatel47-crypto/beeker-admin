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
import com.ruoyi.cargo.domain.CgoBulkLevelCoefficient;
import com.ruoyi.cargo.service.ICgoBulkLevelCoefficientService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 散货等级系数Controller
 * 
 * @author A1
 * @date 2025-01-27
 */
@Api(tags = "散货等级系数管理")
@RestController
@RequestMapping("/cargo/bulkLevelCoefficient")
public class CgoBulkLevelCoefficientController extends BaseController
{
    @Autowired
    private ICgoBulkLevelCoefficientService cgoBulkLevelCoefficientService;

    /**
     * 查询散货等级系数列表
     */
    @ApiOperation("查询散货等级系数列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkLevelCoefficient:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoBulkLevelCoefficient cgoBulkLevelCoefficient)
    {
        try {
            startPage();
            List<CgoBulkLevelCoefficient> list = cgoBulkLevelCoefficientService.selectCgoBulkLevelCoefficientList(cgoBulkLevelCoefficient);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询散货等级系数列表时发生异常:", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 导出散货等级系数列表
     */
    @ApiOperation("导出散货等级系数列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkLevelCoefficient:export')")
    @Log(title = "散货等级系数", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoBulkLevelCoefficient cgoBulkLevelCoefficient)
    {
        try {
            List<CgoBulkLevelCoefficient> list = cgoBulkLevelCoefficientService.selectCgoBulkLevelCoefficientList(cgoBulkLevelCoefficient);
            ExcelUtil<CgoBulkLevelCoefficient> util = new ExcelUtil<CgoBulkLevelCoefficient>(CgoBulkLevelCoefficient.class);
            util.exportExcel(response, list, "散货等级系数数据");
        } catch (Exception e) {
            logger.error("导出散货等级系数列表时发生异常:", e);
        }
    }

    /**
     * 获取散货等级系数详细信息
     */
    @ApiOperation("获取散货等级系数详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:bulkLevelCoefficient:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoBulkLevelCoefficientService.selectCgoBulkLevelCoefficientById(id));
        } catch (Exception e) {
            logger.error("获取散货等级系数详细信息时发生异常:", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 新增散货等级系数
     */
    @ApiOperation("新增散货等级系数")
    @PreAuthorize("@ss.hasPermi('cargo:bulkLevelCoefficient:add')")
    @Log(title = "散货等级系数", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoBulkLevelCoefficient cgoBulkLevelCoefficient)
    {
        try {
            return toAjax(cgoBulkLevelCoefficientService.insertCgoBulkLevelCoefficient(cgoBulkLevelCoefficient));
        } catch (IllegalArgumentException e){
            return error(e.getMessage());
        }catch (Exception e) {
            logger.error("新增散货等级系数时发生异常:", e);
            return error("保存失败，请联系管理员");
        }
    }

    /**
     * 修改散货等级系数
     */
    @ApiOperation("修改散货等级系数")
    @PreAuthorize("@ss.hasPermi('cargo:bulkLevelCoefficient:edit')")
    @Log(title = "散货等级系数", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoBulkLevelCoefficient cgoBulkLevelCoefficient)
    {
        try {
            return toAjax(cgoBulkLevelCoefficientService.updateCgoBulkLevelCoefficient(cgoBulkLevelCoefficient));
        } catch (IllegalArgumentException e){
            return error(e.getMessage());
        }catch (Exception e) {
            logger.error("修改散货等级系数时发生异常:", e);
            return error("更新失败，请联系管理员");
        }
    }

    /**
     * 删除散货等级系数
     */
    @ApiOperation("删除散货等级系数")
    @PreAuthorize("@ss.hasPermi('cargo:bulkLevelCoefficient:remove')")
    @Log(title = "散货等级系数", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoBulkLevelCoefficientService.deleteCgoBulkLevelCoefficientByIds(ids));
        } catch (Exception e) {
            logger.error("删除散货等级系数时发生异常:", e);
            return error("删除失败，请联系管理员");
        }
    }
}