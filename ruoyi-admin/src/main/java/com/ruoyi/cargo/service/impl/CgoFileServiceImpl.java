package com.ruoyi.cargo.service.impl;

import java.util.List;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.cargo.mapper.CgoFileMapper;
import com.ruoyi.cargo.domain.CgoFile;
import com.ruoyi.cargo.service.ICgoFileService;
import com.ruoyi.cargo.service.CosService;

/**
 * 订单相关文件Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-11-07
 */
@Service
public class CgoFileServiceImpl implements ICgoFileService 
{
    private static final Logger log = LoggerFactory.getLogger(CgoFileServiceImpl.class);

    @Autowired
    private CgoFileMapper cgoFileMapper;

    @Autowired
    private CosService cosService;

    /** 允许的文件类型 */
    private static final Set<String> ALLOWED_EXTENSIONS = new HashSet<>(Arrays.asList(
        "pdf", "doc", "docx", "xls", "xlsx", "jpg", "jpeg", "png", "webp", "zip", "rar"
    ));

    /** 最大文件大小 50MB */
    private static final long MAX_FILE_SIZE = 50 * 1024 * 1024L;

    /**
     * 查询订单相关文件
     * 
     * @param id 订单相关文件主键
     * @return 订单相关文件
     */
    @Override
    public CgoFile selectCgoFileById(Long id)
    {
        return cgoFileMapper.selectCgoFileById(id);
    }

    /**
     * 查询订单相关文件列表
     * 
     * @param cgoFile 订单相关文件
     * @return 订单相关文件
     */
    @Override
    public List<CgoFile> selectCgoFileList(CgoFile cgoFile)
    {
        return cgoFileMapper.selectCgoFileList(cgoFile);
    }

    /**
     * 根据订单ID查询文件列表
     * 
     * @param orderId 订单ID
     * @return 订单相关文件集合
     */
    @Override
    public List<CgoFile> selectCgoFileListByOrderId(String orderId)
    {
        return cgoFileMapper.selectCgoFileListByOrderId(orderId);
    }

    /**
     * 新增订单相关文件
     * 
     * @param cgoFile 订单相关文件
     * @return 结果
     */
    @Override
    public int insertCgoFile(CgoFile cgoFile)
    {
        cgoFile.setCreateTime(DateUtils.getNowDate());
        cgoFile.setIsDeleted(0);
        return cgoFileMapper.insertCgoFile(cgoFile);
    }

    /**
     * 修改订单相关文件
     * 
     * @param cgoFile 订单相关文件
     * @return 结果
     */
    @Override
    public int updateCgoFile(CgoFile cgoFile)
    {
        cgoFile.setUpdateTime(DateUtils.getNowDate());
        return cgoFileMapper.updateCgoFile(cgoFile);
    }

    /**
     * 批量删除订单相关文件
     * 
     * @param ids 需要删除的订单相关文件主键
     * @return 结果
     */
    @Override
    public int deleteCgoFileByIds(Long[] ids)
    {
        // 先删除COS中的文件
        for (Long id : ids)
        {
            CgoFile file = cgoFileMapper.selectCgoFileById(id);
            if (file != null && StringUtils.isNotEmpty(file.getFileKey()))
            {
                try
                {
                    cosService.deleteFile(file.getFileKey());
                }
                catch (Exception e)
                {
                    // 记录日志，但不影响删除流程
                     log.error("删除COS文件失败，fileKey: {}", file.getFileKey(), e);
                }
            }
        }
        return cgoFileMapper.deleteCgoFileByIds(ids);
    }

    /**
     * 删除订单相关文件信息
     * 
     * @param id 订单相关文件主键
     * @return 结果
     */
    @Override
    public int deleteCgoFileById(Long id)
    {
        return deleteFile(id);
    }

