package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoTruckLevelCoefficient;

/**
 * 客户级别与利润系数Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoTruckLevelCoefficientMapper 
{
    /**
     * 查询客户级别与利润系数
     * 
     * @param id 客户级别与利润系数主键
     * @return 客户级别与利润系数
     */
    public CgoTruckLevelCoefficient selectCgoTruckLevelCoefficientById(Long id);

    /**
     * 根据等级代码查询客户级别与利润系数
     * 
     * @param levelCode 等级代码
     * @return 客户级别与利润系数
     */
    public CgoTruckLevelCoefficient selectCgoTruckLevelCoefficientByLevelCode(String levelCode);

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
     * 删除客户级别与利润系数
     * 
     * @param id 客户级别与利润系数主键
     * @return 结果
     */
    public int deleteCgoTruckLevelCoefficientById(Long id);

    /**
     * 批量删除客户级别与利润系数
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoTruckLevelCoefficientByIds(Long[] ids);
}