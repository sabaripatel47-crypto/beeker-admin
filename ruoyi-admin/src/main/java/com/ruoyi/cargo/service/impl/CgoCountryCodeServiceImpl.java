package com.ruoyi.cargo.service.impl;

import java.util.List;
import java.util.Date;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoCountryCodeMapper;
import com.ruoyi.cargo.domain.CgoCountryCode;
import com.ruoyi.cargo.service.ICgoCountryCodeService;
import com.ruoyi.common.utils.DateUtils;

/**
 * 国家代码Service业务层处理
 *
 * @author
 * @date 2025-11-10
 */
@Service
public class CgoCountryCodeServiceImpl implements ICgoCountryCodeService
{
    @Autowired
    private CgoCountryCodeMapper cgoCountryCodeMapper;

    @Override
    public CgoCountryCode selectCgoCountryCodeById(Integer id)
    {
        return cgoCountryCodeMapper.selectCgoCountryCodeById(id);
    }

    @Override
    public List<CgoCountryCode> selectCgoCountryCodeList(CgoCountryCode cgoCountryCode)
    {
        return cgoCountryCodeMapper.selectCgoCountryCodeList(cgoCountryCode);
    }

    @Override
    public int insertCgoCountryCode(CgoCountryCode cgoCountryCode)
    {
        Date now = DateUtils.getNowDate();
        cgoCountryCode.setCreateTime(now);
        cgoCountryCode.setUpdateTime(now);
        cgoCountryCode.setIsDeleted(cgoCountryCode.getIsDeleted() == null ? 0 : cgoCountryCode.getIsDeleted());
        return cgoCountryCodeMapper.insertCgoCountryCode(cgoCountryCode);
    }

    @Override
    public int updateCgoCountryCode(CgoCountryCode cgoCountryCode)
    {
        cgoCountryCode.setUpdateTime(DateUtils.getNowDate());
        return cgoCountryCodeMapper.updateCgoCountryCode(cgoCountryCode);
    }

    @Override
    public int deleteCgoCountryCodeByIds(Integer[] ids)
    {
        return cgoCountryCodeMapper.deleteCgoCountryCodeByIds(ids);
    }

    @Override
    public int deleteCgoCountryCodeById(Integer id)
    {
        return cgoCountryCodeMapper.deleteCgoCountryCodeById(id);
    }

    @Override
    public List<CgoCountryCode> selectCgoCountryCodeOptions()
    {
        return cgoCountryCodeMapper.selectCgoCountryCodeOptions();
    }
}
