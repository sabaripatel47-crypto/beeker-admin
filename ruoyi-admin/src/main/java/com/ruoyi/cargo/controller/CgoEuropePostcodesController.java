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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.cargo.domain.CgoEuropePostcodes;
import com.ruoyi.cargo.service.ICgoEuropePostcodesService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 欧洲国家城市邮编信息Controller
 * 
 * @author A1
 * @date 2025-01-24
 */
@Api(tags = "欧洲国家城市邮编信息管理")
@RestController
@RequestMapping("/cargo/postcodes")
public class CgoEuropePostcodesController extends BaseController
{
    @Autowired
    private ICgoEuropePostcodesService cgoEuropePostcodesService;

    /**
     * 查询欧洲国家城市邮编信息列表
     */
    @ApiOperation("查询欧洲国家城市邮编信息列表")
    @PreAuthorize("@ss.hasPermi('cargo:postcodes:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoEuropePostcodes cgoEuropePostcodes)
    {
        try {
            startPage();
            List<CgoEuropePostcodes> list = cgoEuropePostcodesService.selectCgoEuropePostcodesList(cgoEuropePostcodes);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询欧洲国家城市邮编信息列表失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 根据地址关键词搜索城市信息（用于前端下拉选择）
     */
    @ApiOperation("根据地址关键词搜索城市信息")
    @GetMapping("/search")
    public AjaxResult searchCities(@RequestParam("address") String address)
    {
        try {
            List<CgoEuropePostcodes> cities = cgoEuropePostcodesService.searchCitiesByAddress(address);
            return success(cities);
        } catch (Exception e) {
            logger.error("搜索城市信息失败", e);
            return error("搜索失败，请联系管理员");
        }
    }

    /**
     * 根据邮编+城市+国家代码查询经纬度信息
     */
    @ApiOperation("根据邮编+城市+国家代码查询经纬度信息")
    @GetMapping("/coordinates")
    public AjaxResult getCoordinates(@RequestParam("postalCode") String postalCode,
                                   @RequestParam("city") String city,
                                   @RequestParam("countryCode") String countryCode)
    {
        try {
            CgoEuropePostcodes postcode = cgoEuropePostcodesService.selectCgoEuropePostcodesByPostalCodeAndCityAndCountry(postalCode, city, countryCode);
            if (postcode == null) {
                return error("未找到对应的城市信息");
            }
            return success(postcode);
        } catch (Exception e) {
            logger.error("查询经纬度信息失败", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 导出欧洲国家城市邮编信息列表
     */
    @ApiOperation("导出欧洲国家城市邮编信息列表")
    @PreAuthorize("@ss.hasPermi('cargo:postcodes:export')")
    @Log(title = "欧洲国家城市邮编信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoEuropePostcodes cgoEuropePostcodes)
    {
        try {
            List<CgoEuropePostcodes> list = cgoEuropePostcodesService.selectCgoEuropePostcodesList(cgoEuropePostcodes);
            ExcelUtil<CgoEuropePostcodes> util = new ExcelUtil<CgoEuropePostcodes>(CgoEuropePostcodes.class);
            util.exportExcel(response, list, "欧洲国家城市邮编信息数据");
        } catch (Exception e) {
            logger.error("导出欧洲国家城市邮编信息列表失败", e);
        }
    }

    /**
     * 获取欧洲国家城市邮编信息详细信息
     */
    @ApiOperation("获取欧洲国家城市邮编信息详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:postcodes:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoEuropePostcodesService.selectCgoEuropePostcodesById(id));
        } catch (Exception e) {
            logger.error("获取欧洲国家城市邮编信息详情失败", e);
            return error("获取详情失败，请联系管理员");
        }
    }

    /**
     * 新增欧洲国家城市邮编信息
     */
    @ApiOperation("新增欧洲国家城市邮编信息")
    @PreAuthorize("@ss.hasPermi('cargo:postcodes:add')")
    @Log(title = "欧洲国家城市邮编信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoEuropePostcodes cgoEuropePostcodes)
    {
        try {
            return toAjax(cgoEuropePostcodesService.insertCgoEuropePostcodes(cgoEuropePostcodes));
        } catch (Exception e) {
            logger.error("新增欧洲国家城市邮编信息失败", e);
            return error("新增失败，请联系管理员");
        }
    }

    /**
     * 修改欧洲国家城市邮编信息
     */
    @ApiOperation("修改欧洲国家城市邮编信息")
    @PreAuthorize("@ss.hasPermi('cargo:postcodes:edit')")
    @Log(title = "欧洲国家城市邮编信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoEuropePostcodes cgoEuropePostcodes)
    {
        try {
            return toAjax(cgoEuropePostcodesService.updateCgoEuropePostcodes(cgoEuropePostcodes));
        } catch (Exception e) {
            logger.error("修改欧洲国家城市邮编信息失败", e);
            return error("修改失败，请联系管理员");
        }
    }

    /**
     * 删除欧洲国家城市邮编信息
     */
    @ApiOperation("删除欧洲国家城市邮编信息")
    @PreAuthorize("@ss.hasPermi('cargo:postcodes:remove')")
    @Log(title = "欧洲国家城市邮编信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoEuropePostcodesService.deleteCgoEuropePostcodesByIds(ids));
        } catch (Exception e) {
            logger.error("删除欧洲国家城市邮编信息失败", e);
            return error("删除失败，请联系管理员");
        }
    }
}