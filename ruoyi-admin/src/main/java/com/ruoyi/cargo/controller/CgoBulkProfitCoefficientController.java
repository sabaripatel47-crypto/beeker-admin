package com.ruoyi.cargo.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.cargo.domain.CgoBulkProfitCoefficient;
import com.ruoyi.cargo.service.ICgoBulkProfitCoefficientService;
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
 * 散货直送路程区间与利润系数关系Controller
 * 
 * @author A1
 * @date 2025-01-24
 */
@Api(tags = "散货直送路程区间与利润系数关系管理")
@RestController
@RequestMapping("/cargo/bulkProfitCoefficient")
public class CgoBulkProfitCoefficientController extends BaseController
{
    @Autowired
    private ICgoBulkProfitCoefficientService cgoBulkProfitCoefficientService;

    /**
     * 查询散货直送路程区间与利润系数关系列表
     */
    @ApiOperation("查询散货直送路程区间与利润系数关系列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkProfitCoefficient:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoBulkProfitCoefficient cgoBulkProfitCoefficient)
    {
        try {
            startPage();
            List<CgoBulkProfitCoefficient> list = cgoBulkProfitCoefficientService.selectCgoBulkProfitCoefficientList(cgoBulkProfitCoefficient);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询散货直送路程区间与利润系数关系列表时发生异常:", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 导出散货直送路程区间与利润系数关系列表
     */
    @ApiOperation("导出散货直送路程区间与利润系数关系列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkProfitCoefficient:export')")
    @Log(title = "散货直送路程区间与利润系数关系", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoBulkProfitCoefficient cgoBulkProfitCoefficient)
    {
        try {
            List<CgoBulkProfitCoefficient> list = cgoBulkProfitCoefficientService.selectCgoBulkProfitCoefficientList(cgoBulkProfitCoefficient);
            ExcelUtil<CgoBulkProfitCoefficient> util = new ExcelUtil<CgoBulkProfitCoefficient>(CgoBulkProfitCoefficient.class);
            util.exportExcel(response, list, "散货直送路程区间与利润系数关系数据");
        } catch (Exception e) {
            logger.error("导出散货直送路程区间与利润系数关系列表时发生异常:", e);
        }
    }

    /**
     * 获取散货直送路程区间与利润系数关系详细信息
     */
    @ApiOperation("获取散货直送路程区间与利润系数关系详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:bulkProfitCoefficient:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoBulkProfitCoefficientService.selectCgoBulkProfitCoefficientById(id));
        } catch (Exception e) {
            logger.error("获取散货直送路程区间与利润系数关系详细信息时发生异常:", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 新增散货直送路程区间与利润系数关系
     */
    @ApiOperation("新增散货直送路程区间与利润系数关系")
    @PreAuthorize("@ss.hasPermi('cargo:bulkProfitCoefficient:add')")
    @Log(title = "散货直送路程区间与利润系数关系", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoBulkProfitCoefficient cgoBulkProfitCoefficient)
    {
        try {
            return toAjax(cgoBulkProfitCoefficientService.insertCgoBulkProfitCoefficient(cgoBulkProfitCoefficient));
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        }
        catch (Exception e) {
            logger.error("新增散货直送路程区间与利润系数关系时发生异常:", e);
            return error("保存失败，请联系管理员");
        }
    }

    /**
     * 修改散货直送路程区间与利润系数关系
     */
    @ApiOperation("修改散货直送路程区间与利润系数关系")
    @PreAuthorize("@ss.hasPermi('cargo:bulkProfitCoefficient:edit')")
    @Log(title = "散货直送路程区间与利润系数关系", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoBulkProfitCoefficient cgoBulkProfitCoefficient)
    {
        try {
            return toAjax(cgoBulkProfitCoefficientService.updateCgoBulkProfitCoefficient(cgoBulkProfitCoefficient));
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        }
        catch (Exception e) {
            logger.error("修改散货直送路程区间与利润系数关系时发生异常:", e);
            return error("更新失败，请联系管理员");
        }
    }

    /**
     * 删除散货直送路程区间与利润系数关系
     */
    @ApiOperation("删除散货直送路程区间与利润系数关系")
    @PreAuthorize("@ss.hasPermi('cargo:bulkProfitCoefficient:remove')")
    @Log(title = "散货直送路程区间与利润系数关系", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoBulkProfitCoefficientService.deleteCgoBulkProfitCoefficientByIds(ids));
        } catch (Exception e) {
            logger.error("删除散货直送路程区间与利润系数关系时发生异常:", e);
            return error("删除失败，请联系管理员");
        }
    }
}

