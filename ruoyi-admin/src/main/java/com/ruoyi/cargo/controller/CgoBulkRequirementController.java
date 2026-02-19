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
import com.ruoyi.cargo.domain.CgoBulkRequirement;
import com.ruoyi.cargo.service.ICgoBulkRequirementService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 散货需求Controller
 * 
 * @author A1
 * @date 2025-01-24
 */
@Api(tags = "散货需求管理")
@RestController
@RequestMapping("/cargo/requirement")
public class CgoBulkRequirementController extends BaseController
{
    @Autowired
    private ICgoBulkRequirementService cgoBulkRequirementService;

    /**
     * 查询散货需求列表
     */
    @ApiOperation("查询散货需求列表")
    @PreAuthorize("@ss.hasPermi('cargo:requirement:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoBulkRequirement cgoBulkRequirement)
    {
        try {
            startPage();
            List<CgoBulkRequirement> list = cgoBulkRequirementService.selectCgoBulkRequirementList(cgoBulkRequirement);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询散货需求列表时发生异常:", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 查询所有有效的散货需求
     */
    @ApiOperation("查询所有有效的散货需求")
    @PreAuthorize("@ss.hasPermi('cargo:requirement:list')")
    @GetMapping("/listAll")
    public AjaxResult listAll()
    {
        try {
            List<CgoBulkRequirement> list = cgoBulkRequirementService.selectAllValidCgoBulkRequirement();
            return success(list);
        } catch (Exception e) {
            logger.error("查询所有有效的散货需求时发生异常:", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 导出散货需求列表
     */
    @ApiOperation("导出散货需求列表")
    @PreAuthorize("@ss.hasPermi('cargo:requirement:export')")
    @Log(title = "散货需求", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoBulkRequirement cgoBulkRequirement)
    {
        try {
            List<CgoBulkRequirement> list = cgoBulkRequirementService.selectCgoBulkRequirementList(cgoBulkRequirement);
            ExcelUtil<CgoBulkRequirement> util = new ExcelUtil<CgoBulkRequirement>(CgoBulkRequirement.class);
            util.exportExcel(response, list, "散货需求数据");
        } catch (Exception e) {
            logger.error("导出散货需求列表时发生异常:", e);
        }
    }

    /**
     * 获取散货需求详细信息
     */
    @ApiOperation("获取散货需求详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:requirement:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoBulkRequirementService.selectCgoBulkRequirementById(id));
        } catch (Exception e) {
            logger.error("获取散货需求详细信息时发生异常:", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 新增散货需求
     */
    @ApiOperation("新增散货需求")
    @PreAuthorize("@ss.hasPermi('cargo:requirement:add')")
    @Log(title = "散货需求", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoBulkRequirement cgoBulkRequirement)
    {
        try {
            return toAjax(cgoBulkRequirementService.insertCgoBulkRequirement(cgoBulkRequirement));
        } catch (Exception e) {
            logger.error("新增散货需求时发生异常:", e);
            return error("保存失败，请联系管理员");
        }
    }

    /**
     * 修改散货需求
     */
    @ApiOperation("修改散货需求")
    @PreAuthorize("@ss.hasPermi('cargo:requirement:edit')")
    @Log(title = "散货需求", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoBulkRequirement cgoBulkRequirement)
    {
        try {
            return toAjax(cgoBulkRequirementService.updateCgoBulkRequirement(cgoBulkRequirement));
        } catch (Exception e) {
            logger.error("修改散货需求时发生异常:", e);
            return error("更新失败，请联系管理员");
        }
    }

    /**
     * 删除散货需求
     */
    @ApiOperation("删除散货需求")
    @PreAuthorize("@ss.hasPermi('cargo:requirement:remove')")
    @Log(title = "散货需求", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoBulkRequirementService.deleteCgoBulkRequirementByIds(ids));
        } catch (Exception e) {
            logger.error("删除散货需求时发生异常:", e);
            return error("删除失败，请联系管理员");
        }
    }
}