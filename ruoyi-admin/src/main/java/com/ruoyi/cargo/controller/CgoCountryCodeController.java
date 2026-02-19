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
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.cargo.domain.CgoCountryCode;
import com.ruoyi.cargo.service.ICgoCountryCodeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 国家代码Controller
 *
 * @author
 * @date 2025-11-10
 */
@Api(tags = "国家代码管理")
@RestController
@RequestMapping("/cargo/countryCode")
public class CgoCountryCodeController extends BaseController
{
    @Autowired
    private ICgoCountryCodeService cgoCountryCodeService;

    /**
     * 查询国家代码列表
     */
    @ApiOperation("查询国家代码列表")
    @PreAuthorize("@ss.hasPermi('cargo:countryCode:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoCountryCode cgoCountryCode)
    {
        try {
            startPage();
            List<CgoCountryCode> list = cgoCountryCodeService.selectCgoCountryCodeList(cgoCountryCode);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询国家代码列表失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 获取国家代码下拉选项
     */
    @ApiOperation("获取国家代码下拉选项")
    @PreAuthorize("@ss.hasPermi('cargo:countryCode:option')")
    @GetMapping("/options")
    public AjaxResult options()
    {
        try {
            List<CgoCountryCode> list = cgoCountryCodeService.selectCgoCountryCodeOptions();
            return success(list);
        } catch (Exception e) {
            logger.error("获取国家代码下拉选项失败", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 导出国家代码列表
     */
    @ApiOperation("导出国家代码列表")
        @PreAuthorize("@ss.hasPermi('cargo:countryCode:export')")
    @Log(title = "国家代码", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoCountryCode cgoCountryCode)
    {
        try {
            List<CgoCountryCode> list = cgoCountryCodeService.selectCgoCountryCodeList(cgoCountryCode);
            ExcelUtil<CgoCountryCode> util = new ExcelUtil<CgoCountryCode>(CgoCountryCode.class);
            util.exportExcel(response, list, "国家代码数据");
        } catch (Exception e) {
            logger.error("导出国家代码列表失败", e);
        }
    }

    /**
     * 获取国家代码详细信息
     */
    @ApiOperation("获取国家代码详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:countryCode:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        try {
            return success(cgoCountryCodeService.selectCgoCountryCodeById(id));
        } catch (Exception e) {
            logger.error("获取国家代码详情失败", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 新增国家代码
     */
    @ApiOperation("新增国家代码")
    @PreAuthorize("@ss.hasPermi('cargo:countryCode:add')")
    @Log(title = "国家代码", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoCountryCode cgoCountryCode)
    {
        try {
            return toAjax(cgoCountryCodeService.insertCgoCountryCode(cgoCountryCode));
        } catch (Exception e) {
            logger.error("新增国家代码失败", e);
            return error("保存失败，请联系管理员");
        }
    }

    /**
     * 修改国家代码
     */
    @ApiOperation("修改国家代码")
    @PreAuthorize("@ss.hasPermi('cargo:countryCode:edit')")
    @Log(title = "国家代码", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoCountryCode cgoCountryCode)
    {
        try {
            return toAjax(cgoCountryCodeService.updateCgoCountryCode(cgoCountryCode));
        } catch (Exception e) {
            logger.error("修改国家代码失败", e);
            return error("更新失败，请联系管理员");
        }
    }

    /**
     * 删除国家代码
     */
    @ApiOperation("删除国家代码")
    @PreAuthorize("@ss.hasPermi('cargo:countryCode:remove')")
    @Log(title = "国家代码", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Integer[] ids)
    {
        try {
            return toAjax(cgoCountryCodeService.deleteCgoCountryCodeByIds(ids));
        } catch (Exception e) {
            logger.error("删除国家代码失败", e);
            return error("删除失败，请联系管理员");
        }
    }
}