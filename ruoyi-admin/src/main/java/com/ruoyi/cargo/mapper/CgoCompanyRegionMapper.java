package com.ruoyi.cargo.mapper;

import com.ruoyi.cargo.domain.CgoCompanyRegion;

import java.util.List;

public interface CgoCompanyRegionMapper {

    CgoCompanyRegion selectRegionById(Long id);

    int insertRegion(CgoCompanyRegion region);

    int updateRegion(CgoCompanyRegion region);

    int deleteRegionById(Long id);

    int deleteRegionByIds(Long[] ids);

    boolean existsById(Long id);

    boolean existsByParentId(Long parentId);

    List<CgoCompanyRegion> selectRegionList(CgoCompanyRegion region);
}

