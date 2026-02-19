package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoSupplierAreaInfo;

/**
 * 供应商服务地区信息Mapper接口
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
public interface CgoSupplierAreaInfoMapper 
{
    /**
     * 查询供应商服务地区信息
     * 
     * @param id 供应商服务地区信息主键
     * @return 供应商服务地区信息
     */
    public CgoSupplierAreaInfo selectCgoSupplierAreaInfoById(Long id);

    /**
     * 查询供应商服务地区信息列表
     * 
     * @param cgoSupplierAreaInfo 供应商服务地区信息
     * @return 供应商服务地区信息集合
     */
    public List<CgoSupplierAreaInfo> selectCgoSupplierAreaInfoList(CgoSupplierAreaInfo cgoSupplierAreaInfo);

    /**
     * 根据供应商ID查询服务地区信息列表
     * 
     * @param supplierId 供应商ID
     * @return 供应商服务地区信息集合
     */
    public List<CgoSupplierAreaInfo> selectCgoSupplierAreaInfoBySupplierId(Long supplierId);

    /**
     * 根据多个供应商ID批量查询服务地区信息列表
     * 
     * @param supplierIds 供应商ID列表
     * @return 供应商服务地区信息集合
     */
    public List<CgoSupplierAreaInfo> selectCgoSupplierAreaInfoBySupplierIds(List<Long> supplierIds);

    /**
     * 新增供应商服务地区信息
     * 
     * @param cgoSupplierAreaInfo 供应商服务地区信息
     * @return 结果
     */
    public int insertCgoSupplierAreaInfo(CgoSupplierAreaInfo cgoSupplierAreaInfo);

    /**
     * 修改供应商服务地区信息
     * 
     * @param cgoSupplierAreaInfo 供应商服务地区信息
     * @return 结果
     */
    public int updateCgoSupplierAreaInfo(CgoSupplierAreaInfo cgoSupplierAreaInfo);

    /**
     * 删除供应商服务地区信息
     * 
     * @param id 供应商服务地区信息主键
     * @return 结果
     */
    public int deleteCgoSupplierAreaInfoById(Long id);

    /**
     * 根据供应商ID删除服务地区信息
     * 
     * @param supplierId 供应商ID
     * @return 结果
     */
    public int deleteCgoSupplierAreaInfoBySupplierId(Long supplierId);

    /**
     * 批量删除供应商服务地区信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoSupplierAreaInfoByIds(Long[] ids);
}
