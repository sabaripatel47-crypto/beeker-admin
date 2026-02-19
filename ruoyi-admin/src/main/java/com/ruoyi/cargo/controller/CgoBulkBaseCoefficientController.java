package com.ruoyi.cargo.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.cargo.domain.CgoBulkBaseCoefficient;
import com.ruoyi.cargo.service.ICgoBulkBaseCoefficientService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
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

/**
 * 散货基础价格系数Controller
 * 
 * @author A1
 * @date 2025-01-24
 */
@Api(tags = "散货基础价格系数管理")
@RestController
@RequestMapping("/cargo/bulkBaseCoefficient")
public class CgoBulkBaseCoefficientController extends BaseController
{
    @Autowired
    private ICgoBulkBaseCoefficientService cgoBulkBaseCoefficientService;

    /**
     * 查询散货基础价格系数列表
     */
    @ApiOperation("查询散货基础价格系数列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkBaseCoefficient:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoBulkBaseCoefficient cgoBulkBaseCoefficient)
    {
        try {
            startPage();
            List<CgoBulkBaseCoefficient> list = cgoBulkBaseCoefficientService.selectCgoBulkBaseCoefficientList(cgoBulkBaseCoefficient);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询散货基础价格系数列表时发生异常:", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 导出散货基础价格系数列表
     */
    @ApiOperation("导出散货基础价格系数列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkBaseCoefficient:export')")
    @Log(title = "散货基础价格系数", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoBulkBaseCoefficient cgoBulkBaseCoefficient)
    {
        try {
            List<CgoBulkBaseCoefficient> list = cgoBulkBaseCoefficientService.selectCgoBulkBaseCoefficientList(cgoBulkBaseCoefficient);
            ExcelUtil<CgoBulkBaseCoefficient> util = new ExcelUtil<CgoBulkBaseCoefficient>(CgoBulkBaseCoefficient.class);
            util.exportExcel(response, list, "散货基础价格系数数据");
        } catch (Exception e) {
            logger.error("导出散货基础价格系数列表时发生异常:", e);
        }
    }

    /**
     * 获取散货基础价格系数详细信息
     */
    @ApiOperation("获取散货基础价格系数详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:bulkBaseCoefficient:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoBulkBaseCoefficientService.selectCgoBulkBaseCoefficientById(id));
        } catch (Exception e) {
            logger.error("获取散货基础价格系数详细信息时发生异常:", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 获取第一个有效的散货基础价格系数
     */
    @ApiOperation("获取第一个有效的散货基础价格系数")
    @PreAuthorize("@ss.hasPermi('cargo:bulkBaseCoefficient:query')")
    @GetMapping("/first")
    public AjaxResult getFirstValid()
    {
        try {
            return success(cgoBulkBaseCoefficientService.selectFirstValidCgoBulkBaseCoefficient());
        } catch (Exception e) {
            logger.error("获取第一个有效的散货基础价格系数时发生异常:", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 新增散货基础价格系数
     */
    @ApiOperation("新增散货基础价格系数")
    @PreAuthorize("@ss.hasPermi('cargo:bulkBaseCoefficient:add')")
    @Log(title = "散货基础价格系数", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoBulkBaseCoefficient cgoBulkBaseCoefficient)
    {
        try {
            return toAjax(cgoBulkBaseCoefficientService.insertCgoBulkBaseCoefficient(cgoBulkBaseCoefficient));
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        }
        catch (Exception e) {
            logger.error("新增散货基础价格系数时发生异常:", e);
            return error("保存失败，请联系管理员");
        }
    }

    /**
     * 修改散货基础价格系数
     */
    @ApiOperation("修改散货基础价格系数")
    @PreAuthorize("@ss.hasPermi('cargo:bulkBaseCoefficient:edit')")
    @Log(title = "散货基础价格系数", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoBulkBaseCoefficient cgoBulkBaseCoefficient)
    {
        try {
            return toAjax(cgoBulkBaseCoefficientService.updateCgoBulkBaseCoefficient(cgoBulkBaseCoefficient));
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        }
        catch (Exception e) {
            logger.error("修改散货基础价格系数时发生异常:", e);
            return error("更新失败，请联系管理员");
        }
    }

    /**
     * 删除散货基础价格系数
     */
    @ApiOperation("删除散货基础价格系数")
    @PreAuthorize("@ss.hasPermi('cargo:bulkBaseCoefficient:remove')")
    @Log(title = "散货基础价格系数", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoBulkBaseCoefficientService.deleteCgoBulkBaseCoefficientByIds(ids));
        } catch (Exception e) {
            logger.error("删除散货基础价格系数时发生异常:", e);
            return error("删除失败，请联系管理员");
        }
    }
}