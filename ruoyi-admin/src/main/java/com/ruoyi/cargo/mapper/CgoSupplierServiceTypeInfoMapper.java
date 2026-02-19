package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoSupplierServiceTypeInfo;

/**
 * 供应商服务类型信息Mapper接口
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
public interface CgoSupplierServiceTypeInfoMapper 
{
    /**
     * 查询供应商服务类型信息
     * 
     * @param id 供应商服务类型信息主键
     * @return 供应商服务类型信息
     */
    public CgoSupplierServiceTypeInfo selectCgoSupplierServiceTypeInfoById(Long id);

    /**
     * 查询供应商服务类型信息列表
     * 
     * @param cgoSupplierServiceTypeInfo 供应商服务类型信息
     * @return 供应商服务类型信息集合
     */
    public List<CgoSupplierServiceTypeInfo> selectCgoSupplierServiceTypeInfoList(CgoSupplierServiceTypeInfo cgoSupplierServiceTypeInfo);

    /**
     * 根据供应商ID查询服务类型信息列表
     * 
     * @param supplierId 供应商ID
     * @return 供应商服务类型信息集合
     */
    public List<CgoSupplierServiceTypeInfo> selectCgoSupplierServiceTypeInfoBySupplierId(Long supplierId);

    /**
     * 根据多个供应商ID批量查询服务类型信息列表
     * 
     * @param supplierIds 供应商ID列表
     * @return 供应商服务类型信息集合
     */
    public List<CgoSupplierServiceTypeInfo> selectCgoSupplierServiceTypeInfoBySupplierIds(List<Long> supplierIds);

    /**
     * 新增供应商服务类型信息
     * 
     * @param cgoSupplierServiceTypeInfo 供应商服务类型信息
     * @return 结果
     */
    public int insertCgoSupplierServiceTypeInfo(CgoSupplierServiceTypeInfo cgoSupplierServiceTypeInfo);

    /**
     * 修改供应商服务类型信息
     * 
     * @param cgoSupplierServiceTypeInfo 供应商服务类型信息
     * @return 结果
     */
    public int updateCgoSupplierServiceTypeInfo(CgoSupplierServiceTypeInfo cgoSupplierServiceTypeInfo);

    /**
     * 删除供应商服务类型信息
     * 
     * @param id 供应商服务类型信息主键
     * @return 结果
     */
    public int deleteCgoSupplierServiceTypeInfoById(Long id);

    /**
     * 根据供应商ID删除服务类型信息
     * 
     * @param supplierId 供应商ID
     * @return 结果
     */
    public int deleteCgoSupplierServiceTypeInfoBySupplierId(Long supplierId);

    /**
     * 批量删除供应商服务类型信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoSupplierServiceTypeInfoByIds(Long[] ids);
}