    /**
     * 上传文件到COS并保存文件信息
     * 
     * @param file 上传的文件
     * @param orderId 订单ID
     * @param fileType 文件类型
     * @param fileRemark 文件备注
     * @return 文件信息（包含预签名URL）
     */
    @Override
    public CgoFile uploadFile(MultipartFile file, String orderId, String fileType, String fileRemark)
    {
        // 验证文件
        validateFile(file);

        // 获取文件扩展名
        String originalFilename = file.getOriginalFilename();
        String fileExtension = "";
        if (StringUtils.isNotEmpty(originalFilename) && originalFilename.contains("."))
        {
            fileExtension = originalFilename.substring(originalFilename.lastIndexOf(".") + 1).toLowerCase();
        }

        // 上传到COS
        String folder = "cargo/files"; // 文件存储文件夹
        if (StringUtils.isNotEmpty(orderId))
        {
            folder = "cargo/files/" + orderId;
        }
        String fileKey = cosService.uploadFile(file, folder);

        // 保存文件信息到数据库
        CgoFile cgoFile = new CgoFile();
        cgoFile.setOrderId(orderId);
        cgoFile.setFileType(fileType);
        cgoFile.setFileName(originalFilename);
        cgoFile.setFileKey(fileKey);
        cgoFile.setFileSize(file.getSize());
        cgoFile.setFileFormat(fileExtension);
        cgoFile.setFileRemark(fileRemark);
        
        // 设置操作员ID
        try
        {
            Long userId = SecurityUtils.getUserId();
            cgoFile.setOperatorId(String.valueOf(userId));
        }
        catch (Exception e)
        {
            // 如果获取用户ID失败，则不设置operator_id
        }

        cgoFile.setCreateTime(DateUtils.getNowDate());
        cgoFile.setIsDeleted(0);

        int result = cgoFileMapper.insertCgoFile(cgoFile);
        if (result > 0)
        {
            // 注意：预签名URL不保存到数据库，每次需要时重新生成
            return cgoFile;
        }
        else
        {
            // 如果数据库保存失败，删除COS中的文件
            try
            {
                cosService.deleteFile(fileKey);
            }
            catch (Exception e)
            {
                // 记录日志
                log.error("删除COS文件失败，fileKey: {}", fileKey, e);
            }
            throw new RuntimeException("保存文件信息失败");
        }
    }

    /**
     * 获取文件预签名URL
     * 
     * @param id 文件ID
     * @return 预签名URL
     */
    @Override
    public String getFilePresignedUrl(Long id)
    {
        CgoFile cgoFile = cgoFileMapper.selectCgoFileById(id);
        if (cgoFile == null)
        {
            throw new RuntimeException("文件不存在");
        }

        if (StringUtils.isEmpty(cgoFile.getFileKey()))
        {
            throw new RuntimeException("文件key为空");
        }

        return cosService.generatePresignedUrl(cgoFile.getFileKey());
    }

    /**
     * 删除文件（包括COS中的文件和数据库记录）
     * 
     * @param id 文件ID
     * @return 结果
     */
    @Override
    public int deleteFile(Long id)
    {
        CgoFile file = cgoFileMapper.selectCgoFileById(id);
        if (file == null)
        {
            return 0;
        }

        // 删除COS中的文件
        if (StringUtils.isNotEmpty(file.getFileKey()))
        {
            try
            {
                cosService.deleteFile(file.getFileKey());
            }
            catch (Exception e)
            {
                // 记录日志，但不影响删除流程
                // log.error("删除COS文件失败，fileKey: {}", file.getFileKey(), e);
            }
        }

        // 删除数据库记录
        return cgoFileMapper.deleteCgoFileById(id);
    }

    /**
     * 验证文件
     * 
     * @param file 文件
     */
    private void validateFile(MultipartFile file)
    {
        if (file == null || file.isEmpty())
        {
            throw new RuntimeException("上传文件不能为空");
        }

        // 检查文件大小
        if (file.getSize() > MAX_FILE_SIZE)
        {
            throw new RuntimeException("文件大小不能超过50MB");
        }

        // 检查文件类型
        String originalFilename = file.getOriginalFilename();
        if (StringUtils.isEmpty(originalFilename))
        {
            throw new RuntimeException("文件名不能为空");
        }

        String fileExtension = "";
        if (originalFilename.contains("."))
        {
            fileExtension = originalFilename.substring(originalFilename.lastIndexOf(".") + 1).toLowerCase();
        }

        if (StringUtils.isEmpty(fileExtension) || !ALLOWED_EXTENSIONS.contains(fileExtension))
        {
            throw new RuntimeException("不支持的文件类型，仅支持：PDF、Excel、Word、图片（jpg/png/jpeg/webp）、ZIP、RAR");
        }
    }
}

