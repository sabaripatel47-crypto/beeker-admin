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
import com.ruoyi.cargo.domain.CgoTruckCountry;
import com.ruoyi.cargo.service.ICgoCountryService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 世界国家Controller
 * 
 * @author A1
 * @date 2025-01-24
 */
@Api(tags = "世界国家管理")
@RestController
@RequestMapping("/cargo/country")
public class CgoCountryController extends BaseController
{
    @Autowired
    private ICgoCountryService cgoTruckCountryService;

    /**
     * 查询世界国家列表
     */
    @ApiOperation("查询世界国家列表")
    @PreAuthorize("@ss.hasPermi('cargo:country:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoTruckCountry cgoTruckCountry)
    {
        try {
            startPage();
            List<CgoTruckCountry> list = cgoTruckCountryService.selectCgoTruckCountryList(cgoTruckCountry);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询世界国家列表失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 导出世界国家列表
     */
    @ApiOperation("导出世界国家列表")
    @PreAuthorize("@ss.hasPermi('cargo:country:export')")
    @Log(title = "世界国家", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoTruckCountry cgoTruckCountry)
    {
        try {
            List<CgoTruckCountry> list = cgoTruckCountryService.selectCgoTruckCountryList(cgoTruckCountry);
            ExcelUtil<CgoTruckCountry> util = new ExcelUtil<CgoTruckCountry>(CgoTruckCountry.class);
            util.exportExcel(response, list, "世界国家数据");
        } catch (Exception e) {
            logger.error("导出世界国家列表失败", e);
        }
    }

    /**
     * 获取世界国家详细信息
     */
    @ApiOperation("获取世界国家详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:country:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoTruckCountryService.selectCgoTruckCountryById(id));
        } catch (Exception e) {
            logger.error("获取世界国家详情失败", e);
            return error("获取详情失败，请联系管理员");
        }
    }

    /**
     * 新增世界国家
     */
    @ApiOperation("新增世界国家")
    @PreAuthorize("@ss.hasPermi('cargo:country:add')")
    @Log(title = "世界国家", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoTruckCountry cgoTruckCountry)
    {
        try {
            return toAjax(cgoTruckCountryService.insertCgoTruckCountry(cgoTruckCountry));
        } catch (Exception e) {
            logger.error("新增世界国家失败", e);
            return error("新增失败，请联系管理员");
        }
    }

    /**
     * 修改世界国家
     */
    @ApiOperation("修改世界国家")
    @PreAuthorize("@ss.hasPermi('cargo:country:edit')")
    @Log(title = "世界国家", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoTruckCountry cgoTruckCountry)
    {
        try {
            return toAjax(cgoTruckCountryService.updateCgoTruckCountry(cgoTruckCountry));
        } catch (Exception e) {
            logger.error("修改世界国家失败", e);
            return error("修改失败，请联系管理员");
        }
    }

    /**
     * 删除世界国家
     */
    @ApiOperation("删除世界国家")
    @PreAuthorize("@ss.hasPermi('cargo:country:remove')")
    @Log(title = "世界国家", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoTruckCountryService.deleteCgoTruckCountryByIds(ids));
        } catch (Exception e) {
            logger.error("删除世界国家失败", e);
            return error("删除失败，请联系管理员");
        }
    }
}