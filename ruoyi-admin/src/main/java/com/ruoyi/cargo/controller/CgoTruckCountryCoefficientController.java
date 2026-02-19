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
import com.ruoyi.cargo.domain.CgoTruckCountryCoefficient;
import com.ruoyi.cargo.service.ICgoTruckCountryCoefficientService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 集卡国家成本系数与额外固定金额Controller
 * 
 * @author A1
 * @date 2025-09-20
 */
@Api(tags = "集卡国家成本系数管理")
@RestController
@RequestMapping("/coefficient/countryCoefficient")
public class CgoTruckCountryCoefficientController extends BaseController
{
    @Autowired
    private ICgoTruckCountryCoefficientService cgoTruckCountryCoefficientService;

    /**
     * 查询集卡国家成本系数与额外固定金额列表
     */
    @ApiOperation("查询集卡国家成本系数与额外固定金额列表")
    @PreAuthorize("@ss.hasPermi('coefficient:countryCoefficient:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoTruckCountryCoefficient cgoTruckCountryCoefficient)
    {
        try {
            startPage();
            List<CgoTruckCountryCoefficient> list = cgoTruckCountryCoefficientService.selectCgoTruckCountryCoefficientList(cgoTruckCountryCoefficient);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询集卡国家成本系数与额外固定金额列表失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 导出集卡国家成本系数与额外固定金额列表
     */
    @ApiOperation("导出集卡国家成本系数与额外固定金额列表")
    @PreAuthorize("@ss.hasPermi('coefficient:countryCoefficient:export')")
    @Log(title = "集卡国家成本系数与额外固定金额", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoTruckCountryCoefficient cgoTruckCountryCoefficient)
    {
        try {
            List<CgoTruckCountryCoefficient> list = cgoTruckCountryCoefficientService.selectCgoTruckCountryCoefficientList(cgoTruckCountryCoefficient);
            ExcelUtil<CgoTruckCountryCoefficient> util = new ExcelUtil<CgoTruckCountryCoefficient>(CgoTruckCountryCoefficient.class);
            util.exportExcel(response, list, "集卡国家成本系数与额外固定金额数据");
        } catch (Exception e) {
            logger.error("导出集卡国家成本系数与额外固定金额列表失败", e);
        }
    }

    /**
     * 获取集卡国家成本系数与额外固定金额详细信息
     */
    @ApiOperation("获取集卡国家成本系数与额外固定金额详细信息")
    @PreAuthorize("@ss.hasPermi('coefficient:countryCoefficient:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoTruckCountryCoefficientService.selectCgoTruckCountryCoefficientById(id));
        } catch (Exception e) {
            logger.error("获取集卡国家成本系数与额外固定金额详情失败", e);
            return error("获取详情失败，请联系管理员");
        }
    }

    /**
     * 新增集卡国家成本系数与额外固定金额
     */
    @ApiOperation("新增集卡国家成本系数与额外固定金额")
    @PreAuthorize("@ss.hasPermi('coefficient:countryCoefficient:add')")
    @Log(title = "集卡国家成本系数与额外固定金额", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoTruckCountryCoefficient cgoTruckCountryCoefficient)
    {
        try {
            return toAjax(cgoTruckCountryCoefficientService.insertCgoTruckCountryCoefficient(cgoTruckCountryCoefficient));
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        } catch (Exception e) {
            logger.error("新增集卡国家成本系数与额外固定金额失败", e);
            return error("新增失败，请联系管理员");
        }
    }

    /**
     * 修改集卡国家成本系数与额外固定金额
     */
    @ApiOperation("修改集卡国家成本系数与额外固定金额")
    @PreAuthorize("@ss.hasPermi('coefficient:countryCoefficient:edit')")
    @Log(title = "集卡国家成本系数与额外固定金额", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoTruckCountryCoefficient cgoTruckCountryCoefficient)
    {
        try {
            return toAjax(cgoTruckCountryCoefficientService.updateCgoTruckCountryCoefficient(cgoTruckCountryCoefficient));
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        } catch (Exception e) {
            logger.error("修改集卡国家成本系数与额外固定金额失败", e);
            return error("修改失败，请联系管理员");
        }
    }

    /**
     * 删除集卡国家成本系数与额外固定金额
     */
    @ApiOperation("删除集卡国家成本系数与额外固定金额")
    @PreAuthorize("@ss.hasPermi('coefficient:countryCoefficient:remove')")
    @Log(title = "集卡国家成本系数与额外固定金额", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoTruckCountryCoefficientService.deleteCgoTruckCountryCoefficientByIds(ids));
        } catch (Exception e) {
            logger.error("删除集卡国家成本系数与额外固定金额失败", e);
            return error("删除失败，请联系管理员");
        }
    }
}