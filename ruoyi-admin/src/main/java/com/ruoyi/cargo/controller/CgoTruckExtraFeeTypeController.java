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
import com.ruoyi.cargo.domain.CgoTruckExtraFeeType;
import com.ruoyi.cargo.service.ICgoTruckExtraFeeTypeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 集卡额外费用类型Controller
 * 
 * @author A1
 * @date 2025-01-24
 */
@Api(tags = "集卡额外费用类型管理")
@RestController
@RequestMapping("/cargo/extraFeeType")
public class CgoTruckExtraFeeTypeController extends BaseController
{
    @Autowired
    private ICgoTruckExtraFeeTypeService cgoTruckExtraFeeTypeService;

    /**
     * 查询集卡额外费用类型列表
     */
    @ApiOperation("查询集卡额外费用类型列表")
    @PreAuthorize("@ss.hasPermi('cargo:truckExtraFeeType:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoTruckExtraFeeType cgoTruckExtraFeeType)
    {
        try {
            startPage();
            List<CgoTruckExtraFeeType> list = cgoTruckExtraFeeTypeService.selectCgoTruckExtraFeeTypeList(cgoTruckExtraFeeType);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询集卡额外费用类型列表失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 导出集卡额外费用类型列表
     */
    @ApiOperation("导出集卡额外费用类型列表")
    @PreAuthorize("@ss.hasPermi('cargo:truckExtraFeeType:export')")
    @Log(title = "集卡额外费用类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoTruckExtraFeeType cgoTruckExtraFeeType)
    {
        try {
            List<CgoTruckExtraFeeType> list = cgoTruckExtraFeeTypeService.selectCgoTruckExtraFeeTypeList(cgoTruckExtraFeeType);
            ExcelUtil<CgoTruckExtraFeeType> util = new ExcelUtil<CgoTruckExtraFeeType>(CgoTruckExtraFeeType.class);
            util.exportExcel(response, list, "集卡额外费用类型数据");
        } catch (Exception e) {
            logger.error("导出集卡额外费用类型列表失败", e);
        }
    }

    /**
     * 获取集卡额外费用类型详细信息
     */
    @ApiOperation("获取集卡额外费用类型详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:truckExtraFeeType:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoTruckExtraFeeTypeService.selectCgoTruckExtraFeeTypeById(id));
        } catch (Exception e) {
            logger.error("获取集卡额外费用类型详情失败", e);
            return error("获取详情失败，请联系管理员");
        }
    }

    /**
     * 新增集卡额外费用类型
     */
    @ApiOperation("新增集卡额外费用类型")
    @PreAuthorize("@ss.hasPermi('cargo:truckExtraFeeType:add')")
    @Log(title = "集卡额外费用类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoTruckExtraFeeType cgoTruckExtraFeeType)
    {
        try {
            return toAjax(cgoTruckExtraFeeTypeService.insertCgoTruckExtraFeeType(cgoTruckExtraFeeType));
        } catch (Exception e) {
            logger.error("新增集卡额外费用类型失败", e);
            return error("新增失败，请联系管理员");
        }
    }

    /**
     * 修改集卡额外费用类型
     */
    @ApiOperation("查询集卡额外费用类型列表")
    @PreAuthorize("@ss.hasPermi('cargo:truckExtraFeeType:edit')")
    @Log(title = "集卡额外费用类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoTruckExtraFeeType cgoTruckExtraFeeType)
    {
        try {
            return toAjax(cgoTruckExtraFeeTypeService.updateCgoTruckExtraFeeType(cgoTruckExtraFeeType));
        } catch (Exception e) {
            logger.error("修改集卡额外费用类型失败", e);
            return error("修改失败，请联系管理员");
        }
    }

    /**
     * 删除集卡额外费用类型
     */
    @ApiOperation("查询集卡额外费用类型列表")
    @PreAuthorize("@ss.hasPermi('cargo:truckExtraFeeType:remove')")
    @Log(title = "集卡额外费用类型", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoTruckExtraFeeTypeService.deleteCgoTruckExtraFeeTypeByIds(ids));
        } catch (Exception e) {
            logger.error("删除集卡额外费用类型失败", e);
            return error("删除失败，请联系管理员");
        }
    }

    /**
     * 获取所有可用的额外费用类型（用于下拉框选择）
     */
    @ApiOperation("获取所有可用的额外费用类型（用于下拉框选择）")
    @PreAuthorize("@ss.hasPermi('cargo:truckExtraFeeType:option')")
    @GetMapping("/options")
    public AjaxResult getOptions()
    {
        try {
            CgoTruckExtraFeeType query = new CgoTruckExtraFeeType();
            List<CgoTruckExtraFeeType> list = cgoTruckExtraFeeTypeService.selectCgoTruckExtraFeeTypeList(query);
            return success(list);
        } catch (Exception e) {
            logger.error("获取所有可用的额外费用类型失败", e);
            return error("查询失败，请联系管理员");
        }
    }
}