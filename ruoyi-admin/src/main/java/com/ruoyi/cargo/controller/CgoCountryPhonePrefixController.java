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
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.cargo.domain.CgoCountryPhonePrefix;
import com.ruoyi.cargo.service.ICgoCountryPhonePrefixService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 世界国家电话号码前缀Controller
 * 
 * @author ruoyi
 * @date 2025-01-28
 */
@Api(tags = "世界国家电话号码前缀管理")
@RestController
@RequestMapping("/cargo/countryPhonePrefix")
public class CgoCountryPhonePrefixController extends BaseController
{
    @Autowired
    private ICgoCountryPhonePrefixService cgoCountryPhonePrefixService;

    /**
     * 查询世界国家电话号码前缀列表
     */
    @ApiOperation("查询世界国家电话号码前缀列表")
    @PreAuthorize("@ss.hasPermi('cargo:countryPhonePrefix:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoCountryPhonePrefix cgoCountryPhonePrefix)
    {
        try {
            startPage();
            List<CgoCountryPhonePrefix> list = cgoCountryPhonePrefixService.selectCgoCountryPhonePrefixList(cgoCountryPhonePrefix);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询世界国家电话号码前缀列表失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 查询世界国家电话号码前缀（简化版 - 只查询phonePrefix和countryNameCn）
     */
    @ApiOperation("查询世界国家电话号码前缀简化列表")
    @PreAuthorize("@ss.hasPermi('cargo:countryPhonePrefix:list')")
    @GetMapping("/simpleList")
    public AjaxResult simpleList()
    {
        try {
            List<CgoCountryPhonePrefix> list = cgoCountryPhonePrefixService.selectCgoCountryPhonePrefixSimpleList();
            return success(list);
        } catch (Exception e) {
            logger.error("查询世界国家电话号码前缀简化列表失败", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 导出世界国家电话号码前缀列表
     */
    @ApiOperation("导出世界国家电话号码前缀列表")
    @PreAuthorize("@ss.hasPermi('cargo:countryPhonePrefix:export')")
    @Log(title = "世界国家电话号码前缀", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoCountryPhonePrefix cgoCountryPhonePrefix)
    {
        try {
            List<CgoCountryPhonePrefix> list = cgoCountryPhonePrefixService.selectCgoCountryPhonePrefixList(cgoCountryPhonePrefix);
            ExcelUtil<CgoCountryPhonePrefix> util = new ExcelUtil<CgoCountryPhonePrefix>(CgoCountryPhonePrefix.class);
            util.exportExcel(response, list, "世界国家电话号码前缀数据");
        } catch (Exception e) {
            logger.error("导出世界国家电话号码前缀列表失败", e);
        }
    }

    /**
     * 获取世界国家电话号码前缀详细信息
     */
    @ApiOperation("获取世界国家电话号码前缀详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:countryPhonePrefix:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        try {
            return success(cgoCountryPhonePrefixService.selectCgoCountryPhonePrefixById(id));
        } catch (Exception e) {
            logger.error("获取世界国家电话号码前缀详情失败", e);
            return error("获取详情失败，请联系管理员");
        }
    }

    /**
     * 新增世界国家电话号码前缀
     */
    @ApiOperation("新增世界国家电话号码前缀")
    @PreAuthorize("@ss.hasPermi('cargo:countryPhonePrefix:add')")
    @Log(title = "世界国家电话号码前缀", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoCountryPhonePrefix cgoCountryPhonePrefix)
    {
        try {
            return toAjax(cgoCountryPhonePrefixService.insertCgoCountryPhonePrefix(cgoCountryPhonePrefix));
        } catch (Exception e) {
            logger.error("新增世界国家电话号码前缀失败", e);
            return error("新增失败，请联系管理员");
        }
    }

    /**
     * 修改世界国家电话号码前缀
     */
    @ApiOperation("修改世界国家电话号码前缀")
    @PreAuthorize("@ss.hasPermi('cargo:countryPhonePrefix:edit')")
    @Log(title = "世界国家电话号码前缀", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoCountryPhonePrefix cgoCountryPhonePrefix)
    {
        try {
            return toAjax(cgoCountryPhonePrefixService.updateCgoCountryPhonePrefix(cgoCountryPhonePrefix));
        } catch (Exception e) {
            logger.error("修改世界国家电话号码前缀失败", e);
            return error("修改失败，请联系管理员");
        }
    }

    /**
     * 删除世界国家电话号码前缀
     */
    @ApiOperation("删除世界国家电话号码前缀")
    @PreAuthorize("@ss.hasPermi('cargo:countryPhonePrefix:remove')")
    @Log(title = "世界国家电话号码前缀", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        try {
            return toAjax(cgoCountryPhonePrefixService.deleteCgoCountryPhonePrefixByIds(ids));
        } catch (Exception e) {
            logger.error("删除世界国家电话号码前缀失败", e);
            return error("删除失败，请联系管理员");
        }
    }
}