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
import com.ruoyi.cargo.domain.CgoSupplierServiceArea;
import com.ruoyi.cargo.service.ICgoSupplierServiceAreaService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

/**
 * 供应商服务地区Controller
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
@Api(tags = "供应商服务地区管理")
@RestController
@RequestMapping("/cargo/supplierServiceArea")
public class CgoSupplierServiceAreaController extends BaseController
{
    @Autowired
    private ICgoSupplierServiceAreaService cgoSupplierServiceAreaService;

    /**
     * 查询供应商服务地区列表
     */
    @ApiOperation("查询供应商服务地区列表")
    @PreAuthorize("@ss.hasPermi('cargo:supplierServiceArea:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoSupplierServiceArea cgoSupplierServiceArea)
    {
        try {
            startPage();
            List<CgoSupplierServiceArea> list = cgoSupplierServiceAreaService.selectCgoSupplierServiceAreaList(cgoSupplierServiceArea);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询供应商服务地区列表失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 导出供应商服务地区列表
     */
    @ApiOperation("导出供应商服务地区列表")
    @PreAuthorize("@ss.hasPermi('cargo:supplierServiceArea:export')")
    @Log(title = "供应商服务地区", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoSupplierServiceArea cgoSupplierServiceArea)
    {
        try {
            List<CgoSupplierServiceArea> list = cgoSupplierServiceAreaService.selectCgoSupplierServiceAreaList(cgoSupplierServiceArea);
            ExcelUtil<CgoSupplierServiceArea> util = new ExcelUtil<CgoSupplierServiceArea>(CgoSupplierServiceArea.class);
            util.exportExcel(response, list, "供应商服务地区数据");
        } catch (Exception e) {
            logger.error("导出供应商服务地区列表失败", e);
        }
    }

    /**
     * 获取供应商服务地区详细信息
     */
    @ApiOperation("获取供应商服务地区详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:supplierServiceArea:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@ApiParam("服务地区ID") @PathVariable("id") Long id)
    {
        try {
            return success(cgoSupplierServiceAreaService.selectCgoSupplierServiceAreaById(id));
        } catch (Exception e) {
            logger.error("获取供应商服务地区详情失败", e);
            return error("获取详情失败，请联系管理员");
        }
    }

    /**
     * 新增供应商服务地区
     */
    @ApiOperation("新增供应商服务地区")
    @PreAuthorize("@ss.hasPermi('cargo:supplierServiceArea:add')")
    @Log(title = "供应商服务地区", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoSupplierServiceArea cgoSupplierServiceArea)
    {
        try {
            return toAjax(cgoSupplierServiceAreaService.insertCgoSupplierServiceArea(cgoSupplierServiceArea));
        } catch (Exception e) {
            logger.error("新增供应商服务地区失败", e);
            return error("新增失败，请联系管理员");
        }
    }

    /**
     * 修改供应商服务地区
     */
    @ApiOperation("修改供应商服务地区")
    @PreAuthorize("@ss.hasPermi('cargo:supplierServiceArea:edit')")
    @Log(title = "供应商服务地区", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoSupplierServiceArea cgoSupplierServiceArea)
    {
        try {
            return toAjax(cgoSupplierServiceAreaService.updateCgoSupplierServiceArea(cgoSupplierServiceArea));
        } catch (Exception e) {
            logger.error("修改供应商服务地区失败", e);
            return error("修改失败，请联系管理员");
        }
    }

    /**
     * 删除供应商服务地区
     */
    @ApiOperation("删除供应商服务地区")
    @PreAuthorize("@ss.hasPermi('cargo:supplierServiceArea:remove')")
    @Log(title = "供应商服务地区", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@ApiParam("服务地区ID数组") @PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoSupplierServiceAreaService.deleteCgoSupplierServiceAreaByIds(ids));
        } catch (Exception e) {
            logger.error("删除供应商服务地区失败", e);
            return error("删除失败，请联系管理员");
        }
    }

    /**
     * 根据地区名称模糊匹配服务地区
     */
    @ApiOperation("根据地区名称模糊匹配服务地区")
    @PreAuthorize("@ss.hasPermi('cargo:supplierServiceArea:list')")
    @GetMapping("/searchByArea")
    public AjaxResult searchByArea(@ApiParam("地区名称") String areaName)
    {
        try {
            if (areaName == null || areaName.trim().isEmpty()) {
                return error("地区名称不能为空");
            }
            
            // 创建查询对象，设置serviceArea字段进行模糊匹配
            CgoSupplierServiceArea queryParam = new CgoSupplierServiceArea();
            queryParam.setServiceArea(areaName.trim());
            queryParam.setIsDeleted(0); // 只查询未删除的记录
            
            List<CgoSupplierServiceArea> list = cgoSupplierServiceAreaService.selectCgoSupplierServiceAreaList(queryParam);
            return success(list);
        } catch (Exception e) {
            logger.error("根据地区名称模糊匹配服务地区失败", e);
            return error("搜索失败，请联系管理员");
        }
    }
}