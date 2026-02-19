package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoSupplierServiceType;

/**
 * 供应商服务类型Mapper接口
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
public interface CgoSupplierServiceTypeMapper 
{
    /**
     * 查询供应商服务类型
     * 
     * @param id 供应商服务类型主键
     * @return 供应商服务类型
     */
    public CgoSupplierServiceType selectCgoSupplierServiceTypeById(Long id);

    /**
     * 查询供应商服务类型列表
     * 
     * @param cgoSupplierServiceType 供应商服务类型
     * @return 供应商服务类型集合
     */
    public List<CgoSupplierServiceType> selectCgoSupplierServiceTypeList(CgoSupplierServiceType cgoSupplierServiceType);

    /**
     * 新增供应商服务类型
     * 
     * @param cgoSupplierServiceType 供应商服务类型
     * @return 结果
     */
    public int insertCgoSupplierServiceType(CgoSupplierServiceType cgoSupplierServiceType);

    /**
     * 修改供应商服务类型
     * 
     * @param cgoSupplierServiceType 供应商服务类型
     * @return 结果
     */
    public int updateCgoSupplierServiceType(CgoSupplierServiceType cgoSupplierServiceType);

    /**
     * 删除供应商服务类型
     * 
     * @param id 供应商服务类型主键
     * @return 结果
     */
    public int deleteCgoSupplierServiceTypeById(Long id);

    /**
     * 批量删除供应商服务类型
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoSupplierServiceTypeByIds(Long[] ids);
}
