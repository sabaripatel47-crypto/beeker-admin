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
import com.ruoyi.cargo.domain.CgoSupplierServiceType;
import com.ruoyi.cargo.service.ICgoSupplierServiceTypeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

/**
 * 供应商服务类型Controller
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
@Api(tags = "供应商服务类型管理")
@RestController
@RequestMapping("/cargo/supplierServiceType")
public class CgoSupplierServiceTypeController extends BaseController
{
    @Autowired
    private ICgoSupplierServiceTypeService cgoSupplierServiceTypeService;

    /**
     * 查询供应商服务类型列表
     */
    @ApiOperation("查询供应商服务类型列表")
    @PreAuthorize("@ss.hasPermi('cargo:supplierServiceType:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoSupplierServiceType cgoSupplierServiceType)
    {
        try {
            startPage();
            List<CgoSupplierServiceType> list = cgoSupplierServiceTypeService.selectCgoSupplierServiceTypeList(cgoSupplierServiceType);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询供应商服务类型列表失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 导出供应商服务类型列表
     */
    @ApiOperation("导出供应商服务类型列表")
    @PreAuthorize("@ss.hasPermi('cargo:supplierServiceType:export')")
    @Log(title = "供应商服务类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoSupplierServiceType cgoSupplierServiceType)
    {
        try {
            List<CgoSupplierServiceType> list = cgoSupplierServiceTypeService.selectCgoSupplierServiceTypeList(cgoSupplierServiceType);
            ExcelUtil<CgoSupplierServiceType> util = new ExcelUtil<CgoSupplierServiceType>(CgoSupplierServiceType.class);
            util.exportExcel(response, list, "供应商服务类型数据");
        } catch (Exception e) {
            logger.error("导出供应商服务类型列表失败", e);
        }
    }

    /**
     * 获取供应商服务类型详细信息
     */
    @ApiOperation("获取供应商服务类型详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:supplierServiceType:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@ApiParam("服务类型ID") @PathVariable("id") Long id)
    {
        try {
            return success(cgoSupplierServiceTypeService.selectCgoSupplierServiceTypeById(id));
        } catch (Exception e) {
            logger.error("获取供应商服务类型详情失败", e);
            return error("获取详情失败，请联系管理员");
        }
    }

    /**
     * 新增供应商服务类型
     */
    @ApiOperation("新增供应商服务类型")
    @PreAuthorize("@ss.hasPermi('cargo:supplierServiceType:add')")
    @Log(title = "供应商服务类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoSupplierServiceType cgoSupplierServiceType)
    {
        try {
            return toAjax(cgoSupplierServiceTypeService.insertCgoSupplierServiceType(cgoSupplierServiceType));
        } catch (Exception e) {
            logger.error("新增供应商服务类型失败", e);
            return error("新增失败，请联系管理员");
        }
    }

    /**
     * 修改供应商服务类型
     */
    @ApiOperation("修改供应商服务类型")
    @PreAuthorize("@ss.hasPermi('cargo:supplierServiceType:edit')")
    @Log(title = "供应商服务类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoSupplierServiceType cgoSupplierServiceType)
    {
        try {
            return toAjax(cgoSupplierServiceTypeService.updateCgoSupplierServiceType(cgoSupplierServiceType));
        } catch (Exception e) {
            logger.error("修改供应商服务类型失败", e);
            return error("修改失败，请联系管理员");
        }
    }

    /**
     * 删除供应商服务类型
     */
    @ApiOperation("删除供应商服务类型")
    @PreAuthorize("@ss.hasPermi('cargo:supplierServiceType:remove')")
    @Log(title = "供应商服务类型", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@ApiParam("服务类型ID数组") @PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoSupplierServiceTypeService.deleteCgoSupplierServiceTypeByIds(ids));
        } catch (Exception e) {
            logger.error("删除供应商服务类型失败", e);
            return error("删除失败，请联系管理员");
        }
    }

}