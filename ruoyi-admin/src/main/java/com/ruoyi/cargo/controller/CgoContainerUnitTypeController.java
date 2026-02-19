package com.ruoyi.cargo.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.cargo.domain.CgoContainerUnitType;
import com.ruoyi.cargo.service.ICgoContainerUnitTypeService;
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
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;

/**
 * 装运单元类型Controller
 * 
 * @author A1
 * @date 2025-09-18
 */
@Api(tags = "装运单元类型管理")
@RestController
@RequestMapping("/info/containerInfo")
public class CgoContainerUnitTypeController extends BaseController
{
    @Autowired
    private ICgoContainerUnitTypeService cgoContainerUnitTypeService;

    /**
     * 查询装运单元类型列表
     */
    @ApiOperation("查询装运单元类型列表")
    @PreAuthorize("@ss.hasPermi('info:containerInfo:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoContainerUnitType cgoContainerUnitType)
    {
        try {
            startPage();
            List<CgoContainerUnitType> list = cgoContainerUnitTypeService.selectCgoContainerUnitTypeList(cgoContainerUnitType);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询装运单元类型列表失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");

            return tableDataInfo;
        }
    }

    /**
     * 导出装运单元类型列表
     */
    @ApiOperation("导出装运单元类型列表")
    @PreAuthorize("@ss.hasPermi('info:containerInfo:export')")
    @Log(title = "装运单元类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoContainerUnitType cgoContainerUnitType)
    {
        try {
            List<CgoContainerUnitType> list = cgoContainerUnitTypeService.selectCgoContainerUnitTypeList(cgoContainerUnitType);
            ExcelUtil<CgoContainerUnitType> util = new ExcelUtil<CgoContainerUnitType>(CgoContainerUnitType.class);
            util.exportExcel(response, list, "装运单元类型数据");
        } catch (Exception e) {
            logger.error("导出装运单元类型列表失败", e);
        }
    }

    /**
     * 获取装运单元类型详细信息
     */
    @ApiOperation("获取装运单元类型详细信息")
    @PreAuthorize("@ss.hasPermi('info:containerInfo:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoContainerUnitTypeService.selectCgoContainerUnitTypeById(id));
        } catch (Exception e) {
            logger.error("获取装运单元类型详情失败", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 新增装运单元类型
     */
    @ApiOperation("新增装运单元类型")
    @PreAuthorize("@ss.hasPermi('info:containerInfo:add')")
    @Log(title = "装运单元类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoContainerUnitType cgoContainerUnitType)
    {
        try {
            return toAjax(cgoContainerUnitTypeService.insertCgoContainerUnitType(cgoContainerUnitType));
        } catch (Exception e) {
            logger.error("新增装运单元类型失败", e);
            return error("保存失败，请联系管理员");
        }
    }

    /**
     * 修改装运单元类型
     */
    @ApiOperation("修改装运单元类型")
    @PreAuthorize("@ss.hasPermi('info:containerInfo:edit')")
    @Log(title = "装运单元类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoContainerUnitType cgoContainerUnitType)
    {
        try {
            return toAjax(cgoContainerUnitTypeService.updateCgoContainerUnitType(cgoContainerUnitType));
        } catch (Exception e) {
            logger.error("修改装运单元类型失败", e);
            return error("更新失败，请联系管理员");
        }
    }

    /**
     * 删除装运单元类型
     */
    @ApiOperation("删除装运单元类型")
    @PreAuthorize("@ss.hasPermi('info:containerInfo:remove')")
    @Log(title = "装运单元类型", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoContainerUnitTypeService.deleteCgoContainerUnitTypeByIds(ids));
        } catch (Exception e) {
            logger.error("删除装运单元类型失败", e);
            return error("删除失败，请联系管理员");
        }
    }
}