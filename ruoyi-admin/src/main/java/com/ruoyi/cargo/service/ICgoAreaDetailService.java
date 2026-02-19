package com.ruoyi.cargo.service;

import java.util.List;
import com.ruoyi.cargo.domain.CgoAreaDetail;

/**
 * 地区详情Service接口
 * 
 * @author ruoyi
 * @date 2025-01-21
 */
public interface ICgoAreaDetailService 
{
    /**
     * 查询地区详情
     * 
     * @param id 地区详情主键
     * @return 地区详情
     */
    public CgoAreaDetail selectCgoAreaDetailById(Long id);

    /**
     * 查询地区详情列表
     * 
     * @param cgoAreaDetail 地区详情
     * @return 地区详情集合
     */
    public List<CgoAreaDetail> selectCgoAreaDetailList(CgoAreaDetail cgoAreaDetail);

    /**
     * 根据上级代码查询下级地区列表（用于级联选择）
     * 
     * @param parentCode 上级地区代码，如果为空或"0"则查询所有省级
     * @return 地区详情集合
     */
    public List<CgoAreaDetail> selectCgoAreaDetailByParentCode(String parentCode);

    /**
     * 根据级别查询地区列表
     * 
     * @param level 级别(1-省,2-市,3-区/县)
     * @return 地区详情集合
     */
    public List<CgoAreaDetail> selectCgoAreaDetailByLevel(String level);

    /**
     * 新增地区详情
     * 
     * @param cgoAreaDetail 地区详情
     * @return 结果
     */
    public int insertCgoAreaDetail(CgoAreaDetail cgoAreaDetail);

    /**
     * 修改地区详情
     * 
     * @param cgoAreaDetail 地区详情
     * @return 结果
     */
    public int updateCgoAreaDetail(CgoAreaDetail cgoAreaDetail);

    /**
     * 批量删除地区详情
     * 
     * @param ids 需要删除的地区详情主键集合
     * @return 结果
     */
    public int deleteCgoAreaDetailByIds(Long[] ids);

    /**
     * 删除地区详情信息
     * 
     * @param id 地区详情主键
     * @return 结果
     */
    public int deleteCgoAreaDetailById(Long id);
}

