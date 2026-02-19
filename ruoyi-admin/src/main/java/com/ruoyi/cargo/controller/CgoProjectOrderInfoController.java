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
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.cargo.domain.CgoProjectOrderInfo;
import com.ruoyi.cargo.service.ICgoProjectOrderInfoService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.util.Map;

/**
 * 项目订单信息Controller
 * 
 * @author A1
 * @date 2025-01-24
 */
@Api(tags = "项目订单管理")
@RestController
@RequestMapping("/cargo/projectOrder")
public class CgoProjectOrderInfoController extends BaseController
{
    @Autowired
    private ICgoProjectOrderInfoService cgoProjectOrderInfoService;

    /**
     * 查询项目订单信息列表
     */
    @ApiOperation("查询项目订单信息列表")
    @PreAuthorize("@ss.hasPermi('cargo:projectOrder:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoProjectOrderInfo cgoProjectOrderInfo)
    {
        try {
            // 不在Controller中调用startPage()，由Service方法内部调用，确保分页信息正确
            List<CgoProjectOrderInfo> list = cgoProjectOrderInfoService.selectCgoProjectOrderInfoList(cgoProjectOrderInfo);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询项目订单信息列表失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 导出项目订单信息列表
     */
    @ApiOperation("导出项目订单信息列表")
    @PreAuthorize("@ss.hasPermi('cargo:projectOrder:export')")
    @Log(title = "项目订单信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CgoProjectOrderInfo cgoProjectOrderInfo)
    {
        try {
            List<CgoProjectOrderInfo> list = cgoProjectOrderInfoService.selectCgoProjectOrderInfoList(cgoProjectOrderInfo);
            ExcelUtil<CgoProjectOrderInfo> util = new ExcelUtil<CgoProjectOrderInfo>(CgoProjectOrderInfo.class);
            util.exportExcel(response, list, "项目订单信息数据");
        } catch (Exception e) {
            logger.error("导出项目订单信息列表失败", e);
        }
    }

    /**
     * 获取项目订单信息详细信息
     */
    @ApiOperation("获取项目订单信息详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:projectOrder:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        try {
            return success(cgoProjectOrderInfoService.selectCgoProjectOrderInfoById(id));
        } catch (Exception e) {
            logger.error("获取项目订单信息详情失败", e);
            return error("获取详情失败，请联系管理员");
        }
    }

    /**
     * 根据项目订单号查询项目订单详细信息
     */
    @ApiOperation("根据项目订单号查询项目订单详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:projectOrder:query')")
    @GetMapping("/getByOrderNo/{projectOrderNo}")
    public AjaxResult getInfoByOrderNo(@PathVariable("projectOrderNo") String projectOrderNo)
    {
        try {
            if (projectOrderNo == null || projectOrderNo.trim().isEmpty()) {
                return error("项目订单号不能为空");
            }
            
            CgoProjectOrderInfo orderInfo = cgoProjectOrderInfoService.selectCgoProjectOrderInfoByOrderNo(projectOrderNo);
            
            if (orderInfo == null) {
                return error("未找到项目订单，订单号：" + projectOrderNo);
            }
            
            return success(orderInfo);
        } catch (Exception e) {
            logger.error("根据项目订单号查询项目订单详细信息失败", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 新增项目订单信息
     */
    @ApiOperation("新增项目订单信息")
    @PreAuthorize("@ss.hasPermi('cargo:projectOrder:add')")
    @Log(title = "项目订单信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CgoProjectOrderInfo cgoProjectOrderInfo)
    {
        try {
            return toAjax(cgoProjectOrderInfoService.insertCgoProjectOrderInfo(cgoProjectOrderInfo));
        } catch (Exception e) {
            logger.error("新增项目订单信息失败", e);
            return error("新增失败，请联系管理员");
        }
    }

    /**
     * 修改项目订单信息
     */
    @ApiOperation("修改项目订单信息")
    @PreAuthorize("@ss.hasPermi('cargo:projectOrder:edit')")
    @Log(title = "项目订单信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CgoProjectOrderInfo cgoProjectOrderInfo)
    {
        try {
            return toAjax(cgoProjectOrderInfoService.updateCgoProjectOrderInfo(cgoProjectOrderInfo));
        } catch (Exception e) {
            logger.error("修改项目订单信息失败", e);
            return error("修改失败，请联系管理员");
        }
    }

    /**
     * 删除项目订单信息
     */
    @ApiOperation("删除项目订单信息")
    @PreAuthorize("@ss.hasPermi('cargo:projectOrder:remove')")
    @Log(title = "项目订单信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        try {
            return toAjax(cgoProjectOrderInfoService.deleteCgoProjectOrderInfoByIds(ids));
        } catch (Exception e) {
            logger.error("删除项目订单信息失败", e);
            return error("删除失败，请联系管理员");
        }
    }
    
    /**
     * 项目附件上传
     */
    @ApiOperation("项目附件上传")
    @PreAuthorize("@ss.hasPermi('cargo:projectOrder:upload')")
    @Log(title = "项目附件上传", businessType = BusinessType.INSERT)
    @PostMapping("/upload")
    public AjaxResult uploadFile(@RequestParam("file") MultipartFile file,
                                @RequestParam(value = "fileRemark", required = false) String fileRemark)
    {
        try {
            Map<String, Object> result = cgoProjectOrderInfoService.uploadProjectFile(file, fileRemark);
            
            if ((Boolean) result.get("success")) {
                AjaxResult ajax = AjaxResult.success((String) result.get("message"));
                ajax.put("url", result.get("url"));
                ajax.put("fileName", result.get("fileName"));
                ajax.put("originalFilename", result.get("originalFilename"));
                ajax.put("fileSize", result.get("fileSize"));
                ajax.put("fileFormat", result.get("fileFormat"));
                ajax.put("fileRemark", result.get("fileRemark"));
                return ajax;
            } else {
                return error((String) result.get("message"));
            }
        } catch (Exception e) {
            logger.error("项目附件上传失败", e);
            return error("上传失败，请联系管理员");
        }
    }
    
    /**
     * 项目附件下载
     */
    @ApiOperation("项目附件下载")
    @PreAuthorize("@ss.hasPermi('cargo:projectOrder:download')")
    @GetMapping("/download")
    public void downloadFile(@RequestParam("fileName") String fileName, HttpServletResponse response)
    {
        try {
            String filePath = cgoProjectOrderInfoService.downloadProjectFile(fileName);
            
            if (filePath == null) {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            
            File file = new File(filePath);
            
            // 设置响应头
            response.setContentType("application/octet-stream");
            response.setHeader("Content-Disposition", "attachment; filename=" + fileName);
            
            // 读取文件并写入响应
            FileInputStream fis = new FileInputStream(file);
            OutputStream os = response.getOutputStream();
            byte[] buffer = new byte[1024];
            int len;
            while ((len = fis.read(buffer)) != -1) {
                os.write(buffer, 0, len);
            }
            fis.close();
            os.close();
        } catch (Exception e) {
            logger.error("文件下载失败", e);
        }
    }

    /**
     * 模糊匹配订单号查询订单列表
     */
    @ApiOperation("模糊匹配订单号查询订单列表")
    @PreAuthorize("@ss.hasPermi('cargo:projectOrder:list')")
    @GetMapping("/searchByOrderNo")
    public TableDataInfo searchByOrderNo(@RequestParam("orderNoKeyword") String orderNoKeyword)
    {
        try {
            startPage();
            List<CgoProjectOrderInfo> list = cgoProjectOrderInfoService.selectCgoProjectOrderInfoByOrderNoLike(orderNoKeyword);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("模糊匹配订单号查询订单列表失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }
}