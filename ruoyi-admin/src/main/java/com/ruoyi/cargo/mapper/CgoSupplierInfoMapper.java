package com.ruoyi.cargo.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.cargo.domain.CgoSupplierInfo;

/**
 * 供应商信息Mapper接口
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
public interface CgoSupplierInfoMapper 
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
     * 删除供应商信息
     * 
     * @param id 供应商信息主键
     * @return 结果
     */
    public int deleteCgoSupplierInfoById(Long id);

    /**
     * 批量删除供应商信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCgoSupplierInfoByIds(Long[] ids);

    /**
     * 模糊搜索供应商
     * 支持通过供应商公司名称、联系邮箱、供应商等级进行模糊查询（OR条件）
     * 
     * @param keyword 搜索关键字
     * @return 供应商列表
     */
    public List<CgoSupplierInfo> searchSuppliersByKeyword(String keyword);

    /**
     * 根据服务地区和服务类型查询供应商
     * 
     * @param serviceAreas 服务地区列表
     * @param serviceTypes 服务类型列表
     * @return 供应商列表
     */
    public List<CgoSupplierInfo> selectSuppliersByServiceAreasAndTypes(@Param("serviceAreas") List<String> serviceAreas, 
                                                                        @Param("serviceTypes") List<String> serviceTypes);
}
