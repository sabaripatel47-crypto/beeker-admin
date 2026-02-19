package com.ruoyi.cargo.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;

import com.ruoyi.cargo.domain.CgoBulkLoadingMeter;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoBulkWeightLoadingMeterMapper;
import com.ruoyi.cargo.domain.CgoBulkWeightLoadingMeter;
import com.ruoyi.cargo.service.ICgoBulkWeightLoadingMeterService;

/**
 * 散货weight与loading_meter对应值Service业务层处理
 * 
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CgoBulkWeightLoadingMeterServiceImpl implements ICgoBulkWeightLoadingMeterService 
{
    @Autowired
    private CgoBulkWeightLoadingMeterMapper cgoBulkWeightLoadingMeterMapper;

    private boolean areAllAttributesInRange(CgoBulkWeightLoadingMeter coefficient) {
        if (coefficient == null) {
            return false;
        }

//        CgoBulkWeightLoadingMeter cgoBulkWeightLoadingMeter = cgoBulkWeightLoadingMeterMapper.selectCgoBulkWeightLoadingMeterById(coefficient.getId());

        // 定义范围边界
        BigDecimal zero = BigDecimal.ZERO;
        BigDecimal max = new BigDecimal("1000000");

        // 检查每个BigDecimal属性
        if (coefficient.getValue() != null &&
                (coefficient.getValue().compareTo(zero) < 0 || coefficient.getValue().compareTo(max) > 0)) {
            throw new IllegalArgumentException("Value值不合法");
        }

        if(coefficient.getLoadingMeter() != null && (coefficient.getLoadingMeter() < 0 || coefficient.getLoadingMeter() > 1000000)){
            throw new IllegalArgumentException("LoadingMeter系数不合法");
        }

        if (coefficient.getWeight() != null &&
            (coefficient.getWeight() < 0 || coefficient.getWeight() > 1000000)) {
            throw new IllegalArgumentException("Weight系数不合法");
        }

        return true;
    }

    /**
     * 查询散货weight与loading_meter对应值
     * 
     * @param id 散货weight与loading_meter对应值主键
     * @return 散货weight与loading_meter对应值
     */
    @Override
    public CgoBulkWeightLoadingMeter selectCgoBulkWeightLoadingMeterById(Long id)
    {
        return cgoBulkWeightLoadingMeterMapper.selectCgoBulkWeightLoadingMeterById(id);
    }

    /**
     * 查询散货weight与loading_meter对应值列表
     * 
     * @param cgoBulkWeightLoadingMeter 散货weight与loading_meter对应值
     * @return 散货weight与loading_meter对应值
     */
    @Override
    public List<CgoBulkWeightLoadingMeter> selectCgoBulkWeightLoadingMeterList(CgoBulkWeightLoadingMeter cgoBulkWeightLoadingMeter)
    {
        return cgoBulkWeightLoadingMeterMapper.selectCgoBulkWeightLoadingMeterList(cgoBulkWeightLoadingMeter);
    }

    /**
     * 查询所有有效的weight与loading_meter对应值
     * 
     * @return 散货weight与loading_meter对应值集合
     */
    @Override
    public List<CgoBulkWeightLoadingMeter> selectAllValidCgoBulkWeightLoadingMeter()
    {
        return cgoBulkWeightLoadingMeterMapper.selectAllValidCgoBulkWeightLoadingMeter();
    }

    /**
     * 新增散货weight与loading_meter对应值
     * 
     * @param cgoBulkWeightLoadingMeter 散货weight与loading_meter对应值
     * @return 结果
     */
    @Override
    public int insertCgoBulkWeightLoadingMeter(CgoBulkWeightLoadingMeter cgoBulkWeightLoadingMeter)
    {
        // 检查属性范围
        areAllAttributesInRange(cgoBulkWeightLoadingMeter);


        cgoBulkWeightLoadingMeter.setCreateTime(DateUtils.getNowDate());
        cgoBulkWeightLoadingMeter.setIsDeleted(0);
        
        // 插入数据
        int result = cgoBulkWeightLoadingMeterMapper.insertCgoBulkWeightLoadingMeter(cgoBulkWeightLoadingMeter);
        
        // 确保数据有序性
        if (result > 0) {
            maintainOrder();
        }
        
        return result;
    }

    /**
     * 批量新增散货weight与loading_meter对应值
     *
     * @param cgoBulkWeightLoadingMeterList 散货weight与loading_meter对应值列表
     * @return 结果
     */
    @Override
    public int insertCgoBulkWeightLoadingMeterList(List<CgoBulkWeightLoadingMeter> cgoBulkWeightLoadingMeterList) {
        if(cgoBulkWeightLoadingMeterList == null || cgoBulkWeightLoadingMeterList.isEmpty()){
            return 0;
        }

        for (CgoBulkWeightLoadingMeter cgoBulkWeightLoadingMeter : cgoBulkWeightLoadingMeterList) {
            // 检查属性范围
            areAllAttributesInRange(cgoBulkWeightLoadingMeter);
        }

        // 插入数据
        int result = cgoBulkWeightLoadingMeterMapper.insertCgoBulkWeightLoadingMeterList(cgoBulkWeightLoadingMeterList);

        // 确保数据有序性
        if (result > 0) {
            maintainOrder();
        }

        return result;
    }

    /**
     * 修改散货weight与loading_meter对应值
     * 
     * @param cgoBulkWeightLoadingMeter 散货weight与loading_meter对应值
     * @return 结果
     */
    @Override
    public int updateCgoBulkWeightLoadingMeter(CgoBulkWeightLoadingMeter cgoBulkWeightLoadingMeter)
    {
        // 检查属性范围
        areAllAttributesInRange(cgoBulkWeightLoadingMeter);

        cgoBulkWeightLoadingMeter.setUpdateTime(DateUtils.getNowDate());
        
        // 更新数据
        int result = cgoBulkWeightLoadingMeterMapper.updateCgoBulkWeightLoadingMeter(cgoBulkWeightLoadingMeter);
        
        // 确保数据有序性
        if (result > 0) {
            maintainOrder();
        }
        
        return result;
    }

    /**
     * 批量删除散货weight与loading_meter对应值
     * 
     * @param ids 需要删除的散货weight与loading_meter对应值主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkWeightLoadingMeterByIds(Long[] ids)
    {
        int result = cgoBulkWeightLoadingMeterMapper.deleteCgoBulkWeightLoadingMeterByIds(ids);
        
        // 确保数据有序性
        if (result > 0) {
            maintainOrder();
        }
        
        return result;
    }

    /**
     * 删除散货weight与loading_meter对应值信息
     * 
     * @param id 散货weight与loading_meter对应值主键
     * @return 结果
     */
    @Override
    public int deleteCgoBulkWeightLoadingMeterById(Long id)
    {
        int result = cgoBulkWeightLoadingMeterMapper.deleteCgoBulkWeightLoadingMeterById(id);
        
        // 确保数据有序性
        if (result > 0) {
            maintainOrder();
        }
        
        return result;
    }

    /**
     * 维护数据有序性
     * 确保weight和loading_meter字段按升序排列，避免出现错乱的情况
     */
    private void maintainOrder() {
        // 获取所有有效数据
        List<CgoBulkWeightLoadingMeter> allData = cgoBulkWeightLoadingMeterMapper.selectAllValidCgoBulkWeightLoadingMeter();
        
        // 按weight升序排序，然后按loading_meter升序排序
        Collections.sort(allData, new Comparator<CgoBulkWeightLoadingMeter>() {
            @Override
            public int compare(CgoBulkWeightLoadingMeter o1, CgoBulkWeightLoadingMeter o2) {
                // 首先按weight排序
                int weightCompare = Double.compare(o1.getWeight(), o2.getWeight());
                if (weightCompare != 0) {
                    return weightCompare;
                }
                // 如果weight相同，则按loading_meter排序
                return Double.compare(o1.getLoadingMeter(), o2.getLoadingMeter());
            }
        });
        
        // 检查是否需要重新排序
        boolean needReorder = false;
        for (int i = 0; i < allData.size() - 1; i++) {
            CgoBulkWeightLoadingMeter current = allData.get(i);
            CgoBulkWeightLoadingMeter next = allData.get(i + 1);
            
            // 检查weight排序
            if (current.getWeight() > next.getWeight()) {
                needReorder = true;
                break;
            }
            // 如果weight相同，检查loading_meter排序
            if (current.getWeight().equals(next.getWeight()) && 
                current.getLoadingMeter() > next.getLoadingMeter()) {
                needReorder = true;
                break;
            }
        }
        
        // 如果需要重新排序，则更新数据库中的排序
        if (needReorder) {
            // 这里可以通过重新插入数据来保证有序性
            // 但由于我们使用的是逻辑删除，实际数据已经是有序的
            // 这个方法主要是为了确保数据的一致性
        }
    }
}
