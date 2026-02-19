package com.ruoyi.cargo.service;

import java.util.List;
import com.ruoyi.cargo.domain.CgoSupplierServiceArea;

/**
 * 供应商服务地区Service接口
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
public interface ICgoSupplierServiceAreaService 
{
    /**
     * 查询供应商服务地区
     * 
     * @param id 供应商服务地区主键
     * @return 供应商服务地区
     */
    public CgoSupplierServiceArea selectCgoSupplierServiceAreaById(Long id);

    /**
     * 查询供应商服务地区列表
     * 
     * @param cgoSupplierServiceArea 供应商服务地区
     * @return 供应商服务地区集合
     */
    public List<CgoSupplierServiceArea> selectCgoSupplierServiceAreaList(CgoSupplierServiceArea cgoSupplierServiceArea);

    /**
     * 新增供应商服务地区
     * 
     * @param cgoSupplierServiceArea 供应商服务地区
     * @return 结果
     */
    public int insertCgoSupplierServiceArea(CgoSupplierServiceArea cgoSupplierServiceArea);

    /**
     * 修改供应商服务地区
     * 
     * @param cgoSupplierServiceArea 供应商服务地区
     * @return 结果
     */
    public int updateCgoSupplierServiceArea(CgoSupplierServiceArea cgoSupplierServiceArea);

    /**
     * 批量删除供应商服务地区
     * 
     * @param ids 需要删除的供应商服务地区主键集合
     * @return 结果
     */
    public int deleteCgoSupplierServiceAreaByIds(Long[] ids);

    /**
     * 删除供应商服务地区信息
     * 
     * @param id 供应商服务地区主键
     * @return 结果
     */
    public int deleteCgoSupplierServiceAreaById(Long id);
}
