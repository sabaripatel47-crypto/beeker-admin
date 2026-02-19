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
import com.ruoyi.cargo.domain.CgoIndustryType;
import com.ruoyi.cargo.service.ICgoIndustryTypeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.annotation.Anonymous;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 行业类型Controller
 * 
 * @author A1
 * @date 2025-01-24
 */
@Api(tags = "行业类型管理")
@RestController
@RequestMapping("/cargo/industryType")
public class CgoIndustryTypeController extends BaseController
{
    @Autowired
    private ICgoIndustryTypeService cgoIndustryTypeService;

    /**
     * 查询行业类型列表
     */
    @ApiOperation("查询行业类型列表")
    @PreAuthorize("@ss.hasPermi('cargo:industryType:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoIndustryType cgoIndustryType)
    {
        try {
            startPage();
            List<CgoIndustryType> list = cgoIndustryTypeService.selectCgoIndustryTypeList(cgoIndustryType);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询行业类型列表失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 获取所有有效的行业类型（用于下拉框）
     */
    @ApiOperation("获取所有有效的行业类型（用于下拉框）")
    @Anonymous
    @GetMapping("/all")
    public AjaxResult getAllValidIndustryTypes()
    {
        try {
            List<CgoIndustryType> list = cgoIndustryTypeService.selectAllValidIndustryTypes();
            return success(list);
        } catch (Exception e) {
            logger.error("获取所有有效的行业类型失败", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 导出行业类型列表
     */
    @ApiOperation("导出行业类型列表")
    @PreAuthorize("@ss.hasPermi('cargo:industryType:export')")
    @Log(title = "行业类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoIndustryType cgoIndustryType)
    {
        try {
            List<CgoIndustryType> list = cgoIndustryTypeService.selectCgoIndustryTypeList(cgoIndustryType);
            ExcelUtil<CgoIndustryType> util = new ExcelUtil<CgoIndustryType>(CgoIndustryType.class);
            util.exportExcel(response, list, "行业类型数据");
        } catch (Exception e) {
            logger.error("导出行业类型列表失败", e);
        }
    }

    /**
     * 获取行业类型详细信息
     */
    @ApiOperation("获取行业类型详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:industryType:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoIndustryTypeService.selectCgoIndustryTypeById(id));
        } catch (Exception e) {
            logger.error("获取行业类型详情失败", e);
            return error("获取详情失败，请联系管理员");
        }
    }

    /**
     * 新增行业类型
     */
    @ApiOperation("新增行业类型")
    @PreAuthorize("@ss.hasPermi('cargo:industryType:add')")
    @Log(title = "行业类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoIndustryType cgoIndustryType)
    {
        try {
            return toAjax(cgoIndustryTypeService.insertCgoIndustryType(cgoIndustryType));
        } catch (Exception e) {
            logger.error("新增行业类型失败", e);
            return error("新增失败，请联系管理员");
        }
    }

    /**
     * 修改行业类型
     */
    @ApiOperation("修改行业类型")
    @PreAuthorize("@ss.hasPermi('cargo:industryType:edit')")
    @Log(title = "行业类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoIndustryType cgoIndustryType)
    {
        try {
            return toAjax(cgoIndustryTypeService.updateCgoIndustryType(cgoIndustryType));
        } catch (Exception e) {
            logger.error("修改行业类型失败", e);
            return error("修改失败，请联系管理员");
        }
    }

    /**
     * 删除行业类型
     */
    @ApiOperation("删除行业类型")
    @PreAuthorize("@ss.hasPermi('cargo:industryType:remove')")
    @Log(title = "行业类型", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoIndustryTypeService.deleteCgoIndustryTypeByIds(ids));
        } catch (Exception e) {
            logger.error("删除行业类型失败", e);
            return error("删除失败，请联系管理员");
        }
    }
}