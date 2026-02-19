package com.ruoyi.cargo.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoSupplierInfoMapper;
import com.ruoyi.cargo.mapper.CgoSupplierServiceTypeInfoMapper;
import com.ruoyi.cargo.mapper.CgoSupplierAreaInfoMapper;
import com.ruoyi.cargo.domain.CgoSupplierInfo;
import com.ruoyi.cargo.domain.CgoSupplierServiceTypeInfo;
import com.ruoyi.cargo.domain.CgoSupplierAreaInfo;
import com.ruoyi.cargo.service.ICgoSupplierInfoService;

/**
 * 供应商信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
@Service
public class CgoSupplierInfoServiceImpl implements ICgoSupplierInfoService 
{
    @Autowired
    private CgoSupplierInfoMapper cgoSupplierInfoMapper;

    @Autowired
    private CgoSupplierServiceTypeInfoMapper cgoSupplierServiceTypeInfoMapper;

    @Autowired
    private CgoSupplierAreaInfoMapper cgoSupplierAreaInfoMapper;

    /**
     * 查询供应商信息
     * 
     * @param id 供应商信息主键
     * @return 供应商信息
     */
    @Override
    public CgoSupplierInfo selectCgoSupplierInfoById(Long id)
    {
        CgoSupplierInfo supplierInfo = cgoSupplierInfoMapper.selectCgoSupplierInfoById(id);
        if (supplierInfo != null) {
            // 查询关联的服务类型信息
            List<CgoSupplierServiceTypeInfo> serviceTypes = cgoSupplierServiceTypeInfoMapper.selectCgoSupplierServiceTypeInfoBySupplierId(id);
            supplierInfo.setServiceTypes(serviceTypes);
            
            // 查询关联的服务地区信息
            List<CgoSupplierAreaInfo> serviceAreas = cgoSupplierAreaInfoMapper.selectCgoSupplierAreaInfoBySupplierId(id);
            supplierInfo.setServiceAreas(serviceAreas);
        }
        return supplierInfo;
    }

    /**
     * 查询供应商信息列表
     * 
     * @param cgoSupplierInfo 供应商信息
     * @return 供应商信息
     */
    @Override
    public List<CgoSupplierInfo> selectCgoSupplierInfoList(CgoSupplierInfo cgoSupplierInfo)
    {
        return cgoSupplierInfoMapper.selectCgoSupplierInfoList(cgoSupplierInfo);
    }

    /**
     * 查询供应商信息列表（包含关联信息）
     * 
     * @param cgoSupplierInfo 供应商信息
     * @return 供应商信息
     */
    @Override
    public List<CgoSupplierInfo> selectCgoSupplierInfoListWithRelations(CgoSupplierInfo cgoSupplierInfo)
    {
        // 先查询供应商主表数据，避免JOIN导致的分页问题
        List<CgoSupplierInfo> supplierList = cgoSupplierInfoMapper.selectCgoSupplierInfoListWithRelations(cgoSupplierInfo);
        
        // 使用批量查询优化性能，避免N+1查询问题
        if (supplierList != null && !supplierList.isEmpty()) {
            // 收集所有供应商ID
            List<Long> supplierIds = new ArrayList<>();
            for (CgoSupplierInfo supplier : supplierList) {
                supplierIds.add(supplier.getId());
            }
            
            // 批量查询所有供应商的服务类型信息
            List<CgoSupplierServiceTypeInfo> allServiceTypes = cgoSupplierServiceTypeInfoMapper.selectCgoSupplierServiceTypeInfoBySupplierIds(supplierIds);
            
            // 批量查询所有供应商的服务地区信息
            List<CgoSupplierAreaInfo> allServiceAreas = cgoSupplierAreaInfoMapper.selectCgoSupplierAreaInfoBySupplierIds(supplierIds);
            
            // 将查询结果按supplierId分组，使用Map提高查找效率
            Map<Long, List<CgoSupplierServiceTypeInfo>> serviceTypesMap = new HashMap<>();
            if (allServiceTypes != null) {
                for (CgoSupplierServiceTypeInfo serviceType : allServiceTypes) {
                    Long supplierId = serviceType.getSupplierId();
                    serviceTypesMap.computeIfAbsent(supplierId, k -> new ArrayList<>()).add(serviceType);
                }
            }
            
            Map<Long, List<CgoSupplierAreaInfo>> serviceAreasMap = new HashMap<>();
            if (allServiceAreas != null) {
                for (CgoSupplierAreaInfo serviceArea : allServiceAreas) {
                    Long supplierId = serviceArea.getSupplierId();
                    serviceAreasMap.computeIfAbsent(supplierId, k -> new ArrayList<>()).add(serviceArea);
                }
            }
            
            // 将关联数据填充到对应的供应商对象中
            for (CgoSupplierInfo supplier : supplierList) {
                Long supplierId = supplier.getId();
                supplier.setServiceTypes(serviceTypesMap.getOrDefault(supplierId, new ArrayList<>()));
                supplier.setServiceAreas(serviceAreasMap.getOrDefault(supplierId, new ArrayList<>()));
            }
        }
        
        return supplierList;
    }

    /**
     * 新增供应商信息
     * 
     * @param cgoSupplierInfo 供应商信息
     * @return 结果
     */
    @Override
    public int insertCgoSupplierInfo(CgoSupplierInfo cgoSupplierInfo)
    {
         // 定义范围边界
        BigDecimal max = new BigDecimal("1000000");

        // 校验 fixedPrice 不能为负数
        if (cgoSupplierInfo.getFixedPrice() != null &&
                (cgoSupplierInfo.getFixedPrice().compareTo(BigDecimal.ZERO) < 0 ||
                        cgoSupplierInfo.getFixedPrice().compareTo(max) > 0)) {
            throw new IllegalArgumentException("固定价格或不合法");
        }

        // 校验 creditLine 不能为负数
        if (cgoSupplierInfo.getCreditLine() != null &&
                (cgoSupplierInfo.getCreditLine().compareTo(BigDecimal.ZERO) < 0 ||
                        cgoSupplierInfo.getCreditLine().compareTo(max) > 0)) {
            throw new IllegalArgumentException("信用额度不合法");
        }


        cgoSupplierInfo.setCreateTime(DateUtils.getNowDate());
        cgoSupplierInfo.setIsDeleted(0);
        
        // 设置操作员ID
        if (cgoSupplierInfo.getOperatorId() == null) {
            try {
                Long userId = SecurityUtils.getUserId();
                cgoSupplierInfo.setOperatorId(userId);
            } catch (Exception e) {
                // 如果获取用户ID失败，则不设置operator_id
            }
        }
        
        // 如果未设置审核状态，默认为0（未审核）
        if (cgoSupplierInfo.getIsPass() == null) {
            cgoSupplierInfo.setIsPass(0);
        }
        
        // 插入供应商信息
        int result = cgoSupplierInfoMapper.insertCgoSupplierInfo(cgoSupplierInfo);
        
        // 如果插入成功，且供应商ID已生成，则插入关联的服务类型和服务地区
        if (result > 0 && cgoSupplierInfo.getId() != null) {
            Long supplierId = cgoSupplierInfo.getId();
            
            // 插入服务类型信息
            if (cgoSupplierInfo.getServiceTypes() != null && !cgoSupplierInfo.getServiceTypes().isEmpty()) {
                for (CgoSupplierServiceTypeInfo serviceTypeInfo : cgoSupplierInfo.getServiceTypes()) {
                    serviceTypeInfo.setSupplierId(supplierId);
                    serviceTypeInfo.setIsDeleted(0);
                    if (serviceTypeInfo.getCreateTime() == null) {
                        serviceTypeInfo.setCreateTime(DateUtils.getNowDate());
                    }
                    cgoSupplierServiceTypeInfoMapper.insertCgoSupplierServiceTypeInfo(serviceTypeInfo);
                }
            }
            
            // 插入服务地区信息
            if (cgoSupplierInfo.getServiceAreas() != null && !cgoSupplierInfo.getServiceAreas().isEmpty()) {
                for (CgoSupplierAreaInfo serviceAreaInfo : cgoSupplierInfo.getServiceAreas()) {
                    serviceAreaInfo.setSupplierId(supplierId);
                    serviceAreaInfo.setIsDeleted(0);
                    if (serviceAreaInfo.getCreateTime() == null) {
                        serviceAreaInfo.setCreateTime(DateUtils.getNowDate());
                    }
                    cgoSupplierAreaInfoMapper.insertCgoSupplierAreaInfo(serviceAreaInfo);
                }
            }
        }
        
        return result;
    }

    /**
     * 修改供应商信息
     * 
     * @param cgoSupplierInfo 供应商信息
     * @return 结果
     */
    @Override
    public int updateCgoSupplierInfo(CgoSupplierInfo cgoSupplierInfo)
    {
        // 定义范围边界
        BigDecimal max = new BigDecimal("1000000");

        // 校验 fixedPrice 不能为负数
        if (cgoSupplierInfo.getFixedPrice() != null &&
                (cgoSupplierInfo.getFixedPrice().compareTo(BigDecimal.ZERO) < 0 ||
                        cgoSupplierInfo.getFixedPrice().compareTo(max) > 0)) {
            throw new IllegalArgumentException("固定价格或不合法");
        }

        // 校验 creditLine 不能为负数
        if (cgoSupplierInfo.getCreditLine() != null &&
                (cgoSupplierInfo.getCreditLine().compareTo(BigDecimal.ZERO) < 0 ||
                        cgoSupplierInfo.getCreditLine().compareTo(max) > 0)) {
            throw new IllegalArgumentException("信用额度不合法");
        }


        cgoSupplierInfo.setUpdateTime(DateUtils.getNowDate());
        return cgoSupplierInfoMapper.updateCgoSupplierInfo(cgoSupplierInfo);
    }

    /**
     * 批量删除供应商信息
     * 
     * @param ids 需要删除的供应商信息主键
     * @return 结果
     */
    @Override
    public int deleteCgoSupplierInfoByIds(Long[] ids)
    {
        for (Long id : ids) {
            // 删除关联的服务类型信息
            cgoSupplierServiceTypeInfoMapper.deleteCgoSupplierServiceTypeInfoBySupplierId(id);
            // 删除关联的服务地区信息
            cgoSupplierAreaInfoMapper.deleteCgoSupplierAreaInfoBySupplierId(id);
        }
        return cgoSupplierInfoMapper.deleteCgoSupplierInfoByIds(ids);
    }

    /**
     * 删除供应商信息信息
     * 
     * @param id 供应商信息主键
     * @return 结果
     */
    @Override
    public int deleteCgoSupplierInfoById(Long id)
    {
        // 删除关联的服务类型信息
        cgoSupplierServiceTypeInfoMapper.deleteCgoSupplierServiceTypeInfoBySupplierId(id);
        // 删除关联的服务地区信息
        cgoSupplierAreaInfoMapper.deleteCgoSupplierAreaInfoBySupplierId(id);
        return cgoSupplierInfoMapper.deleteCgoSupplierInfoById(id);
    }

    /**
     * 为供应商添加服务类型
     * 
     * @param supplierId 供应商ID
     * @param serviceTypes 服务类型列表
     * @return 插入的服务类型记录的主键ID列表
     */
    @Override
    public List<Long> addServiceTypesToSupplier(Long supplierId, List<String> serviceTypes)
    {
        List<Long> insertedIds = new ArrayList<>();
        for (String serviceType : serviceTypes) {
            CgoSupplierServiceTypeInfo serviceTypeInfo = new CgoSupplierServiceTypeInfo();
            serviceTypeInfo.setSupplierId(supplierId);
            serviceTypeInfo.setSupplierServiceType(serviceType);
            serviceTypeInfo.setIsDeleted(0);
            serviceTypeInfo.setCreateTime(DateUtils.getNowDate());
            cgoSupplierServiceTypeInfoMapper.insertCgoSupplierServiceTypeInfo(serviceTypeInfo);
            // 获取插入记录的主键ID并添加到列表中
            insertedIds.add(serviceTypeInfo.getId());
        }
        return insertedIds;
    }

    /**
     * 为供应商添加服务地区
     * 
     * @param supplierId 供应商ID
     * @param serviceAreas 服务地区列表
     * @return 插入的服务地区记录的主键ID列表
     */
    @Override
    public List<Long> addServiceAreasToSupplier(Long supplierId, List<String> serviceAreas)
    {
        List<Long> insertedIds = new ArrayList<>();
        for (String serviceArea : serviceAreas) {
            CgoSupplierAreaInfo serviceAreaInfo = new CgoSupplierAreaInfo();
            serviceAreaInfo.setSupplierId(supplierId);
            serviceAreaInfo.setSupplierArea(serviceArea);
            serviceAreaInfo.setIsDeleted(0);
            serviceAreaInfo.setCreateTime(DateUtils.getNowDate());
            cgoSupplierAreaInfoMapper.insertCgoSupplierAreaInfo(serviceAreaInfo);
            // 获取插入记录的主键ID并添加到列表中
            insertedIds.add(serviceAreaInfo.getId());
        }
        return insertedIds;
    }

    /**
     * 删除供应商的服务类型
     * 
     * @param supplierId 供应商ID
     * @param serviceTypeIds 服务类型ID列表
     * @return 结果
     */
    @Override
    public int removeServiceTypesFromSupplier(Long supplierId, Long[] serviceTypeIds)
    {
        return cgoSupplierServiceTypeInfoMapper.deleteCgoSupplierServiceTypeInfoByIds(serviceTypeIds);
    }

    /**
     * 删除供应商的服务地区
     * 
     * @param supplierId 供应商ID
     * @param serviceAreaIds 服务地区ID列表
     * @return 结果
     */
    @Override
    public int removeServiceAreasFromSupplier(Long supplierId, Long[] serviceAreaIds)
    {
        return cgoSupplierAreaInfoMapper.deleteCgoSupplierAreaInfoByIds(serviceAreaIds);
    }

    /**
     * 审核供应商
     * 
     * @param cgoSupplierInfo 供应商
     * @param isPass 审核状态：0未审核，1通过，2不通过
     * @return 结果
     */
    @Override
    public int auditSupplier(CgoSupplierInfo cgoSupplierInfo, Integer isPass)
    {
        // 定义范围边界
        BigDecimal max = new BigDecimal("1000000");

        // 校验 fixedPrice 不能为负数
        if (cgoSupplierInfo.getFixedPrice() != null &&
                (cgoSupplierInfo.getFixedPrice().compareTo(BigDecimal.ZERO) < 0 ||
                        cgoSupplierInfo.getFixedPrice().compareTo(max) > 0)) {
            throw new IllegalArgumentException("固定价格或不合法");
        }

        // 校验 creditLine 不能为负数
        if (cgoSupplierInfo.getCreditLine() != null &&
                (cgoSupplierInfo.getCreditLine().compareTo(BigDecimal.ZERO) < 0 ||
                        cgoSupplierInfo.getCreditLine().compareTo(max) > 0)) {
            throw new IllegalArgumentException("信用额度不合法");
        }

        if (cgoSupplierInfo == null || isPass == null) {
            throw new IllegalArgumentException("供应商和审核状态不能为空");
        }
        
        if (isPass < 0 || isPass > 2) {
            throw new IllegalArgumentException("审核状态值无效，只能是0（未审核）、1（通过）或2（不通过）");
        }

        CgoSupplierInfo supplierInfo = cgoSupplierInfoMapper.selectCgoSupplierInfoById(cgoSupplierInfo.getId());
        if (supplierInfo == null) {
            throw new IllegalArgumentException("供应商不存在");
        }

        //设置审核状态
        cgoSupplierInfo.setIsPass(isPass);
        
//        supplierInfo.setIsPass(isPass);
//        supplierInfo.setUpdateTime(DateUtils.getNowDate());
        
        return cgoSupplierInfoMapper.updateCgoSupplierInfo(cgoSupplierInfo);
    }

    /**
     * 模糊搜索供应商
     * 支持通过供应商公司名称、联系邮箱、供应商等级进行模糊查询
     * 
     * @param queryParam 查询参数
     * @return 供应商列表
     */
    @Override
    public List<CgoSupplierInfo> searchSuppliers(CgoSupplierInfo queryParam)
    {
        // 提取关键字（supplierName、contactEmail、supplierRating三个字段任一都可以作为关键字）
        String keyword = null;
        if (queryParam.getSupplierName() != null && !queryParam.getSupplierName().trim().isEmpty()) {
            keyword = queryParam.getSupplierName().trim();
        } else if (queryParam.getContactEmail() != null && !queryParam.getContactEmail().trim().isEmpty()) {
            keyword = queryParam.getContactEmail().trim();
        } else if (queryParam.getSupplierRating() != null && !queryParam.getSupplierRating().trim().isEmpty()) {
            keyword = queryParam.getSupplierRating().trim();
        }
        
        return cgoSupplierInfoMapper.searchSuppliersByKeyword(keyword);
    }

    /**
     * 根据服务地区和服务类型查询供应商
     * 
     * @param serviceAreas 服务地区列表
     * @param serviceTypes 服务类型列表
     * @return 供应商列表（包含关联信息）
     */
    @Override
    public List<CgoSupplierInfo> selectSuppliersByServiceAreasAndTypes(List<String> serviceAreas, List<String> serviceTypes)
    {
        // 先查询符合条件的供应商基础信息
        List<CgoSupplierInfo> supplierList = cgoSupplierInfoMapper.selectSuppliersByServiceAreasAndTypes(serviceAreas, serviceTypes);
        
        // 使用批量查询优化性能，避免N+1查询问题
        if (supplierList != null && !supplierList.isEmpty()) {
            // 收集所有供应商ID
            List<Long> supplierIds = new ArrayList<>();
            for (CgoSupplierInfo supplier : supplierList) {
                supplierIds.add(supplier.getId());
            }
            
            // 批量查询所有供应商的服务类型信息
            List<CgoSupplierServiceTypeInfo> allServiceTypes = cgoSupplierServiceTypeInfoMapper.selectCgoSupplierServiceTypeInfoBySupplierIds(supplierIds);
            
            // 批量查询所有供应商的服务地区信息
            List<CgoSupplierAreaInfo> allServiceAreas = cgoSupplierAreaInfoMapper.selectCgoSupplierAreaInfoBySupplierIds(supplierIds);
            
            // 将查询结果按supplierId分组，使用Map提高查找效率
            Map<Long, List<CgoSupplierServiceTypeInfo>> serviceTypesMap = new HashMap<>();
            if (allServiceTypes != null) {
                for (CgoSupplierServiceTypeInfo serviceType : allServiceTypes) {
                    if (serviceType.getSupplierId() != null) {
                        serviceTypesMap.computeIfAbsent(serviceType.getSupplierId(), k -> new ArrayList<>()).add(serviceType);
                    }
                }
            }
            
            Map<Long, List<CgoSupplierAreaInfo>> serviceAreasMap = new HashMap<>();
            if (allServiceAreas != null) {
                for (CgoSupplierAreaInfo serviceArea : allServiceAreas) {
                    if (serviceArea.getSupplierId() != null) {
                        serviceAreasMap.computeIfAbsent(serviceArea.getSupplierId(), k -> new ArrayList<>()).add(serviceArea);
                    }
                }
            }
            
            // 将关联数据填充到对应的供应商对象中
            for (CgoSupplierInfo supplier : supplierList) {
                supplier.setServiceTypes(serviceTypesMap.getOrDefault(supplier.getId(), new ArrayList<>()));
                supplier.setServiceAreas(serviceAreasMap.getOrDefault(supplier.getId(), new ArrayList<>()));
            }
        }
        
        return supplierList;
    }
}
