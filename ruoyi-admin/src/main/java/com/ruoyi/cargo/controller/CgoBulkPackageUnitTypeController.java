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
import com.ruoyi.cargo.domain.CgoBulkPackageUnitType;
import com.ruoyi.cargo.service.ICgoBulkPackageUnitTypeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 散货货物包装单元信息Controller
 * 
 * @author A1
 * @date 2025-01-27
 */
@Api(tags = "散货货物包装单元信息管理")
@RestController
@RequestMapping("/cargo/bulkPackageUnitType")
public class CgoBulkPackageUnitTypeController extends BaseController
{
    @Autowired
    private ICgoBulkPackageUnitTypeService cgoBulkPackageUnitTypeService;

    /**
     * 查询散货货物包装单元信息列表
     */
    @ApiOperation("查询散货货物包装单元信息列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkPackageUnitType:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoBulkPackageUnitType cgoBulkPackageUnitType)
    {
        try {
            startPage();
            List<CgoBulkPackageUnitType> list = cgoBulkPackageUnitTypeService.selectCgoBulkPackageUnitTypeList(cgoBulkPackageUnitType);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询散货货物包装单元信息列表时发生异常:", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 导出散货货物包装单元信息列表
     */
    @ApiOperation("导出散货货物包装单元信息列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkPackageUnitType:export')")
    @Log(title = "散货货物包装单元信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoBulkPackageUnitType cgoBulkPackageUnitType)
    {
        try {
            List<CgoBulkPackageUnitType> list = cgoBulkPackageUnitTypeService.selectCgoBulkPackageUnitTypeList(cgoBulkPackageUnitType);
            ExcelUtil<CgoBulkPackageUnitType> util = new ExcelUtil<CgoBulkPackageUnitType>(CgoBulkPackageUnitType.class);
            util.exportExcel(response, list, "散货货物包装单元信息数据");
        } catch (Exception e) {
            logger.error("导出散货货物包装单元信息列表时发生异常:", e);
        }
    }

    /**
     * 获取散货货物包装单元信息详细信息
     */
    @ApiOperation("获取散货货物包装单元信息详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:bulkPackageUnitType:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoBulkPackageUnitTypeService.selectCgoBulkPackageUnitTypeById(id));
        } catch (Exception e) {
            logger.error("获取散货货物包装单元信息详细信息时发生异常:", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 新增散货货物包装单元信息
     */
    @ApiOperation("新增散货货物包装单元信息")
    @PreAuthorize("@ss.hasPermi('cargo:bulkPackageUnitType:add')")
    @Log(title = "散货货物包装单元信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoBulkPackageUnitType cgoBulkPackageUnitType)
    {
        try {
            return toAjax(cgoBulkPackageUnitTypeService.insertCgoBulkPackageUnitType(cgoBulkPackageUnitType));
        } catch (Exception e) {
            logger.error("新增散货货物包装单元信息时发生异常:", e);
            return error("保存失败，请联系管理员");
        }
    }

    /**
     * 修改散货货物包装单元信息
     */
    @ApiOperation("修改散货货物包装单元信息")
    @PreAuthorize("@ss.hasPermi('cargo:bulkPackageUnitType:edit')")
    @Log(title = "散货货物包装单元信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoBulkPackageUnitType cgoBulkPackageUnitType)
    {
        try {
            return toAjax(cgoBulkPackageUnitTypeService.updateCgoBulkPackageUnitType(cgoBulkPackageUnitType));
        } catch (Exception e) {
            logger.error("修改散货货物包装单元信息时发生异常:", e);
            return error("更新失败，请联系管理员");
        }
    }

    /**
     * 删除散货货物包装单元信息
     */
    @ApiOperation("删除散货货物包装单元信息")
    @PreAuthorize("@ss.hasPermi('cargo:bulkPackageUnitType:remove')")
    @Log(title = "散货货物包装单元信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoBulkPackageUnitTypeService.deleteCgoBulkPackageUnitTypeByIds(ids));
        } catch (Exception e) {
            logger.error("删除散货货物包装单元信息时发生异常:", e);
            return error("删除失败，请联系管理员");
        }
    }
}