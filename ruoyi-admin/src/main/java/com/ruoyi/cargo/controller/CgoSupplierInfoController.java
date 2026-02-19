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
import com.ruoyi.cargo.domain.CgoSupplierInfo;
import com.ruoyi.cargo.domain.dto.SupplierSearchRequest;
import com.ruoyi.cargo.service.ICgoSupplierInfoService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

/**
 * 供应商信息Controller
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
@Api(tags = "供应商信息管理")
@RestController
@RequestMapping("/cargo/supplier")
public class CgoSupplierInfoController extends BaseController
{
    @Autowired
    private ICgoSupplierInfoService cgoSupplierInfoService;

    /**
     * 查询供应商信息列表
     */
    @ApiOperation("查询供应商信息列表")
    @PreAuthorize("@ss.hasPermi('cargo:supplier:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoSupplierInfo cgoSupplierInfo)
    {
        try {
            startPage();
            List<CgoSupplierInfo> list = cgoSupplierInfoService.selectCgoSupplierInfoListWithRelations(cgoSupplierInfo);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询供应商信息列表失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 导出供应商信息列表
     */
    @ApiOperation("导出供应商信息列表")
    @PreAuthorize("@ss.hasPermi('cargo:supplier:export')")
    @Log(title = "供应商信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoSupplierInfo cgoSupplierInfo)
    {
        try {
            List<CgoSupplierInfo> list = cgoSupplierInfoService.selectCgoSupplierInfoList(cgoSupplierInfo);
            ExcelUtil<CgoSupplierInfo> util = new ExcelUtil<CgoSupplierInfo>(CgoSupplierInfo.class);
            util.exportExcel(response, list, "供应商信息数据");
        } catch (Exception e) {
            logger.error("导出供应商信息列表失败", e);
        }
    }

    /**
     * 获取供应商信息详细信息
     */
    @ApiOperation("获取供应商信息详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:supplier:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@ApiParam("供应商ID") @PathVariable("id") Long id)
    {
        try {
            return success(cgoSupplierInfoService.selectCgoSupplierInfoById(id));
        } catch (Exception e) {
            logger.error("获取供应商信息详情失败", e);
            return error("获取详情失败，请联系管理员");
        }
    }

    /**
     * 新增供应商信息
     */
    @ApiOperation("新增供应商信息")
    @PreAuthorize("@ss.hasPermi('cargo:supplier:add')")
    @Log(title = "供应商信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoSupplierInfo cgoSupplierInfo)
    {
        try {
            return toAjax(cgoSupplierInfoService.insertCgoSupplierInfo(cgoSupplierInfo));
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        }  catch (Exception e) {
            logger.error("新增供应商信息失败", e);
            return error("新增失败，请联系管理员");
        }
    }

    /**
     * 修改供应商信息
     */
    @ApiOperation("修改供应商信息")
    @PreAuthorize("@ss.hasPermi('cargo:supplier:edit')")
    @Log(title = "供应商信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoSupplierInfo cgoSupplierInfo)
    {
        try {
            return toAjax(cgoSupplierInfoService.updateCgoSupplierInfo(cgoSupplierInfo));
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        }  catch (Exception e) {
            logger.error("修改供应商信息失败", e);
            return error("修改失败，请联系管理员");
        }
    }

    /**
     * 删除供应商信息
     */
    @ApiOperation("删除供应商信息")
    @PreAuthorize("@ss.hasPermi('cargo:supplier:remove')")
    @Log(title = "供应商信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@ApiParam("供应商ID数组") @PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoSupplierInfoService.deleteCgoSupplierInfoByIds(ids));
        } catch (Exception e) {
            logger.error("删除供应商信息失败", e);
            return error("删除失败，请联系管理员");
        }
    }

    /**
     * 为供应商添加服务类型
     */
    @ApiOperation("为供应商添加服务类型")
    @PreAuthorize("@ss.hasPermi('cargo:supplier:edit')")
    @Log(title = "供应商服务类型", businessType = BusinessType.UPDATE)
    @PostMapping("/{supplierId}/serviceTypes")
    public AjaxResult addServiceTypes(@ApiParam("供应商ID") @PathVariable Long supplierId, 
                                     @ApiParam("服务类型列表") @RequestBody List<String> serviceTypes)
    {
        try {
            List<Long> ids = cgoSupplierInfoService.addServiceTypesToSupplier(supplierId, serviceTypes);
            return success(ids);
        } catch (Exception e) {
            logger.error("为供应商添加服务类型失败", e);
            return error("添加服务类型失败，请联系管理员");
        }
    }

    /**
     * 为供应商添加服务地区
     */
    @ApiOperation("为供应商添加服务地区")
    @PreAuthorize("@ss.hasPermi('cargo:supplier:edit')")
    @Log(title = "供应商服务地区", businessType = BusinessType.UPDATE)
    @PostMapping("/{supplierId}/serviceAreas")
    public AjaxResult addServiceAreas(@ApiParam("供应商ID") @PathVariable Long supplierId, 
                                     @ApiParam("服务地区列表") @RequestBody List<String> serviceAreas)
    {
        try {
            List<Long> ids = cgoSupplierInfoService.addServiceAreasToSupplier(supplierId, serviceAreas);
            return success(ids);
        } catch (Exception e) {
            logger.error("为供应商添加服务地区失败", e);
            return error("添加服务地区失败，请联系管理员");
        }
    }

    /**
     * 删除供应商的服务类型
     */
    @ApiOperation("删除供应商的服务类型")
    @PreAuthorize("@ss.hasPermi('cargo:supplier:edit')")
    @Log(title = "供应商服务类型", businessType = BusinessType.DELETE)
    @DeleteMapping("/{supplierId}/serviceTypes/{serviceTypeIds}")
    public AjaxResult removeServiceTypes(@ApiParam("供应商ID") @PathVariable Long supplierId, 
                                        @ApiParam("服务类型ID数组") @PathVariable Long[] serviceTypeIds)
    {
        try {
            return toAjax(cgoSupplierInfoService.removeServiceTypesFromSupplier(supplierId, serviceTypeIds));
        } catch (Exception e) {
            logger.error("删除供应商的服务类型失败", e);
            return error("删除服务类型失败，请联系管理员");
        }
    }

    /**
     * 删除供应商的服务地区
     */
    @ApiOperation("删除供应商的服务地区")
    @PreAuthorize("@ss.hasPermi('cargo:supplier:edit')")
    @Log(title = "供应商服务地区", businessType = BusinessType.DELETE)
    @DeleteMapping("/{supplierId}/serviceAreas/{serviceAreaIds}")
    public AjaxResult removeServiceAreas(@ApiParam("供应商ID") @PathVariable Long supplierId, 
                                        @ApiParam("服务地区ID数组") @PathVariable Long[] serviceAreaIds)
    {
        try {
            return toAjax(cgoSupplierInfoService.removeServiceAreasFromSupplier(supplierId, serviceAreaIds));
        } catch (Exception e) {
            logger.error("删除供应商的服务地区失败", e);
            return error("删除服务地区失败，请联系管理员");
        }
    }

    /**
     * 审核供应商
     */
    @ApiOperation("审核供应商")
    @PreAuthorize("@ss.hasPermi('cargo:supplier:edit')")
    @Log(title = "审核供应商", businessType = BusinessType.UPDATE)
    @PutMapping("/{isPass}/audit")
    public AjaxResult auditSupplier(@ApiParam("审核状态") @PathVariable Integer isPass,
                                    @RequestBody CgoSupplierInfo cgoSupplierInfo)
    {
        try {
            int result = cgoSupplierInfoService.auditSupplier(cgoSupplierInfo, isPass);
            if (result > 0) {
                String statusText = "";
                if (isPass == 0) {
                    statusText = "未审核";
                } else if (isPass == 1) {
                    statusText = "通过";
                } else if (isPass == 2) {
                    statusText = "不通过";
                }
                return success("供应商审核成功，状态已更新为：" + statusText);
            } else {
                return error("供应商审核失败");
            }
        } catch (IllegalArgumentException e) {
            logger.error("审核供应商参数错误", e);
            return error(e.getMessage());
        } catch (Exception e) {
            logger.error("审核供应商失败", e);
            return error("供应商审核失败：" + e.getMessage());
        }
    }

    /**
     * 模糊搜索供应商
     * 支持通过供应商公司名称、联系邮箱、供应商等级进行模糊查询
     */
    @ApiOperation("模糊搜索供应商")
    @PreAuthorize("@ss.hasPermi('cargo:supplier:list')")
    @GetMapping("/search")
    public TableDataInfo searchSuppliers(@ApiParam("搜索关键字") @RequestParam(value = "keyword", required = false) String keyword)
    {
        try {
            startPage();
            CgoSupplierInfo queryParam = new CgoSupplierInfo();
            // 如果传入了关键字，则设置到查询条件中
            // 注意：这里使用同一个关键字匹配supplierName、contactEmail、supplierRating三个字段
            if (keyword != null && !keyword.trim().isEmpty()) {
                queryParam.setSupplierName(keyword);
                queryParam.setContactEmail(keyword);
                queryParam.setSupplierRating(keyword);
            }
            List<CgoSupplierInfo> list = cgoSupplierInfoService.searchSuppliers(queryParam);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("模糊搜索供应商失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("搜索失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 根据服务地区和服务类型查询供应商
     */
    @ApiOperation("根据服务地区和服务类型查询供应商")
    @PreAuthorize("@ss.hasPermi('cargo:supplier:list')")
    @PostMapping("/searchByService")
    public TableDataInfo searchSuppliersByService(@ApiParam("搜索条件") @RequestBody SupplierSearchRequest searchRequest)
    {
        try {
            startPage();
            List<String> serviceAreas = searchRequest != null ? searchRequest.getServiceAreas() : null;
            List<String> serviceTypes = searchRequest != null ? searchRequest.getServiceTypes() : null;
            List<CgoSupplierInfo> list = cgoSupplierInfoService.selectSuppliersByServiceAreasAndTypes(serviceAreas, serviceTypes);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("根据服务地区和服务类型查询供应商失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("搜索失败，请联系管理员");
            return tableDataInfo;
        }
    }
}