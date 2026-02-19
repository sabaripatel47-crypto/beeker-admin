package com.ruoyi.cargo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoSupplierServiceAreaMapper;
import com.ruoyi.cargo.domain.CgoSupplierServiceArea;
import com.ruoyi.cargo.service.ICgoSupplierServiceAreaService;

/**
 * 供应商服务地区Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
@Service
public class CgoSupplierServiceAreaServiceImpl implements ICgoSupplierServiceAreaService 
{
    @Autowired
    private CgoSupplierServiceAreaMapper cgoSupplierServiceAreaMapper;

    /**
     * 查询供应商服务地区
     * 
     * @param id 供应商服务地区主键
     * @return 供应商服务地区
     */
    @Override
    public CgoSupplierServiceArea selectCgoSupplierServiceAreaById(Long id)
    {
        return cgoSupplierServiceAreaMapper.selectCgoSupplierServiceAreaById(id);
    }

    /**
     * 查询供应商服务地区列表
     * 
     * @param cgoSupplierServiceArea 供应商服务地区
     * @return 供应商服务地区
     */
    @Override
    public List<CgoSupplierServiceArea> selectCgoSupplierServiceAreaList(CgoSupplierServiceArea cgoSupplierServiceArea)
    {
        return cgoSupplierServiceAreaMapper.selectCgoSupplierServiceAreaList(cgoSupplierServiceArea);
    }

    /**
     * 新增供应商服务地区
     * 
     * @param cgoSupplierServiceArea 供应商服务地区
     * @return 结果
     */
    @Override
    public int insertCgoSupplierServiceArea(CgoSupplierServiceArea cgoSupplierServiceArea)
    {
        cgoSupplierServiceArea.setCreateTime(DateUtils.getNowDate());
        cgoSupplierServiceArea.setIsDeleted(0);
        return cgoSupplierServiceAreaMapper.insertCgoSupplierServiceArea(cgoSupplierServiceArea);
    }

    /**
     * 修改供应商服务地区
     * 
     * @param cgoSupplierServiceArea 供应商服务地区
     * @return 结果
     */
    @Override
    public int updateCgoSupplierServiceArea(CgoSupplierServiceArea cgoSupplierServiceArea)
    {
        cgoSupplierServiceArea.setUpdateTime(DateUtils.getNowDate());
        return cgoSupplierServiceAreaMapper.updateCgoSupplierServiceArea(cgoSupplierServiceArea);
    }

    /**
     * 批量删除供应商服务地区
     * 
     * @param ids 需要删除的供应商服务地区主键
     * @return 结果
     */
    @Override
    public int deleteCgoSupplierServiceAreaByIds(Long[] ids)
    {
        return cgoSupplierServiceAreaMapper.deleteCgoSupplierServiceAreaByIds(ids);
    }

    /**
     * 删除供应商服务地区信息
     * 
     * @param id 供应商服务地区主键
     * @return 结果
     */
    @Override
    public int deleteCgoSupplierServiceAreaById(Long id)
    {
        return cgoSupplierServiceAreaMapper.deleteCgoSupplierServiceAreaById(id);
    }
}
