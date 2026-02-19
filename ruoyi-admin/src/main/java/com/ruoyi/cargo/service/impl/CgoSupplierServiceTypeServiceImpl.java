package com.ruoyi.cargo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoSupplierServiceTypeMapper;
import com.ruoyi.cargo.domain.CgoSupplierServiceType;
import com.ruoyi.cargo.service.ICgoSupplierServiceTypeService;

/**
 * 供应商服务类型Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
@Service
public class CgoSupplierServiceTypeServiceImpl implements ICgoSupplierServiceTypeService 
{
    @Autowired
    private CgoSupplierServiceTypeMapper cgoSupplierServiceTypeMapper;

    /**
     * 查询供应商服务类型
     * 
     * @param id 供应商服务类型主键
     * @return 供应商服务类型
     */
    @Override
    public CgoSupplierServiceType selectCgoSupplierServiceTypeById(Long id)
    {
        return cgoSupplierServiceTypeMapper.selectCgoSupplierServiceTypeById(id);
    }

    /**
     * 查询供应商服务类型列表
     * 
     * @param cgoSupplierServiceType 供应商服务类型
     * @return 供应商服务类型
     */
    @Override
    public List<CgoSupplierServiceType> selectCgoSupplierServiceTypeList(CgoSupplierServiceType cgoSupplierServiceType)
    {
        return cgoSupplierServiceTypeMapper.selectCgoSupplierServiceTypeList(cgoSupplierServiceType);
    }

    /**
     * 新增供应商服务类型
     * 
     * @param cgoSupplierServiceType 供应商服务类型
     * @return 结果
     */
    @Override
    public int insertCgoSupplierServiceType(CgoSupplierServiceType cgoSupplierServiceType)
    {
        cgoSupplierServiceType.setCreateTime(DateUtils.getNowDate());
        cgoSupplierServiceType.setIsDeleted(0);
        return cgoSupplierServiceTypeMapper.insertCgoSupplierServiceType(cgoSupplierServiceType);
    }

    /**
     * 修改供应商服务类型
     * 
     * @param cgoSupplierServiceType 供应商服务类型
     * @return 结果
     */
    @Override
    public int updateCgoSupplierServiceType(CgoSupplierServiceType cgoSupplierServiceType)
    {
        cgoSupplierServiceType.setUpdateTime(DateUtils.getNowDate());
        return cgoSupplierServiceTypeMapper.updateCgoSupplierServiceType(cgoSupplierServiceType);
    }

    /**
     * 批量删除供应商服务类型
     * 
     * @param ids 需要删除的供应商服务类型主键
     * @return 结果
     */
    @Override
    public int deleteCgoSupplierServiceTypeByIds(Long[] ids)
    {
        return cgoSupplierServiceTypeMapper.deleteCgoSupplierServiceTypeByIds(ids);
    }

    /**
     * 删除供应商服务类型信息
     * 
     * @param id 供应商服务类型主键
     * @return 结果
     */
    @Override
    public int deleteCgoSupplierServiceTypeById(Long id)
    {
        return cgoSupplierServiceTypeMapper.deleteCgoSupplierServiceTypeById(id);
    }
}
