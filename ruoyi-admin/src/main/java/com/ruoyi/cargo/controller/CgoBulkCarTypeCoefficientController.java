package com.ruoyi.cargo.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.cargo.domain.CgoBulkCarTypeCoefficient;
import com.ruoyi.cargo.service.ICgoBulkCarTypeCoefficientService;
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
 * 散货直送车型系数Controller
 * 
 * @author A1
 * @date 2025-01-24
 */
@Api(tags = "散货直送车型系数管理")
@RestController
@RequestMapping("/cargo/bulkCarTypeCoefficient")
public class CgoBulkCarTypeCoefficientController extends BaseController
{
    @Autowired
    private ICgoBulkCarTypeCoefficientService cgoBulkCarTypeCoefficientService;

    /**
     * 查询散货直送车型系数列表
     */
    @ApiOperation("查询散货直送车型系数列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkCarTypeCoefficient:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoBulkCarTypeCoefficient cgoBulkCarTypeCoefficient)
    {
        try {
            startPage();
            List<CgoBulkCarTypeCoefficient> list = cgoBulkCarTypeCoefficientService.selectCgoBulkCarTypeCoefficientList(cgoBulkCarTypeCoefficient);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询散货直送车型系数列表时发生异常:", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 导出散货直送车型系数列表
     */
    @ApiOperation("导出散货直送车型系数列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkCarTypeCoefficient:export')")
    @Log(title = "散货直送车型系数", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoBulkCarTypeCoefficient cgoBulkCarTypeCoefficient)
    {
        try {
            List<CgoBulkCarTypeCoefficient> list = cgoBulkCarTypeCoefficientService.selectCgoBulkCarTypeCoefficientList(cgoBulkCarTypeCoefficient);
            ExcelUtil<CgoBulkCarTypeCoefficient> util = new ExcelUtil<CgoBulkCarTypeCoefficient>(CgoBulkCarTypeCoefficient.class);
            util.exportExcel(response, list, "散货直送车型系数数据");
        } catch (Exception e) {
            logger.error("导出散货直送车型系数列表时发生异常:", e);
        }
    }

    /**
     * 获取散货直送车型系数详细信息
     */
    @ApiOperation("获取散货直送车型系数详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:bulkCarTypeCoefficient:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoBulkCarTypeCoefficientService.selectCgoBulkCarTypeCoefficientById(id));
        } catch (Exception e) {
            logger.error("获取散货直送车型系数详细信息时发生异常:", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 新增散货直送车型系数
     */
    @ApiOperation("新增散货直送车型系数")
    @PreAuthorize("@ss.hasPermi('cargo:bulkCarTypeCoefficient:add')")
    @Log(title = "散货直送车型系数", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoBulkCarTypeCoefficient cgoBulkCarTypeCoefficient)
    {
        try {
            return toAjax(cgoBulkCarTypeCoefficientService.insertCgoBulkCarTypeCoefficient(cgoBulkCarTypeCoefficient));
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        }
        catch (Exception e) {
            logger.error("新增散货直送车型系数时发生异常:", e);
            return error("保存失败，请联系管理员");
        }
    }

    /**
     * 修改散货直送车型系数
     */
    @ApiOperation("修改散货直送车型系数")
    @PreAuthorize("@ss.hasPermi('cargo:bulkCarTypeCoefficient:edit')")
    @Log(title = "散货直送车型系数", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoBulkCarTypeCoefficient cgoBulkCarTypeCoefficient)
    {
        try {
            return toAjax(cgoBulkCarTypeCoefficientService.updateCgoBulkCarTypeCoefficient(cgoBulkCarTypeCoefficient));
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        }
        catch (Exception e) {
            logger.error("修改散货直送车型系数时发生异常:", e);
            return error("更新失败，请联系管理员");
        }
    }

    /**
     * 删除散货直送车型系数
     */
    @ApiOperation("删除散货直送车型系数")
    @PreAuthorize("@ss.hasPermi('cargo:bulkCarTypeCoefficient:remove')")
    @Log(title = "散货直送车型系数", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoBulkCarTypeCoefficientService.deleteCgoBulkCarTypeCoefficientByIds(ids));
        } catch (Exception e) {
            logger.error("删除散货直送车型系数时发生异常:", e);
            return error("删除失败，请联系管理员");
        }
    }
}

