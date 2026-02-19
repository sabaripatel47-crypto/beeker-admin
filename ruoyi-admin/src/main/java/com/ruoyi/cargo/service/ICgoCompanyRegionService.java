
package com.ruoyi.cargo.service;

import com.ruoyi.cargo.domain.CgoCompanyRegion;
import java.util.List;

public interface ICgoCompanyRegionService {

    CgoCompanyRegion selectRegionById(Long id);

    List<CgoCompanyRegion> selectRegionList(CgoCompanyRegion region);

    int insertRegion(CgoCompanyRegion region);

    int updateRegion(CgoCompanyRegion region);

    int deleteRegionById(Long id);

    int deleteRegionByIds(Long[] ids);
}
