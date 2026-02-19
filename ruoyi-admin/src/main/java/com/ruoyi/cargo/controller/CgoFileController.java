package com.ruoyi.cargo.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.cargo.domain.CgoFile;
import com.ruoyi.cargo.service.ICgoFileService;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

/**
 * 订单相关文件Controller
 * 
 * @author ruoyi
 * @date 2025-11-07
 */
@Api(tags = "订单文件管理")
@RestController
@RequestMapping("/cargo/file")
public class CgoFileController extends BaseController
{
    @Autowired
    private ICgoFileService cgoFileService;

    /**
     * 查询订单相关文件列表
     */
    @ApiOperation("查询订单相关文件列表")
    @PreAuthorize("@ss.hasPermi('cargo:file:list')")
    @GetMapping("/list")
    public TableDataInfo list(CgoFile cgoFile)
    {
        try {
            // 所有登录用户都可以查询文件列表
            startPage();
            List<CgoFile> list = cgoFileService.selectCgoFileList(cgoFile);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询订单相关文件列表失败", e);
            TableDataInfo tableDataInfo = new TableDataInfo();
            tableDataInfo.setCode(500);
            tableDataInfo.setMsg("查询失败，请联系管理员");
            return tableDataInfo;
        }
    }

    /**
     * 根据订单ID查询文件列表
     */
    @ApiOperation("根据订单ID查询文件列表")
    @PreAuthorize("@ss.hasPermi('cargo:file:query')")
    @GetMapping("/listByOrderId")
    public AjaxResult listByOrderId(@ApiParam("订单ID") @RequestParam String orderId)
    {
        try {
            // 所有登录用户都可以查询文件列表
            List<CgoFile> list = cgoFileService.selectCgoFileListByOrderId(orderId);
            return success(list);
        } catch (Exception e) {
            logger.error("根据订单ID查询文件列表失败", e);
            return error("查询失败，请联系管理员");
        }
    }

    /**
     * 获取订单相关文件详细信息
     */
    @ApiOperation("获取订单相关文件详细信息")
    @PreAuthorize("@ss.hasPermi('cargo:file:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@ApiParam("文件ID") @PathVariable("id") Long id)
    {
        try {
            // 所有登录用户都可以查看文件信息
            CgoFile cgoFile = cgoFileService.selectCgoFileById(id);
            if (cgoFile != null)
            {
                // 生成预签名URL
                try
                {
                    String presignedUrl = cgoFileService.getFilePresignedUrl(id);
                    cgoFile.setFileKey(presignedUrl); // 临时使用fileKey字段返回预签名URL
                }
                catch (Exception e)
                {
                    // 如果生成预签名URL失败，不返回URL
                    logger.error("生成预签名URL失败", e);
                }
            }
            return success(cgoFile);
        } catch (Exception e) {
            logger.error("获取订单相关文件详情失败", e);
            return error("获取详情失败，请联系管理员");
        }
    }

    /**
     * 上传文件
     * 权限：admin或finance可以上传
     */
    @ApiOperation("上传文件")
    @PreAuthorize("@ss.hasPermi('cargo:file:upload')")
    @Log(title = "订单文件", businessType = BusinessType.INSERT)
    @PostMapping("/upload")
    public AjaxResult upload(
            @ApiParam("订单类型") @RequestParam("orderType") Integer orderType,
            @ApiParam("文件") @RequestParam("file") MultipartFile file,
            @ApiParam("订单ID") @RequestParam(required = false) String orderId,
            @ApiParam("文件类型") @RequestParam(required = false) String fileType,
            @ApiParam("文件备注") @RequestParam(required = false) String fileRemark)
    {
        try {
            // 检查权限：如果orderType为0表示集卡或散货订单，只有admin或finance可以上传
            if (orderType == 0 && !hasUploadPermission())
            {
                return error("无上传文件权限");
            }

            try
            {
                CgoFile cgoFile = cgoFileService.uploadFile(file, orderId, fileType, fileRemark);
                
                // 生成预签名URL
                String presignedUrl = cgoFileService.getFilePresignedUrl(cgoFile.getId());
                
                AjaxResult result = success("文件上传成功");
                result.put("file", cgoFile);
                result.put("presignedUrl", presignedUrl);
                return result;
            }
            catch (Exception e)
            {
                logger.error("文件上传失败", e);
                return error("文件上传失败");
            }
        } catch (Exception e) {
            logger.error("文件上传处理异常", e);
            return error("文件上传处理异常，请联系管理员");
        }
    }

    /**
     * 获取文件预签名URL（用于下载）
     * 权限：admin、finance、company都可以下载
     */
    @ApiOperation("获取文件预签名URL")
    @PreAuthorize("@ss.hasPermi('cargo:file:url')")
    @GetMapping("/presignedUrl/{id}")
    public AjaxResult getPresignedUrl(@ApiParam("文件ID") @PathVariable("id") Long id)
    {
        try {
            // 所有登录用户都可以下载文件
            try
            {
                String presignedUrl = cgoFileService.getFilePresignedUrl(id);
                return success(presignedUrl);
            }
            catch (Exception e)
            {
                logger.error("获取文件访问链接失败", e);
                return error("获取文件访问链接失败");
            }
        } catch (Exception e) {
            logger.error("获取文件预签名URL处理异常", e);
            return error("获取文件预签名URL处理异常，请联系管理员");
        }
    }

    /**
     * 删除订单相关文件
     * 权限：admin或finance可以删除
     */
    @ApiOperation("删除订单相关文件")
    @PreAuthorize("@ss.hasPermi('cargo:file:remove')")
    @Log(title = "订单文件", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@ApiParam("文件ID数组") @PathVariable Long[] ids)
    {
        try {
            // 检查权限：只有admin或finance可以删除
            if (!hasUploadPermission())
            {
                return error("没有删除文件的权限，只有管理员或财务员可以删除文件");
            }

            return toAjax(cgoFileService.deleteCgoFileByIds(ids));
        } catch (Exception e) {
            logger.error("删除订单相关文件失败", e);
            return error("删除失败，请联系管理员");
        }
    }

    /**
     * 检查是否有上传权限
     * admin或finance可以上传和删除
     * 
     * @return 是否有权限
     */
    private boolean hasUploadPermission()
    {
        try
        {
            // 获取当前用户的角色
            List<com.ruoyi.common.core.domain.entity.SysRole> roles = SecurityUtils.getLoginUser().getUser().getRoles();
            if (roles != null && !roles.isEmpty())
            {
                for (com.ruoyi.common.core.domain.entity.SysRole role : roles)
                {
                    String roleKey = role.getRoleKey();
                    if ("admin".equals(roleKey) || "finance".equals(roleKey))
                    {
                        return true;
                    }
                }
            }
            return false;
        }
        catch (Exception e)
        {
            return false;
        }
    }
}