package com.ruoyi.cargo.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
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
import com.ruoyi.cargo.domain.CgoBulkAdrPackageType;
import com.ruoyi.cargo.service.ICgoBulkAdrPackageTypeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 散货adr包装类型Controller
 *
 * @author A1
 * @date 2025-01-27
 */
@Api(tags = "散货危险品类型")
@RestController
@RequestMapping("/cargo/packageType")
public class CgoBulkAdrPackageTypeController extends BaseController
{
    @Autowired
    private ICgoBulkAdrPackageTypeService cgoBulkAdrPackageTypeService;

    /**
     * 查询散货adr包装类型列表
     */
    @ApiOperation("查询散货adr包装类型列表")
    @PreAuthorize("@ss.hasPermi('cargo:packageType:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoBulkAdrPackageType cgoBulkAdrPackageType)
    {

        try {
            startPage();
            List<CgoBulkAdrPackageType> list = cgoBulkAdrPackageTypeService.selectCgoBulkAdrPackageTypeList(cgoBulkAdrPackageType);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询散货adr包装类型列表时发生错误: ", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 导出散货adr包装类型列表
     */
    @ApiOperation("导出散货adr包装类型列表")
    @PreAuthorize("@ss.hasPermi('cargo:packageType:export')")
    @Log(title = "散货adr包装类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoBulkAdrPackageType cgoBulkAdrPackageType)
    {
        List<CgoBulkAdrPackageType> list = cgoBulkAdrPackageTypeService.selectCgoBulkAdrPackageTypeList(cgoBulkAdrPackageType);
        ExcelUtil<CgoBulkAdrPackageType> util = new ExcelUtil<CgoBulkAdrPackageType>(CgoBulkAdrPackageType.class);
        util.exportExcel(response, list, "散货adr包装类型数据");
    }

    /**
     * 获取散货adr包装类型详细信息
     */
    @ApiOperation("获取散货adr包装类型详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:packageType:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoBulkAdrPackageTypeService.selectCgoBulkAdrPackageTypeById(id));
        } catch (Exception e) {
            logger.error("获取散货adr包装类型详细信息时发生错误: ", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 新增散货adr包装类型
     */
    @ApiOperation("新增散货adr包装类型")
    @PreAuthorize("@ss.hasPermi('cargo:packageType:add')")
    @Log(title = "散货adr包装类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoBulkAdrPackageType cgoBulkAdrPackageType)
    {
        try {
            return toAjax(cgoBulkAdrPackageTypeService.insertCgoBulkAdrPackageType(cgoBulkAdrPackageType));
        } catch (Exception e) {
            logger.error("新增散货adr包装类型时发生错误: ", e);
            return error("新增失败，请联系管理员");
        }
    }

    /**
     * 修改散货adr包装类型
     */
    @ApiOperation("修改散货adr包装类型")
    @PreAuthorize("@ss.hasPermi('cargo:packageType:edit')")
    @Log(title = "散货adr包装类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoBulkAdrPackageType cgoBulkAdrPackageType)
    {
        try {
            return toAjax(cgoBulkAdrPackageTypeService.updateCgoBulkAdrPackageType(cgoBulkAdrPackageType));
        } catch (Exception e) {
            logger.error("修改散货adr包装类型时发生错误: ", e);
            return error("修改失败，请联系管理员");
        }
    }

    /**
     * 删除散货adr包装类型
     */
    @ApiOperation("删除散货adr包装类型")
    @PreAuthorize("@ss.hasPermi('cargo:packageType:remove')")
    @Log(title = "散货adr包装类型", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoBulkAdrPackageTypeService.deleteCgoBulkAdrPackageTypeByIds(ids));
        } catch (Exception e) {
            logger.error("删除散货adr包装类型时发生错误: ", e);
            return error("删除失败，请联系管理员");
        }
    }
}
