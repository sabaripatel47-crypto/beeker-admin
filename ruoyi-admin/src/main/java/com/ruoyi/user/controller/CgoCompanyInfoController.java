package com.ruoyi.user.controller;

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
import com.ruoyi.user.domain.CgoCompanyInfo;
import com.ruoyi.user.service.ICgoCompanyInfoService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 企业客户信息Controller
 * 
 * @author A1
 * @date 2025-09-19
 */
@Api(tags = "企业客户信息管理")
@RestController
@RequestMapping("/customer/companyCustomer")
public class CgoCompanyInfoController extends BaseController
{
    @Autowired
    private ICgoCompanyInfoService cgoCompanyInfoService;

    /**
     * 查询企业客户信息列表
     */
    @ApiOperation("查询企业客户信息列表")
    @PreAuthorize("@ss.hasPermi('customer:companyCoustomer:list')")
    @GetMapping("/list")
    public AjaxResult list(CgoCompanyInfo cgoCompanyInfo)
    {
        try {
            startPage();
            List<CgoCompanyInfo> list = cgoCompanyInfoService.selectCgoCompanyInfoList(cgoCompanyInfo);
            return success(getDataTable(list));
        } catch (Exception e) {
            return error("查询企业客户信息列表失败");
        }
    }

    /**
     * 导出企业客户信息列表
     */
    @ApiOperation("导出企业客户信息列表")
    @PreAuthorize("@ss.hasPermi('customer:companyCoustomer:export')")
    @Log(title = "企业客户信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoCompanyInfo cgoCompanyInfo)
    {
        try {
            List<CgoCompanyInfo> list = cgoCompanyInfoService.selectCgoCompanyInfoList(cgoCompanyInfo);
            ExcelUtil<CgoCompanyInfo> util = new ExcelUtil<CgoCompanyInfo>(CgoCompanyInfo.class);
            util.exportExcel(response, list, "企业客户信息数据");
        } catch (Exception e) {
            // 导出操作在响应流中进行，无法返回标准AjaxResult
            // 异常处理由框架全局异常处理器完成
            throw new RuntimeException("导出企业客户信息失败", e);
        }
    }

    /**
     * 获取企业客户信息详细信息
     */
    @ApiOperation("获取企业客户信息详细信息")
    @PreAuthorize("@ss.hasPermi('customer:companyCoustomer:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoCompanyInfoService.selectCgoCompanyInfoById(id));
        } catch (Exception e) {
            return error("获取企业客户信息失败");
        }
    }

    /**
     * 新增企业客户信息
     */
    @ApiOperation("新增企业客户信息")
    @PreAuthorize("@ss.hasPermi('customer:companyCoustomer:add')")
    @Log(title = "企业客户信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoCompanyInfo cgoCompanyInfo)
    {
        try {
            return toAjax(cgoCompanyInfoService.insertCgoCompanyInfo(cgoCompanyInfo));
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        } catch (Exception e) {
            return error("新增企业客户信息失败");
        }
    }

    /**
     * 修改企业客户信息
     */
    @ApiOperation("修改企业客户信息")
    @PreAuthorize("@ss.hasPermi('customer:companyCoustomer:edit')")
    @Log(title = "企业客户信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoCompanyInfo cgoCompanyInfo)
    {
        try {
            return toAjax(cgoCompanyInfoService.updateCgoCompanyInfo(cgoCompanyInfo));
        }catch (IllegalArgumentException e){
            return error(e.getMessage());
        } catch (Exception e) {
            return error("修改企业客户信息失败");
        }
    }

    /**
     * 删除企业客户信息
     */
    @ApiOperation("删除企业客户信息")
    @PreAuthorize("@ss.hasPermi('customer:companyCoustomer:remove')")
    @Log(title = "企业客户信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoCompanyInfoService.deleteCgoCompanyInfoByIds(ids));
        } catch (Exception e) {
            return error("删除企业客户信息失败");
        }
    }

    /**
     * 模糊搜索企业
     * 支持通过企业名称、联系邮箱、联系电话进行模糊查询
     */
    @ApiOperation("模糊搜索企业")
    @PreAuthorize("@ss.hasPermi('customer:companyCoustomer:list')")
    @GetMapping("/search")
    public AjaxResult searchCompanies(@RequestParam(value = "keyword", required = false) String keyword)
    {
        try {
            startPage();
            CgoCompanyInfo queryParam = new CgoCompanyInfo();
            // 如果传入了关键字，则设置到查询条件中
            // 注意：这里使用同一个关键字匹配companyName、contactEmail、companyPhoneNumber三个字段
            if (keyword != null && !keyword.trim().isEmpty()) {
                queryParam.setCompanyName(keyword);
                queryParam.setContactEmail(keyword);
                queryParam.setCompanyPhoneNumber(keyword);
            }
            List<CgoCompanyInfo> list = cgoCompanyInfoService.searchCompanies(queryParam);
            return success(getDataTable(list));
        } catch (Exception e) {
            return error("搜索企业失败");
        }
    }

}