package com.ruoyi.cargo.service;

import java.util.List;
import com.ruoyi.cargo.domain.CgoFile;
import org.springframework.web.multipart.MultipartFile;

/**
 * 订单相关文件Service接口
 * 
 * @author ruoyi
 * @date 2025-11-07
 */
public interface ICgoFileService 
{
    /**
     * 查询订单相关文件
     * 
     * @param id 订单相关文件主键
     * @return 订单相关文件
     */
    public CgoFile selectCgoFileById(Long id);

    /**
     * 查询订单相关文件列表
     * 
     * @param cgoFile 订单相关文件
     * @return 订单相关文件集合
     */
    public List<CgoFile> selectCgoFileList(CgoFile cgoFile);

    /**
     * 根据订单ID查询文件列表
     * 
     * @param orderId 订单ID
     * @return 订单相关文件集合
     */
    public List<CgoFile> selectCgoFileListByOrderId(String orderId);

    /**
     * 新增订单相关文件
     * 
     * @param cgoFile 订单相关文件
     * @return 结果
     */
    public int insertCgoFile(CgoFile cgoFile);

    /**
     * 修改订单相关文件
     * 
     * @param cgoFile 订单相关文件
     * @return 结果
     */
    public int updateCgoFile(CgoFile cgoFile);

    /**
     * 批量删除订单相关文件
     * 
     * @param ids 需要删除的订单相关文件主键集合
     * @return 结果
     */
    public int deleteCgoFileByIds(Long[] ids);

    /**
     * 删除订单相关文件信息
     * 
     * @param id 订单相关文件主键
     * @return 结果
     */
    public int deleteCgoFileById(Long id);

    /**
     * 上传文件到COS并保存文件信息
     * 
     * @param file 上传的文件
     * @param orderId 订单ID
     * @param fileType 文件类型
     * @param fileRemark 文件备注
     * @return 文件信息（包含预签名URL）
     */
    public CgoFile uploadFile(MultipartFile file, String orderId, String fileType, String fileRemark);

    /**
     * 获取文件预签名URL
     * 
     * @param id 文件ID
     * @return 预签名URL
     */
    public String getFilePresignedUrl(Long id);

    /**
     * 删除文件（包括COS中的文件和数据库记录）
     * 
     * @param id 文件ID
     * @return 结果
     */
    public int deleteFile(Long id);
}

