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
import com.ruoyi.cargo.domain.CgoRequirementsType;
import com.ruoyi.cargo.service.ICgoRequirementsTypeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 订单额外需求类型Controller
 * 
 * @author A1
 * @date 2025-01-24
 */
@Api(tags = "订单额外需求类型管理")
@RestController
@RequestMapping("/cargo/requirementsType")
public class CgoRequirementsTypeController extends BaseController
{
    @Autowired
    private ICgoRequirementsTypeService cgoRequirementsTypeService;

    /**
     * 查询订单额外需求类型列表
     */
    @ApiOperation("查询订单额外需求类型列表")
    @PreAuthorize("@ss.hasPermi('cargo:requirementsType:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoRequirementsType cgoRequirementsType)
    {
        try {
            startPage();
            List<CgoRequirementsType> list = cgoRequirementsTypeService.selectCgoRequirementsTypeList(cgoRequirementsType);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询订单额外需求类型列表失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 导出订单额外需求类型列表
     */
    @ApiOperation("导出订单额外需求类型列表")
    @PreAuthorize("@ss.hasPermi('cargo:requirementsType:export')")
    @Log(title = "订单额外需求类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoRequirementsType cgoRequirementsType)
    {
        try {
            List<CgoRequirementsType> list = cgoRequirementsTypeService.selectCgoRequirementsTypeList(cgoRequirementsType);
            ExcelUtil<CgoRequirementsType> util = new ExcelUtil<CgoRequirementsType>(CgoRequirementsType.class);
            util.exportExcel(response, list, "订单额外需求类型数据");
        } catch (Exception e) {
            logger.error("导出订单额外需求类型列表失败", e);
        }
    }

    /**
     * 获取订单额外需求类型详细信息
     */
    @ApiOperation("获取订单额外需求类型详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:requirementsType:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoRequirementsTypeService.selectCgoRequirementsTypeById(id));
        } catch (Exception e) {
            logger.error("获取订单额外需求类型详情失败", e);
            return error("获取详情失败，请联系管理员");
        }
    }

    /**
     * 新增订单额外需求类型
     */
    @ApiOperation("新增订单额外需求类型")
    @PreAuthorize("@ss.hasPermi('cargo:requirementsType:add')")
    @Log(title = "订单额外需求类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoRequirementsType cgoRequirementsType)
    {
        try {
            return toAjax(cgoRequirementsTypeService.insertCgoRequirementsType(cgoRequirementsType));
        } catch (Exception e) {
            logger.error("新增订单额外需求类型失败", e);
            return error("新增失败，请联系管理员");
        }
    }

    /**
     * 修改订单额外需求类型
     */
    @ApiOperation("修改订单额外需求类型")
    @PreAuthorize("@ss.hasPermi('cargo:requirementsType:edit')")
    @Log(title = "订单额外需求类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoRequirementsType cgoRequirementsType)
    {
        try {
            return toAjax(cgoRequirementsTypeService.updateCgoRequirementsType(cgoRequirementsType));
        } catch (Exception e) {
            logger.error("修改订单额外需求类型失败", e);
            return error("修改失败，请联系管理员");
        }
    }

    /**
     * 删除订单额外需求类型
     */
    @ApiOperation("删除订单额外需求类型")
    @PreAuthorize("@ss.hasPermi('cargo:requirementsType:remove')")
    @Log(title = "订单额外需求类型", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoRequirementsTypeService.deleteCgoRequirementsTypeByIds(ids));
        } catch (Exception e) {
            logger.error("删除订单额外需求类型失败", e);
            return error("删除失败，请联系管理员");
        }
    }

    /**
     * 获取所有可用的额外需求类型（用于下拉框选择）
     */
    @ApiOperation("获取所有可用的额外需求类型（用于下拉框选择）")
    @GetMapping("/options")
    public AjaxResult getOptions()
    {
        try {
            CgoRequirementsType query = new CgoRequirementsType();
            query.setIsDeleted(0);
            List<CgoRequirementsType> list = cgoRequirementsTypeService.selectCgoRequirementsTypeList(query);
            return success(list);
        } catch (Exception e) {
            logger.error("获取所有可用的额外需求类型失败", e);
            return error("查询失败，请联系管理员");
        }
    }
}