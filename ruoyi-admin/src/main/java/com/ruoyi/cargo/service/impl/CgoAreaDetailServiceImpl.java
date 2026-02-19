package com.ruoyi.cargo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoAreaDetailMapper;
import com.ruoyi.cargo.domain.CgoAreaDetail;
import com.ruoyi.cargo.service.ICgoAreaDetailService;

/**
 * 地区详情Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-01-21
 */
@Service
public class CgoAreaDetailServiceImpl implements ICgoAreaDetailService 
{
    @Autowired
    private CgoAreaDetailMapper cgoAreaDetailMapper;

    /**
     * 查询地区详情
     * 
     * @param id 地区详情主键
     * @return 地区详情
     */
    @Override
    public CgoAreaDetail selectCgoAreaDetailById(Long id)
    {
        return cgoAreaDetailMapper.selectCgoAreaDetailById(id);
    }

    /**
     * 查询地区详情列表
     * 
     * @param cgoAreaDetail 地区详情
     * @return 地区详情
     */
    @Override
    public List<CgoAreaDetail> selectCgoAreaDetailList(CgoAreaDetail cgoAreaDetail)
    {
        return cgoAreaDetailMapper.selectCgoAreaDetailList(cgoAreaDetail);
    }

    /**
     * 根据上级代码查询下级地区列表（用于级联选择）
     * 
     * @param parentCode 上级地区代码，如果为空或"0"则查询所有省级
     * @return 地区详情集合
     */
    @Override
    public List<CgoAreaDetail> selectCgoAreaDetailByParentCode(String parentCode)
    {
        // 如果parentCode为空或"0"，查询所有省级地区
        if (parentCode == null || parentCode.isEmpty() || "0".equals(parentCode))
        {
            return cgoAreaDetailMapper.selectCgoAreaDetailByLevel("1");
        }
        return cgoAreaDetailMapper.selectCgoAreaDetailByParentCode(parentCode);
    }

    /**
     * 根据级别查询地区列表
     * 
     * @param level 级别(1-省,2-市,3-区/县)
     * @return 地区详情集合
     */
    @Override
    public List<CgoAreaDetail> selectCgoAreaDetailByLevel(String level)
    {
        return cgoAreaDetailMapper.selectCgoAreaDetailByLevel(level);
    }

    /**
     * 新增地区详情
     * 
     * @param cgoAreaDetail 地区详情
     * @return 结果
     */
    @Override
    public int insertCgoAreaDetail(CgoAreaDetail cgoAreaDetail)
    {
        cgoAreaDetail.setCreateTime(DateUtils.getNowDate());
        return cgoAreaDetailMapper.insertCgoAreaDetail(cgoAreaDetail);
    }

    /**
     * 修改地区详情
     * 
     * @param cgoAreaDetail 地区详情
     * @return 结果
     */
    @Override
    public int updateCgoAreaDetail(CgoAreaDetail cgoAreaDetail)
    {
        cgoAreaDetail.setUpdateTime(DateUtils.getNowDate());
        return cgoAreaDetailMapper.updateCgoAreaDetail(cgoAreaDetail);
    }

    /**
     * 批量删除地区详情
     * 
     * @param ids 需要删除的地区详情主键
     * @return 结果
     */
    @Override
    public int deleteCgoAreaDetailByIds(Long[] ids)
    {
        return cgoAreaDetailMapper.deleteCgoAreaDetailByIds(ids);
    }

    /**
     * 删除地区详情信息
     * 
     * @param id 地区详情主键
     * @return 结果
     */
    @Override
    public int deleteCgoAreaDetailById(Long id)
    {
        return cgoAreaDetailMapper.deleteCgoAreaDetailById(id);
    }
}

