package com.ruoyi.cargo.service.impl;

import com.ruoyi.cargo.domain.CgoCompanyRegion;
import com.ruoyi.cargo.mapper.CgoCompanyRegionMapper;
import com.ruoyi.cargo.service.ICgoCompanyRegionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CgoCompanyRegionServiceImpl implements ICgoCompanyRegionService {

    @Autowired
    private CgoCompanyRegionMapper regionMapper;

    @Override
    public CgoCompanyRegion selectRegionById(Long id) {
        return regionMapper.selectRegionById(id);
    }

    @Override
    public List<CgoCompanyRegion> selectRegionList(CgoCompanyRegion region) {
        return regionMapper.selectRegionList(region);
    }

    @Override
    public int insertRegion(CgoCompanyRegion region) {
        // === 逻辑外键校验 ===
        if (region.getParentId() != null) {
            boolean exists = regionMapper.existsById(region.getParentId());
            if (!exists) {
                throw new RuntimeException("父级地区不存在: " + region.getParentId());
            }
        }
        return regionMapper.insertRegion(region);
    }

    @Override
    public int updateRegion(CgoCompanyRegion region) {
        // === 逻辑外键校验 ===
        if (region.getParentId() != null) {
            boolean exists = regionMapper.existsById(region.getParentId());
            if (!exists) {
                throw new RuntimeException("父级地区不存在: " + region.getParentId());
            }
        }
        return regionMapper.updateRegion(region);
    }

    @Override
    public int deleteRegionById(Long id) {
        // === 删除前检查是否存在子节点 ===
        boolean hasChildren = regionMapper.existsByParentId(id);
        if (hasChildren) {
            throw new RuntimeException("该地区下存在子节点，不能直接删除");
        }
        return regionMapper.deleteRegionById(id);
    }

    @Override
    public int deleteRegionByIds(Long[] ids) {
        for (Long id : ids) {
            boolean hasChildren = regionMapper.existsByParentId(id);
            if (hasChildren) {
                throw new RuntimeException("地区 " + id + " 下存在子节点，不能直接删除");
            }
        }
        return regionMapper.deleteRegionByIds(ids);
    }
}
