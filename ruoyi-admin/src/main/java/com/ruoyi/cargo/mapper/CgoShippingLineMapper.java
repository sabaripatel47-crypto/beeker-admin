package com.ruoyi.cargo.mapper;

import java.util.List;
import com.ruoyi.cargo.domain.CgoShippingLine;

/**
 * 航运线Mapper接口
 * 
 * @author A1
 * @date 2025-09-18
 */
public interface CgoShippingLineMapper 
{
    /**
     * 查询航运线
     * 
     * @param id 航运线主键
     * @return 航运线
     */
    public CgoShippingLine selectCgoShippingLineById(Long id);

    /**
     * 查询航运线列表
     * 
     * @param cgoShippingLine 航运线
     * @return 航运线集合
     */
    public List<CgoShippingLine> selectCgoShippingLineList(CgoShippingLine cgoShippingLine);

    /**
     * 新增航运线
     * 
     * @param cgoShippingLine 航运线
     * @return 结果
     */
    public int insertCgoShippingLine(CgoShippingLine cgoShippingLine);

    /**
     * 修改航运线
     * 
     * @param cgoShippingLine 航运线
     * @return 结果
     */
    public int updateCgoShippingLine(CgoShippingLine cgoShippingLine);

    /**
     * 删除航运线
     * 
     * @param id 航运线主键
     * @return 结果
     */
    public int deleteCgoShippingLineById(Long id);

    /**
     * 批量删除航运线
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoShippingLineByIds(Long[] ids);
}
