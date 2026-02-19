package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoTruckKmCoefficient;

/**
 * 公里系数规则Mapper接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface CgoTruckKmCoefficientMapper 
{
    /**
     * 查询公里系数规则
     * 
     * @param id 公里系数规则主键
     * @return 公里系数规则
     */
    public CgoTruckKmCoefficient selectCgoTruckKmCoefficientById(Long id);

    /**
     * 查询公里系数规则列表
     * 
     * @param cgoTruckKmCoefficient 公里系数规则
     * @return 公里系数规则集合
     */
    public List<CgoTruckKmCoefficient> selectCgoTruckKmCoefficientList(CgoTruckKmCoefficient cgoTruckKmCoefficient);

    /**
     * 新增公里系数规则
     * 
     * @param cgoTruckKmCoefficient 公里系数规则
     * @return 结果
     */
    public int insertCgoTruckKmCoefficient(CgoTruckKmCoefficient cgoTruckKmCoefficient);

    /**
     * 修改公里系数规则
     * 
     * @param cgoTruckKmCoefficient 公里系数规则
     * @return 结果
     */
    public int updateCgoTruckKmCoefficient(CgoTruckKmCoefficient cgoTruckKmCoefficient);

    /**
     * 删除公里系数规则
     * 
     * @param id 公里系数规则主键
     * @return 结果
     */
    public int deleteCgoTruckKmCoefficientById(Long id);

    /**
     * 批量删除公里系数规则
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoTruckKmCoefficientByIds(Long[] ids);
}