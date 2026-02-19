package com.ruoyi.cargo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoShippingLineMapper;
import com.ruoyi.cargo.domain.CgoShippingLine;
import com.ruoyi.cargo.service.ICgoShippingLineService;

/**
 * 航运线Service业务层处理
 * 
 * @author A1
 * @date 2025-09-18
 */
@Service
public class CgoShippingLineServiceImpl implements ICgoShippingLineService 
{
    @Autowired
    private CgoShippingLineMapper cgoShippingLineMapper;

    /**
     * 查询航运线
     * 
     * @param id 航运线主键
     * @return 航运线
     */
    @Override
    public CgoShippingLine selectCgoShippingLineById(Long id)
    {
        return cgoShippingLineMapper.selectCgoShippingLineById(id);
    }

    /**
     * 查询航运线列表
     * 
     * @param cgoShippingLine 航运线
     * @return 航运线
     */
    @Override
    public List<CgoShippingLine> selectCgoShippingLineList(CgoShippingLine cgoShippingLine)
    {
        return cgoShippingLineMapper.selectCgoShippingLineList(cgoShippingLine);
    }

    /**
     * 新增航运线
     * 
     * @param cgoShippingLine 航运线
     * @return 结果
     */
    @Override
    public int insertCgoShippingLine(CgoShippingLine cgoShippingLine)
    {
        cgoShippingLine.setCreateTime(DateUtils.getNowDate());
        cgoShippingLine.setUpdateTime(DateUtils.getNowDate());
        cgoShippingLine.setIsDeleted(0L);
        return cgoShippingLineMapper.insertCgoShippingLine(cgoShippingLine);
    }

    /**
     * 修改航运线
     * 
     * @param cgoShippingLine 航运线
     * @return 结果
     */
    @Override
    public int updateCgoShippingLine(CgoShippingLine cgoShippingLine)
    {
        cgoShippingLine.setUpdateTime(DateUtils.getNowDate());
        return cgoShippingLineMapper.updateCgoShippingLine(cgoShippingLine);
    }

    /**
     * 批量删除航运线
     * 
     * @param ids 需要删除的航运线主键
     * @return 结果
     */
    @Override
    public int deleteCgoShippingLineByIds(Long[] ids)
    {
        return cgoShippingLineMapper.deleteCgoShippingLineByIds(ids);
    }

    /**
     * 删除航运线信息
     * 
     * @param id 航运线主键
     * @return 结果
     */
    @Override
    public int deleteCgoShippingLineById(Long id)
    {
        return cgoShippingLineMapper.deleteCgoShippingLineById(id);
    }
}
