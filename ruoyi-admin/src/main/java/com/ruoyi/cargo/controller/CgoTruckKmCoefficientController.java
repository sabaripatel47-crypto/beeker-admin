package com.ruoyi.cargo.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.cargo.domain.CgoTruckKmCoefficient;
import com.ruoyi.cargo.service.ICgoTruckKmCoefficientService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 公里系数规则Controller
 * 
 * @author A1
 * @date 2025-09-20
 */
@Api(tags = "公里系数规则管理")
@RestController
@RequestMapping("/coefficient/kmCoefficient")
public class CgoTruckKmCoefficientController extends BaseController
{
    @Autowired
    private ICgoTruckKmCoefficientService cgoTruckKmCoefficientService;

    /**
     * 查询公里系数规则列表
     */
    @ApiOperation("查询公里系数规则列表")
    @PreAuthorize("@ss.hasPermi('coefficient:kmCoefficient:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoTruckKmCoefficient cgoTruckKmCoefficient)
    {
        try {
            startPage();
            List<CgoTruckKmCoefficient> list = cgoTruckKmCoefficientService.selectCgoTruckKmCoefficientList(cgoTruckKmCoefficient);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询公里系数规则列表失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 导出公里系数规则列表
     */
    @ApiOperation("导出公里系数规则列表")
    @PreAuthorize("@ss.hasPermi('coefficient:kmCoefficient:export')")
    @Log(title = "公里系数规则", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoTruckKmCoefficient cgoTruckKmCoefficient)
    {
        try {
            List<CgoTruckKmCoefficient> list = cgoTruckKmCoefficientService.selectCgoTruckKmCoefficientList(cgoTruckKmCoefficient);
            ExcelUtil<CgoTruckKmCoefficient> util = new ExcelUtil<CgoTruckKmCoefficient>(CgoTruckKmCoefficient.class);
            util.exportExcel(response, list, "公里系数规则数据");
        } catch (Exception e) {
            logger.error("导出公里系数规则列表失败", e);
        }
    }

    /**
     * 获取公里系数规则详细信息
     */
    @ApiOperation("获取公里系数规则详细信息")
    @PreAuthorize("@ss.hasPermi('coefficient:kmCoefficient:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoTruckKmCoefficientService.selectCgoTruckKmCoefficientById(id));
        } catch (Exception e) {
            logger.error("获取公里系数规则详情失败", e);
            return error("获取详情失败，请联系管理员");
        }
    }

    /**
     * 新增公里系数规则
     */
    @ApiOperation("新增公里系数规则")
    @PreAuthorize("@ss.hasPermi('coefficient:kmCoefficient:add')")
    @Log(title = "公里系数规则", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoTruckKmCoefficient cgoTruckKmCoefficient)
    {
        try {
            return toAjax(cgoTruckKmCoefficientService.insertCgoTruckKmCoefficient(cgoTruckKmCoefficient));
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        } catch (Exception e) {
            logger.error("新增公里系数规则失败", e);
            return error("新增失败，请联系管理员");
        }
    }

    /**
     * 修改公里系数规则
     */
    @ApiOperation("修改公里系数规则")
    @PreAuthorize("@ss.hasPermi('coefficient:kmCoefficient:edit')")
    @Log(title = "公里系数规则", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoTruckKmCoefficient cgoTruckKmCoefficient)
    {
        try {
            return toAjax(cgoTruckKmCoefficientService.updateCgoTruckKmCoefficient(cgoTruckKmCoefficient));
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        } catch (Exception e) {
            logger.error("修改公里系数规则失败", e);
            return error("修改失败，请联系管理员");
        }
    }

    /**
     * 删除公里系数规则
     */
    @PreAuthorize("@ss.hasPermi('coefficient:kmCoefficient:remove')")
    @Log(title = "公里系数规则", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoTruckKmCoefficientService.deleteCgoTruckKmCoefficientByIds(ids));
        } catch (Exception e) {
            logger.error("删除公里系数规则失败", e);
            return error("删除失败，请联系管理员");
        }
    }
}