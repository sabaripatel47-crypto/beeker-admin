package com.ruoyi.cargo.service;

import java.util.List;
import com.ruoyi.cargo.domain.CgoCountryCode;

/**
 * 国家代码Service接口
 *
 * @author
 * @date 2025-11-10
 */
public interface ICgoCountryCodeService
{
    /**
     * 查询国家代码
     *
     * @param id 主键
     * @return 国家代码
     */
    CgoCountryCode selectCgoCountryCodeById(Integer id);

    /**
     * 查询国家代码列表
     *
     * @param cgoCountryCode 查询条件
     * @return 集合
     */
    List<CgoCountryCode> selectCgoCountryCodeList(CgoCountryCode cgoCountryCode);

    /**
     * 新增国家代码
     *
     * @param cgoCountryCode 实体
     * @return 结果
     */
    int insertCgoCountryCode(CgoCountryCode cgoCountryCode);

    /**
     * 修改国家代码
     *
     * @param cgoCountryCode 实体
     * @return 结果
     */
    int updateCgoCountryCode(CgoCountryCode cgoCountryCode);

    /**
     * 批量删除国家代码
     *
     * @param ids 主键集合
     * @return 结果
     */
    int deleteCgoCountryCodeByIds(Integer[] ids);

    /**
     * 删除国家代码
     *
     * @param id 主键
     * @return 结果
     */
    int deleteCgoCountryCodeById(Integer id);

    /**
     * 获取下拉选项列表
     *
     * @return 集合
     */
    List<CgoCountryCode> selectCgoCountryCodeOptions();
}
