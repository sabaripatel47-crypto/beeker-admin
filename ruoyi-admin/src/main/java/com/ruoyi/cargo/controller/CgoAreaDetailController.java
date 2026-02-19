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
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.cargo.domain.CgoAreaDetail;
import com.ruoyi.cargo.service.ICgoAreaDetailService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

/**
 * 地区详情Controller
 *
 * @author ruoyi
 * @date 2025-01-21
 */
@Api(tags = "地区详情管理")
@RestController
@RequestMapping("/cargo/areaDetail")
public class CgoAreaDetailController extends BaseController
{
    @Autowired
    private ICgoAreaDetailService cgoAreaDetailService;

    /**
     * 查询地区详情列表
     */
    @ApiOperation("查询地区详情列表")
    @PreAuthorize("@ss.hasPermi('cargo:areaDetail:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoAreaDetail cgoAreaDetail)
    {

        try {
            startPage();
            List<CgoAreaDetail> list = cgoAreaDetailService.selectCgoAreaDetailList(cgoAreaDetail);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询地区详情列表时发生错误: ", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 根据上级代码查询下级地区列表（级联选择）
     * 此接口允许匿名访问，用于企业用户注册时选择地区
     */
    @ApiOperation("根据上级代码查询下级地区列表")
    @Anonymous
    @GetMapping("/cascadeList/{parentCode}")
    public AjaxResult getCascadeList(
            @ApiParam(value = "上级地区代码，传0或空获取所有省份", required = true)
            @PathVariable("parentCode") String parentCode)
    {
        try {
            List<CgoAreaDetail> list = cgoAreaDetailService.selectCgoAreaDetailByParentCode(parentCode);
            return success(list);
        } catch (Exception e) {
            logger.error("查询下级地区列表时发生错误: ", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 根据级别查询地区列表
     * 此接口允许匿名访问，用于企业用户注册
     */
    @ApiOperation("根据级别查询地区列表")
    @Anonymous
    @GetMapping("/listByLevel/{level}")
    public AjaxResult getListByLevel(
            @ApiParam(value = "地区级别：1-省,2-市,3-区/县", required = true)
            @PathVariable("level") String level)
    {
        try {
            List<CgoAreaDetail> list = cgoAreaDetailService.selectCgoAreaDetailByLevel(level);
            return success(list);
        } catch (Exception e) {
            logger.error("根据级别查询地区列表时发生错误: ", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 导出地区详情列表
     */
    @ApiOperation("导出地区详情列表")
    @PreAuthorize("@ss.hasPermi('cargo:areaDetail:export')")
    @Log(title = "地区详情", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoAreaDetail cgoAreaDetail)
    {
        List<CgoAreaDetail> list = cgoAreaDetailService.selectCgoAreaDetailList(cgoAreaDetail);
        ExcelUtil<CgoAreaDetail> util = new ExcelUtil<CgoAreaDetail>(CgoAreaDetail.class);
        util.exportExcel(response, list, "地区详情数据");
    }

    /**
     * 获取地区详情详细信息
     */
    @ApiOperation("获取地区详情详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:areaDetail:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoAreaDetailService.selectCgoAreaDetailById(id));
        } catch (Exception e) {
            logger.error("获取地区详情详细信息时发生错误: ", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 新增地区详情
     */
    @ApiOperation("新增地区详情")
    @PreAuthorize("@ss.hasPermi('cargo:areaDetail:add')")
    @Log(title = "地区详情", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoAreaDetail cgoAreaDetail)
    {
        try {
            return toAjax(cgoAreaDetailService.insertCgoAreaDetail(cgoAreaDetail));
        } catch (Exception e) {
            logger.error("新增地区详情时发生错误: ", e);
            return error("新增失败，请联系管理员");
        }
    }

    /**
     * 修改地区详情
     */
    @ApiOperation("修改地区详情")
    @PreAuthorize("@ss.hasPermi('cargo:areaDetail:edit')")
    @Log(title = "地区详情", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoAreaDetail cgoAreaDetail)
    {
        try {
            return toAjax(cgoAreaDetailService.updateCgoAreaDetail(cgoAreaDetail));
        } catch (Exception e) {
            logger.error("修改地区详情时发生错误: ", e);
            return error("修改失败，请联系管理员");
        }
    }

    /**
     * 删除地区详情
     */
    @ApiOperation("删除地区详情")
    @PreAuthorize("@ss.hasPermi('cargo:areaDetail:remove')")
    @Log(title = "地区详情", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoAreaDetailService.deleteCgoAreaDetailByIds(ids));
        } catch (Exception e) {
            logger.error("删除地区详情时发生错误: ", e);
            return error("删除失败，请联系管理员");
        }
    }
}
