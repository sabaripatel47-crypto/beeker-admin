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
import com.ruoyi.cargo.domain.CgoBulkLoadingMeter;
import com.ruoyi.cargo.service.ICgoBulkLoadingMeterService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 散货loadingmeter系数对应extra_price_ratio值Controller
 *
 * @author A1
 * @date 2025-01-24
 */
@Api(tags = "散货装载系数管理")
@RestController
@RequestMapping("/cargo/loadingMeter")
public class CgoBulkLoadingMeterController extends BaseController
{
    @Autowired
    private ICgoBulkLoadingMeterService cgoBulkLoadingMeterService;

    /**
     * 查询散货loadingmeter系数对应extra_price_ratio值列表
     */
    @ApiOperation("查询散货loadingmeter系数对应extra_price_ratio值列表")
    @PreAuthorize("@ss.hasPermi('cargo:loadingMeter:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoBulkLoadingMeter cgoBulkLoadingMeter)
    {
        try {
            startPage();
            List<CgoBulkLoadingMeter> list = cgoBulkLoadingMeterService.selectCgoBulkLoadingMeterList(cgoBulkLoadingMeter);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询散货loadingmeter系数对应extra_price_ratio值列表时发生错误: ", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 查询所有有效的loading meter系数
     */
    @ApiOperation("查询所有有效的loading meter系数")
    @PreAuthorize("@ss.hasPermi('cargo:loadingMeter:list')")
    @GetMapping("/listAll")
    public AjaxResult listAll()
    {
        try {
            List<CgoBulkLoadingMeter> list = cgoBulkLoadingMeterService.selectAllValidCgoBulkLoadingMeter();
            return success(list);
        } catch (Exception e) {
            logger.error("查询所有有效的loading meter系数时发生错误: ", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 导出散货loadingmeter系数对应extra_price_ratio值列表
     */
    @ApiOperation("导出散货loadingmeter系数对应extra_price_ratio值列表")
    @PreAuthorize("@ss.hasPermi('cargo:loadingMeter:export')")
    @Log(title = "散货loadingmeter系数对应extra_price_ratio值", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoBulkLoadingMeter cgoBulkLoadingMeter)
    {
        List<CgoBulkLoadingMeter> list = cgoBulkLoadingMeterService.selectCgoBulkLoadingMeterList(cgoBulkLoadingMeter);
        ExcelUtil<CgoBulkLoadingMeter> util = new ExcelUtil<CgoBulkLoadingMeter>(CgoBulkLoadingMeter.class);
        util.exportExcel(response, list, "散货loadingmeter系数对应extra_price_ratio值数据");
    }

    /**
     * 获取散货loadingmeter系数对应extra_price_ratio值详细信息
     */
    @ApiOperation("获取散货loadingmeter系数对应extra_price_ratio值详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:loadingMeter:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoBulkLoadingMeterService.selectCgoBulkLoadingMeterById(id));
        } catch (Exception e) {
            logger.error("获取散货loadingmeter系数对应extra_price_ratio值详细信息时发生错误: ", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 新增散货loadingmeter系数对应extra_price_ratio值
     */
    @ApiOperation("新增散货loadingmeter系数对应extra_price_ratio值")
    @PreAuthorize("@ss.hasPermi('cargo:loadingMeter:add')")
    @Log(title = "散货loadingmeter系数对应extra_price_ratio值", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoBulkLoadingMeter cgoBulkLoadingMeter)
    {
        try {
            return toAjax(cgoBulkLoadingMeterService.insertCgoBulkLoadingMeter(cgoBulkLoadingMeter));
        } catch (IllegalArgumentException e){
            return error(e.getMessage());
        }catch (Exception e) {
            logger.error("新增散货loadingmeter系数对应extra_price_ratio值时发生错误: ", e);
            return error("新增失败，请联系管理员");
        }
    }

    /**
     * 修改散货loadingmeter系数对应extra_price_ratio值
     */
    @ApiOperation("修改散货loadingmeter系数对应extra_price_ratio值")
    @PreAuthorize("@ss.hasPermi('cargo:loadingMeter:edit')")
    @Log(title = "散货loadingmeter系数对应extra_price_ratio值", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoBulkLoadingMeter cgoBulkLoadingMeter)
    {
        try {
            return toAjax(cgoBulkLoadingMeterService.updateCgoBulkLoadingMeter(cgoBulkLoadingMeter));
        } catch (IllegalArgumentException e){
            return error(e.getMessage());
        }catch (Exception e) {
            logger.error("修改散货loadingmeter系数对应extra_price_ratio值时发生错误: ", e);
            return error("修改失败，请联系管理员");
        }
    }

    /**
     * 删除散货loadingmeter系数对应extra_price_ratio值
     */
    @ApiOperation("删除散货loadingmeter系数对应extra_price_ratio值")
    @PreAuthorize("@ss.hasPermi('cargo:loadingMeter:remove')")
    @Log(title = "散货loadingmeter系数对应extra_price_ratio值", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoBulkLoadingMeterService.deleteCgoBulkLoadingMeterByIds(ids));
        } catch (Exception e) {
            logger.error("删除散货loadingmeter系数对应extra_price_ratio值时发生错误: ", e);
            return error("删除失败，请联系管理员");
        }
    }
}
