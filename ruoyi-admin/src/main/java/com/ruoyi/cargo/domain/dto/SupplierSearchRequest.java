package com.ruoyi.cargo.domain.dto;

import java.util.List;

/**
 * 供应商搜索请求对象
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
public class SupplierSearchRequest
{
    /** 服务地区列表 */
    private List<String> serviceAreas;

    /** 服务类型列表 */
    private List<String> serviceTypes;

    public List<String> getServiceAreas()
    {
        return serviceAreas;
    }

    public void setServiceAreas(List<String> serviceAreas)
    {
        this.serviceAreas = serviceAreas;
    }

    public List<String> getServiceTypes()
    {
        return serviceTypes;
    }

    public void setServiceTypes(List<String> serviceTypes)
    {
        this.serviceTypes = serviceTypes;
    }
}

