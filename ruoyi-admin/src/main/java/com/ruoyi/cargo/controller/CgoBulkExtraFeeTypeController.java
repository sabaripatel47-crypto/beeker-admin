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
import com.ruoyi.cargo.domain.CgoBulkExtraFeeType;
import com.ruoyi.cargo.service.ICgoBulkExtraFeeTypeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 散货额外费用类型Controller
 * 
 * @author A1
 * @date 2025-01-24
 */
@Api(tags = "散货额外费用类型管理")
@RestController
@RequestMapping("/cargo/bulkExtraFeeType")
public class CgoBulkExtraFeeTypeController extends BaseController
{
    @Autowired
    private ICgoBulkExtraFeeTypeService cgoBulkExtraFeeTypeService;

    /**
     * 查询散货额外费用类型列表
     */
    @ApiOperation("查询散货额外费用类型列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkExtraFeeType:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoBulkExtraFeeType cgoBulkExtraFeeType)
    {
        try {
            startPage();
            List<CgoBulkExtraFeeType> list = cgoBulkExtraFeeTypeService.selectCgoBulkExtraFeeTypeList(cgoBulkExtraFeeType);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询散货额外费用类型列表时发生异常:", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 导出散货额外费用类型列表
     */
    @ApiOperation("导出散货额外费用类型列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkExtraFeeType:export')")
    @Log(title = "散货额外费用类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoBulkExtraFeeType cgoBulkExtraFeeType)
    {
        try {
            List<CgoBulkExtraFeeType> list = cgoBulkExtraFeeTypeService.selectCgoBulkExtraFeeTypeList(cgoBulkExtraFeeType);
            ExcelUtil<CgoBulkExtraFeeType> util = new ExcelUtil<CgoBulkExtraFeeType>(CgoBulkExtraFeeType.class);
            util.exportExcel(response, list, "散货额外费用类型数据");
        } catch (Exception e) {
            logger.error("导出散货额外费用类型列表时发生异常:", e);
        }
    }

    /**
     * 获取散货额外费用类型详细信息
     */
    @ApiOperation("获取散货额外费用类型详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:bulkExtraFeeType:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoBulkExtraFeeTypeService.selectCgoBulkExtraFeeTypeById(id));
        } catch (Exception e) {
            logger.error("获取散货额外费用类型详细信息时发生异常:", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 新增散货额外费用类型
     */
    @ApiOperation("新增散货额外费用类型")
    @PreAuthorize("@ss.hasPermi('cargo:bulkExtraFeeType:add')")
    @Log(title = "散货额外费用类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoBulkExtraFeeType cgoBulkExtraFeeType)
    {
        try {
            return toAjax(cgoBulkExtraFeeTypeService.insertCgoBulkExtraFeeType(cgoBulkExtraFeeType));
        } catch (Exception e) {
            logger.error("新增散货额外费用类型时发生异常:", e);
            return error("保存失败，请联系管理员");
        }
    }

    /**
     * 修改散货额外费用类型
     */
    @ApiOperation("修改散货额外费用类型")
    @PreAuthorize("@ss.hasPermi('cargo:bulkExtraFeeType:edit')")
    @Log(title = "散货额外费用类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoBulkExtraFeeType cgoBulkExtraFeeType)
    {
        try {
            return toAjax(cgoBulkExtraFeeTypeService.updateCgoBulkExtraFeeType(cgoBulkExtraFeeType));
        } catch (Exception e) {
            logger.error("修改散货额外费用类型时发生异常:", e);
            return error("更新失败，请联系管理员");
        }
    }

    /**
     * 删除散货额外费用类型
     */
    @ApiOperation("删除散货额外费用类型")
    @PreAuthorize("@ss.hasPermi('cargo:bulkExtraFeeType:remove')")
    @Log(title = "散货额外费用类型", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoBulkExtraFeeTypeService.deleteCgoBulkExtraFeeTypeByIds(ids));
        } catch (Exception e) {
            logger.error("删除散货额外费用类型时发生异常:", e);
            return error("删除失败，请联系管理员");
        }
    }
}