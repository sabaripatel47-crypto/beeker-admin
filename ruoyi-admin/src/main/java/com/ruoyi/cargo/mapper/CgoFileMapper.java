package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoFile;

/**
 * 订单相关文件Mapper接口
 * 
 * @author ruoyi
 * @date 2025-11-07
 */
public interface CgoFileMapper 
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
     * 删除订单相关文件
     * 
     * @param id 订单相关文件主键
     * @return 结果
     */
    public int deleteCgoFileById(Long id);

    /**
     * 批量删除订单相关文件
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoFileByIds(Long[] ids);
}

