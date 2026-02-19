package com.ruoyi.cargo.service;

import java.util.List;
import com.ruoyi.cargo.domain.CgoTruckLevelCoefficient;

/**
 * 客户级别与利润系数Service接口
 * 
 * @author A1
 * @date 2025-09-20
 */
public interface ICgoTruckLevelCoefficientService 
{
    /**
     * 查询客户级别与利润系数
     * 
     * @param id 客户级别与利润系数主键
     * @return 客户级别与利润系数
     */
    public CgoTruckLevelCoefficient selectCgoTruckLevelCoefficientById(Long id);

    /**
     * 查询客户级别与利润系数列表
     * 
     * @param cgoTruckLevelCoefficient 客户级别与利润系数
     * @return 客户级别与利润系数集合
     */
    public List<CgoTruckLevelCoefficient> selectCgoTruckLevelCoefficientList(CgoTruckLevelCoefficient cgoTruckLevelCoefficient);

    /**
     * 新增客户级别与利润系数
     * 
     * @param cgoTruckLevelCoefficient 客户级别与利润系数
     * @return 结果
     */
    public int insertCgoTruckLevelCoefficient(CgoTruckLevelCoefficient cgoTruckLevelCoefficient);

    /**
     * 修改客户级别与利润系数
     * 
     * @param cgoTruckLevelCoefficient 客户级别与利润系数
     * @return 结果
     */
    public int updateCgoTruckLevelCoefficient(CgoTruckLevelCoefficient cgoTruckLevelCoefficient);

    /**
     * 批量删除客户级别与利润系数
     * 
     * @param ids 需要删除的客户级别与利润系数主键集合
     * @return 结果
     */
    public int deleteCgoTruckLevelCoefficientByIds(Long[] ids);

    /**
     * 删除客户级别与利润系数信息
     * 
     * @param id 客户级别与利润系数主键
     * @return 结果
     */
    public int deleteCgoTruckLevelCoefficientById(Long id);
}
