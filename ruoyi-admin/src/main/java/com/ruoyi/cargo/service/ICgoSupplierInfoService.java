package com.ruoyi.cargo.service;

import java.util.List;
import com.ruoyi.cargo.domain.CgoSupplierInfo;

/**
 * 供应商信息Service接口
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
public interface ICgoSupplierInfoService 
{
    /**
     * 查询供应商信息
     * 
     * @param id 供应商信息主键
     * @return 供应商信息
     */
    public CgoSupplierInfo selectCgoSupplierInfoById(Long id);

    /**
     * 查询供应商信息列表
     * 
     * @param cgoSupplierInfo 供应商信息
     * @return 供应商信息集合
     */
    public List<CgoSupplierInfo> selectCgoSupplierInfoList(CgoSupplierInfo cgoSupplierInfo);

    /**
     * 查询供应商信息列表（包含关联信息）
     * 
     * @param cgoSupplierInfo 供应商信息
     * @return 供应商信息集合
     */
    public List<CgoSupplierInfo> selectCgoSupplierInfoListWithRelations(CgoSupplierInfo cgoSupplierInfo);

    /**
     * 新增供应商信息
     * 
     * @param cgoSupplierInfo 供应商信息
     * @return 结果
     */
    public int insertCgoSupplierInfo(CgoSupplierInfo cgoSupplierInfo);

    /**
     * 修改供应商信息
     * 
     * @param cgoSupplierInfo 供应商信息
     * @return 结果
     */
    public int updateCgoSupplierInfo(CgoSupplierInfo cgoSupplierInfo);

    /**
     * 批量删除供应商信息
     * 
     * @param ids 需要删除的供应商信息主键集合
     * @return 结果
     */
    public int deleteCgoSupplierInfoByIds(Long[] ids);

    /**
     * 删除供应商信息信息
     * 
     * @param id 供应商信息主键
     * @return 结果
     */
    public int deleteCgoSupplierInfoById(Long id);

    /**
     * 为供应商添加服务类型
     * 
     * @param supplierId 供应商ID
     * @param serviceTypes 服务类型列表
     * @return 插入的服务类型记录的主键ID列表
     */
    public List<Long> addServiceTypesToSupplier(Long supplierId, List<String> serviceTypes);

    /**
     * 为供应商添加服务地区
     * 
     * @param supplierId 供应商ID
     * @param serviceAreas 服务地区列表
     * @return 插入的服务地区记录的主键ID列表
     */
    public List<Long> addServiceAreasToSupplier(Long supplierId, List<String> serviceAreas);

    /**
     * 删除供应商的服务类型
     * 
     * @param supplierId 供应商ID
     * @param serviceTypeIds 服务类型ID列表
     * @return 结果
     */
    public int removeServiceTypesFromSupplier(Long supplierId, Long[] serviceTypeIds);

    /**
     * 删除供应商的服务地区
     * 
     * @param supplierId 供应商ID
     * @param serviceAreaIds 服务地区ID列表
     * @return 结果
     */
    public int removeServiceAreasFromSupplier(Long supplierId, Long[] serviceAreaIds);

    /**
     * 审核供应商
     * 
     * @param cgoSupplierInfo 供应商
     * @param isPass 审核状态：0未审核，1通过，2不通过
     * @return 结果
     */
    public int auditSupplier(CgoSupplierInfo cgoSupplierInfo, Integer isPass);

    /**
     * 模糊搜索供应商
     * 支持通过供应商公司名称、联系邮箱、供应商等级进行模糊查询
     * 
     * @param queryParam 查询参数
     * @return 供应商列表
     */
    public List<CgoSupplierInfo> searchSuppliers(CgoSupplierInfo queryParam);

    /**
     * 根据服务地区和服务类型查询供应商
     * 
     * @param serviceAreas 服务地区列表
     * @param serviceTypes 服务类型列表
     * @return 供应商列表（包含关联信息）
     */
    public List<CgoSupplierInfo> selectSuppliersByServiceAreasAndTypes(List<String> serviceAreas, List<String> serviceTypes);
}
