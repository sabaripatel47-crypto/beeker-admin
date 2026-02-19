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
import com.ruoyi.cargo.domain.CgoShippingLine;
import com.ruoyi.cargo.service.ICgoShippingLineService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 航运线Controller
 * 
 * @author A1
 * @date 2025-09-18
 */
@Api(tags = "航运线管理")
@RestController
@RequestMapping("/info/shippingLineInfo")
public class CgoShippingLineController extends BaseController
{
    @Autowired
    private ICgoShippingLineService cgoShippingLineService;

    /**
     * 查询航运线列表
     */
    @ApiOperation("查询航运线列表")
    @PreAuthorize("@ss.hasPermi('info:shippingLineInfo:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoShippingLine cgoShippingLine)
    {
        try {
            startPage();
            List<CgoShippingLine> list = cgoShippingLineService.selectCgoShippingLineList(cgoShippingLine);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询航运线列表失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 导出航运线列表
     */
    @ApiOperation("导出航运线列表")
    @PreAuthorize("@ss.hasPermi('info:shippingLineInfo:export')")
    @Log(title = "航运线", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoShippingLine cgoShippingLine)
    {
        try {
            List<CgoShippingLine> list = cgoShippingLineService.selectCgoShippingLineList(cgoShippingLine);
            ExcelUtil<CgoShippingLine> util = new ExcelUtil<CgoShippingLine>(CgoShippingLine.class);
            util.exportExcel(response, list, "航运线数据");
        } catch (Exception e) {
            logger.error("导出航运线列表失败", e);
        }
    }

    /**
     * 获取航运线详细信息
     */
    @ApiOperation("获取航运线详细信息")
    @PreAuthorize("@ss.hasPermi('info:shippingLineInfo:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoShippingLineService.selectCgoShippingLineById(id));
        } catch (Exception e) {
            logger.error("获取航运线详情失败", e);
            return error("获取详情失败，请联系管理员");
        }
    }

    /**
     * 新增航运线
     */
    @ApiOperation("新增航运线")
    @PreAuthorize("@ss.hasPermi('info:shippingLineInfo:add')")
    @Log(title = "航运线", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoShippingLine cgoShippingLine)
    {
        try {
            return toAjax(cgoShippingLineService.insertCgoShippingLine(cgoShippingLine));
        } catch (Exception e) {
            logger.error("新增航运线失败", e);
            return error("新增失败，请联系管理员");
        }
    }

    /**
     * 修改航运线
     */
    @ApiOperation("修改航运线")
    @PreAuthorize("@ss.hasPermi('info:shippingLineInfo:edit')")
    @Log(title = "航运线", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoShippingLine cgoShippingLine)
    {
        try {
            return toAjax(cgoShippingLineService.updateCgoShippingLine(cgoShippingLine));
        } catch (Exception e) {
            logger.error("修改航运线失败", e);
            return error("修改失败，请联系管理员");
        }
    }

    /**
     * 删除航运线
     */
    @ApiOperation("删除航运线")
    @PreAuthorize("@ss.hasPermi('info:shippingLineInfo:remove')")
    @Log(title = "航运线", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoShippingLineService.deleteCgoShippingLineByIds(ids));
        } catch (Exception e) {
            logger.error("删除航运线失败", e);
            return error("删除失败，请联系管理员");
        }
    }
}