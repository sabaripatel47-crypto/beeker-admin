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
import com.ruoyi.cargo.domain.CgoBulkCountryCoefficient;
import com.ruoyi.cargo.service.ICgoBulkCountryCoefficientService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 散货国家成本系数与额外固定金额Controller
 * 
 * @author A1
 * @date 2025-01-27
 */
@Api(tags = "散货国家成本系数管理")
@RestController
@RequestMapping("/cargo/bulkCountryCoefficient")
public class CgoBulkCountryCoefficientController extends BaseController
{
    @Autowired
    private ICgoBulkCountryCoefficientService cgoBulkCountryCoefficientService;

    /**
     * 查询散货国家成本系数与额外固定金额列表
     */
    @ApiOperation("查询散货国家成本系数与额外固定金额列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkCountryCoefficient:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoBulkCountryCoefficient cgoBulkCountryCoefficient)
    {
        try {
            startPage();
            List<CgoBulkCountryCoefficient> list = cgoBulkCountryCoefficientService.selectCgoBulkCountryCoefficientList(cgoBulkCountryCoefficient);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询散货国家成本系数与额外固定金额列表时发生异常:", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 导出散货国家成本系数与额外固定金额列表
     */
    @ApiOperation("导出散货国家成本系数与额外固定金额列表")
    @PreAuthorize("@ss.hasPermi('cargo:bulkCountryCoefficient:export')")
    @Log(title = "散货国家成本系数与额外固定金额", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoBulkCountryCoefficient cgoBulkCountryCoefficient)
    {
        try {
            List<CgoBulkCountryCoefficient> list = cgoBulkCountryCoefficientService.selectCgoBulkCountryCoefficientList(cgoBulkCountryCoefficient);
            ExcelUtil<CgoBulkCountryCoefficient> util = new ExcelUtil<CgoBulkCountryCoefficient>(CgoBulkCountryCoefficient.class);
            util.exportExcel(response, list, "散货国家成本系数与额外固定金额数据");
        } catch (Exception e) {
            logger.error("导出散货国家成本系数与额外固定金额列表时发生异常:", e);
        }
    }

    /**
     * 获取散货国家成本系数与额外固定金额详细信息
     */
    @ApiOperation("获取散货国家成本系数与额外固定金额详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:bulkCountryCoefficient:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoBulkCountryCoefficientService.selectCgoBulkCountryCoefficientById(id));
        } catch (Exception e) {
            logger.error("获取散货国家成本系数与额外固定金额详细信息时发生异常:", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 新增散货国家成本系数与额外固定金额
     */
    @ApiOperation("新增散货国家成本系数与额外固定金额")
    @PreAuthorize("@ss.hasPermi('cargo:bulkCountryCoefficient:add')")
    @Log(title = "散货国家成本系数与额外固定金额", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoBulkCountryCoefficient cgoBulkCountryCoefficient)
    {
        try {
            return toAjax(cgoBulkCountryCoefficientService.insertCgoBulkCountryCoefficient(cgoBulkCountryCoefficient));
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        }
        catch (Exception e) {
            logger.error("新增散货国家成本系数与额外固定金额时发生异常:", e);
            return error("保存失败，请联系管理员");
        }
    }

    /**
     * 修改散货国家成本系数与额外固定金额
     */
    @ApiOperation("修改散货国家成本系数与额外固定金额")
    @PreAuthorize("@ss.hasPermi('cargo:bulkCountryCoefficient:edit')")
    @Log(title = "散货国家成本系数与额外固定金额", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoBulkCountryCoefficient cgoBulkCountryCoefficient)
    {
        try {
            return toAjax(cgoBulkCountryCoefficientService.updateCgoBulkCountryCoefficient(cgoBulkCountryCoefficient));
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        }
        catch (Exception e) {
            logger.error("修改散货国家成本系数与额外固定金额时发生异常:", e);
            return error("更新失败，请联系管理员");
        }
    }

    /**
     * 删除散货国家成本系数与额外固定金额
     */
    @ApiOperation("删除散货国家成本系数与额外固定金额")
    @PreAuthorize("@ss.hasPermi('cargo:bulkCountryCoefficient:remove')")
    @Log(title = "散货国家成本系数与额外固定金额", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoBulkCountryCoefficientService.deleteCgoBulkCountryCoefficientByIds(ids));
        } catch (Exception e) {
            logger.error("删除散货国家成本系数与额外固定金额时发生异常:", e);
            return error("删除失败，请联系管理员");
        }
    }
}