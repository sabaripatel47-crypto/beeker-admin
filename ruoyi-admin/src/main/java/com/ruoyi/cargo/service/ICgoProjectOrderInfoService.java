package com.ruoyi.cargo.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.cargo.domain.CgoProjectOrderInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 项目订单信息Service接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface ICgoProjectOrderInfoService 
{
    /**
     * 查询项目订单信息
     * 
     * @param id 项目订单信息主键
     * @return 项目订单信息
     */
    public CgoProjectOrderInfo selectCgoProjectOrderInfoById(Long id);

    /**
     * 根据项目订单号查询项目订单详细信息
     * 
     * @param projectOrderNo 项目订单号
     * @return 项目订单信息
     */
    public CgoProjectOrderInfo selectCgoProjectOrderInfoByOrderNo(String projectOrderNo);

    /**
     * 查询项目订单信息列表
     * 
     * @param cgoProjectOrderInfo 项目订单信息
     * @return 项目订单信息集合
     */
    public List<CgoProjectOrderInfo> selectCgoProjectOrderInfoList(CgoProjectOrderInfo cgoProjectOrderInfo);

    /**
     * 新增项目订单信息
     * 
     * @param cgoProjectOrderInfo 项目订单信息
     * @return 结果
     */
    public int insertCgoProjectOrderInfo(CgoProjectOrderInfo cgoProjectOrderInfo);

    /**
     * 修改项目订单信息
     * 
     * @param cgoProjectOrderInfo 项目订单信息
     * @return 结果
     */
    public int updateCgoProjectOrderInfo(CgoProjectOrderInfo cgoProjectOrderInfo);

    /**
     * 批量删除项目订单信息
     * 
     * @param ids 需要删除的项目订单信息主键集合
     * @return 结果
     */
    public int deleteCgoProjectOrderInfoByIds(Long[] ids);

    /**
     * 删除项目订单信息信息
     * 
     * @param id 项目订单信息主键
     * @return 结果
     */
    public int deleteCgoProjectOrderInfoById(Long id);
    
    /**
     * 项目附件上传
     * 
     * @param file 上传的文件
     * @param fileRemark 文件备注
     * @return 上传结果信息
     */
    public Map<String, Object> uploadProjectFile(MultipartFile file, String fileRemark);
    
    /**
     * 项目附件下载
     * 
     * @param fileName 文件名
     * @return 文件路径
     */
    public String downloadProjectFile(String fileName);

    /**
     * 模糊匹配订单号查询订单列表
     * 
     * @param orderNoKeyword 订单号关键词（模糊匹配）
     * @return 项目订单信息集合
     */
    public List<CgoProjectOrderInfo> selectCgoProjectOrderInfoByOrderNoLike(String orderNoKeyword);
}
