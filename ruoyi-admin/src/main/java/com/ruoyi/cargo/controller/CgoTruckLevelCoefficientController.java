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
import com.ruoyi.cargo.domain.CgoTruckLevelCoefficient;
import com.ruoyi.cargo.service.ICgoTruckLevelCoefficientService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 客户级别与利润系数Controller
 * 
 * @author A1
 * @date 2025-09-20
 */
@Api(tags = "客户级别与利润系数管理")
@RestController
@RequestMapping("/coefficient/levelCoefficient")
public class CgoTruckLevelCoefficientController extends BaseController
{
    @Autowired
    private ICgoTruckLevelCoefficientService cgoTruckLevelCoefficientService;

    /**
     * 查询客户级别与利润系数列表
     */
    @ApiOperation("查询客户级别与利润系数列表")
    @PreAuthorize("@ss.hasPermi('coefficient:levelCoefficient:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoTruckLevelCoefficient cgoTruckLevelCoefficient)
    {
        try {
            startPage();
            List<CgoTruckLevelCoefficient> list = cgoTruckLevelCoefficientService.selectCgoTruckLevelCoefficientList(cgoTruckLevelCoefficient);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询客户级别与利润系数列表失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 导出客户级别与利润系数列表
     */
    @ApiOperation("导出客户级别与利润系数列表")
    @PreAuthorize("@ss.hasPermi('coefficient:levelCoefficient:export')")
    @Log(title = "客户级别与利润系数", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoTruckLevelCoefficient cgoTruckLevelCoefficient)
    {
        try {
            List<CgoTruckLevelCoefficient> list = cgoTruckLevelCoefficientService.selectCgoTruckLevelCoefficientList(cgoTruckLevelCoefficient);
            ExcelUtil<CgoTruckLevelCoefficient> util = new ExcelUtil<CgoTruckLevelCoefficient>(CgoTruckLevelCoefficient.class);
            util.exportExcel(response, list, "客户级别与利润系数数据");
        } catch (Exception e) {
            logger.error("导出客户级别与利润系数列表失败", e);
        }
    }

    /**
     * 获取客户级别与利润系数详细信息
     */
    @ApiOperation("获取客户级别与利润系数详细信息")
    @PreAuthorize("@ss.hasPermi('coefficient:levelCoefficient:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoTruckLevelCoefficientService.selectCgoTruckLevelCoefficientById(id));
        } catch (Exception e) {
            logger.error("获取客户级别与利润系数详情失败", e);
            return error("获取详情失败，请联系管理员");
        }
    }

    /**
     * 新增客户级别与利润系数
     */
    @ApiOperation("新增客户级别与利润系数")
    @PreAuthorize("@ss.hasPermi('coefficient:levelCoefficient:add')")
    @Log(title = "客户级别与利润系数", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoTruckLevelCoefficient cgoTruckLevelCoefficient)
    {
        try {
            return toAjax(cgoTruckLevelCoefficientService.insertCgoTruckLevelCoefficient(cgoTruckLevelCoefficient));
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        } catch (Exception e) {
            logger.error("新增客户级别与利润系数失败", e);
            return error("新增失败，请联系管理员");
        }
    }

    /**
     * 修改客户级别与利润系数
     */
    @ApiOperation("修改客户级别与利润系数")
    @PreAuthorize("@ss.hasPermi('coefficient:levelCoefficient:edit')")
    @Log(title = "客户级别与利润系数", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoTruckLevelCoefficient cgoTruckLevelCoefficient)
    {
        try {
            return toAjax(cgoTruckLevelCoefficientService.updateCgoTruckLevelCoefficient(cgoTruckLevelCoefficient));
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        } catch (Exception e) {
            logger.error("修改客户级别与利润系数失败", e);
            return error("修改失败，请联系管理员");
        }
    }

    /**
     * 删除客户级别与利润系数
     */
    @ApiOperation("删除客户级别与利润系数")
    @PreAuthorize("@ss.hasPermi('coefficient:levelCoefficient:remove')")
    @Log(title = "客户级别与利润系数", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoTruckLevelCoefficientService.deleteCgoTruckLevelCoefficientByIds(ids));
        } catch (Exception e) {
            logger.error("删除客户级别与利润系数失败", e);
            return error("删除失败，请联系管理员");
        }
    }
}