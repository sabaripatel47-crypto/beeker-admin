package com.ruoyi.cargo.service.impl;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.UUID;
import java.io.File;

import com.ruoyi.cargo.service.IOrderNumberService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.framework.config.ServerConfig;
import com.ruoyi.user.domain.CgoCompanyInfo;
import com.ruoyi.user.domain.CgoCompanyUserInfo;
import com.ruoyi.user.service.ICgoCompanyInfoService;
import com.ruoyi.user.service.ICgoCompanyUserInfoService;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cargo.mapper.CgoProjectOrderInfoMapper;
import com.ruoyi.cargo.domain.CgoProjectOrderInfo;
import com.ruoyi.cargo.service.ICgoProjectOrderInfoService;
import com.ruoyi.cargo.service.ISysNotifyService;
import com.ruoyi.cargo.domain.SysNotify;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.github.pagehelper.PageInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 项目订单信息Service业务层处理
 * 
 * @author A1
 * @date 2025-01-24
 */
@Service
public class CgoProjectOrderInfoServiceImpl implements ICgoProjectOrderInfoService 
{
    private static final Logger log = LoggerFactory.getLogger(CgoProjectOrderInfoServiceImpl.class);
    
    @Autowired
    private CgoProjectOrderInfoMapper cgoProjectOrderInfoMapper;
    
    @Autowired
    private ISysNotifyService sysNotifyService;
    
    @Autowired
    private ISysUserService sysUserService;
    
    @Autowired
    private ServerConfig serverConfig;

    @Autowired
    private ICgoCompanyUserInfoService cgoCompanyUserInfoService;

    @Autowired
    private ICgoCompanyInfoService cgoCompanyInfoService;

    @Autowired
    private IOrderNumberService orderNumberService;

    /**
     * 查询项目订单信息
     * 
     * @param id 项目订单信息主键
     * @return 项目订单信息
     */
    @Override
    public CgoProjectOrderInfo selectCgoProjectOrderInfoById(Long id)
    {
        return cgoProjectOrderInfoMapper.selectCgoProjectOrderInfoById(id);
    }

    /**
     * 根据项目订单号查询项目订单详细信息
     * 
     * @param projectOrderNo 项目订单号
     * @return 项目订单信息
     */
    @Override
    public CgoProjectOrderInfo selectCgoProjectOrderInfoByOrderNo(String projectOrderNo)
    {
        if (projectOrderNo == null || projectOrderNo.trim().isEmpty()) {
            log.warn("项目订单号不能为空");
            return null;
        }
        
        CgoProjectOrderInfo orderInfo = cgoProjectOrderInfoMapper.selectCgoProjectOrderInfoByOrderNo(projectOrderNo.trim());
        
        if (orderInfo == null) {
            log.warn("未找到项目订单，订单号：{}", projectOrderNo);
        }
        
        return orderInfo;
    }

    /**
     * 查询项目订单信息列表
     * 
     * @param cgoProjectOrderInfo 项目订单信息
     * @return 项目订单信息
     */
    @Override
    public List<CgoProjectOrderInfo> selectCgoProjectOrderInfoList(CgoProjectOrderInfo cgoProjectOrderInfo)
    {
        try {
            // 企业用户按企业名称过滤
            String userName = SecurityUtils.getUsername();
            CgoCompanyUserInfo userInfo = cgoCompanyUserInfoService.selectCgoCompanyUserInfoByUserName(userName);
            if (userInfo != null) {
                String companyName = cgoCompanyInfoService.selectCgoCompanyInfoById(userInfo.getCompanyId()).getCompanyName();
                cgoProjectOrderInfo.setCustomerCompany(companyName);
            }
        } catch (Exception ignore) {}
        
        // 重新设置分页，确保主查询能够被分页拦截
        // 因为前面可能有其他数据库查询消耗了分页拦截
        com.ruoyi.common.utils.PageUtils.startPage();
        
        List<CgoProjectOrderInfo> list = cgoProjectOrderInfoMapper.selectCgoProjectOrderInfoList(cgoProjectOrderInfo);
        
        // 在返回之前，先创建PageInfo获取总记录数并保存到ThreadLocal
        // 这样即使list被转换为普通List，PageHelper的ThreadLocal中仍然保存着Page对象信息
        PageInfo<CgoProjectOrderInfo> pageInfo = new PageInfo<>(list);
        // PageHelper会在ThreadLocal中保存Page对象，PageInfo会自动从ThreadLocal中获取总记录数
        
        return list;
    }

    /**
     * 新增项目订单信息
     * 
     * @param cgoProjectOrderInfo 项目订单信息
     * @return 结果
     */
    @Override
    public int insertCgoProjectOrderInfo(CgoProjectOrderInfo cgoProjectOrderInfo)
    {
        // 生成项目订单号
        String projectOrderNo = orderNumberService.generateProjectOrderNumber();
        cgoProjectOrderInfo.setProjectOrderNo(projectOrderNo);
        
        // 设置创建人
        if (cgoProjectOrderInfo.getCreator() == null || cgoProjectOrderInfo.getCreator().isEmpty()) {
            cgoProjectOrderInfo.setCreator(SecurityUtils.getUsername());
        }

        try {
            String userName = SecurityUtils.getUsername();
            CgoCompanyUserInfo userInfo = cgoCompanyUserInfoService.selectCgoCompanyUserInfoByUserName(userName);
            if (userInfo != null) {
                cgoProjectOrderInfo.setCustomerName(userInfo.getName());
                cgoProjectOrderInfo.setCustomerEmail(userInfo.getEmail());
                String companyName = cgoCompanyInfoService.selectCgoCompanyInfoById(userInfo.getCompanyId()).getCompanyName();
                cgoProjectOrderInfo.setCustomerCompany(companyName);
                cgoProjectOrderInfo.setCustomerId(userInfo.getId());
            } else {
                // 管理员：从sys_user获取
                SysUser sysUser = sysUserService.selectUserByUserName(userName);
                cgoProjectOrderInfo.setCustomerName(sysUser.getNickName() != null ? sysUser.getNickName() : sysUser.getUserName());
                cgoProjectOrderInfo.setCustomerEmail(sysUser.getEmail());
                cgoProjectOrderInfo.setCustomerCompany("beeker管理员");
                cgoProjectOrderInfo.setCustomerId(sysUser.getUserId());
            }
        } catch (Exception e) {
            // 兜底
            SysUser currentUser = sysUserService.selectUserByUserName(SecurityUtils.getUsername());
            if (currentUser != null) {
                cgoProjectOrderInfo.setCustomerName(currentUser.getNickName() != null ? currentUser.getNickName() : currentUser.getUserName());
                cgoProjectOrderInfo.setCustomerEmail(currentUser.getEmail());
            }
        }

        // 设置创建时间
        cgoProjectOrderInfo.setCreateTime(DateUtils.getNowDate());
        
        // 设置是否删除为0
        cgoProjectOrderInfo.setIsDeleted(0L);
        
        int result = cgoProjectOrderInfoMapper.insertCgoProjectOrderInfo(cgoProjectOrderInfo);
        
        // 如果插入成功，发送通知给管理员
        if (result > 0) {
            try {
//                sendProjectOrderNotification(cgoProjectOrderInfo);
                // 发送系统通知给所有管理员
                try {
                    String title = "新项目订单通知";
                    String content = String.format("有新的项目订单需要处理：  \n订单号：  \t%s\n下单时间：\t%s",
                            projectOrderNo, DateUtils.getChineseFormatNow());
                    sysNotifyService.sendNotifyToAdmins(title, content, "order");
                    log.info("项目订单通知发送成功，订单号：{}", projectOrderNo);
                } catch (Exception e) {
                    log.error("发送项目订单通知失败，订单号：{}", projectOrderNo, e);
                }
            } catch (Exception e) {
                log.error("发送项目询价通知失败", e);
                // 通知发送失败不影响订单创建，只记录日志
            }
        }
        
        return result;
    }
    
    /**
     * 发送项目询价通知给管理员
     * 
     * @param cgoProjectOrderInfo 项目订单信息
     */
    private void sendProjectOrderNotification(CgoProjectOrderInfo cgoProjectOrderInfo) {
        try {
            // 获取所有管理员用户
            List<SysUser> adminUsers = sysUserService.selectUserList(new SysUser());
            
            for (SysUser admin : adminUsers) {
                // 只通知管理员角色的用户
                if (admin.getRoles() != null && admin.getRoles().stream()
                    .anyMatch(role -> "admin".equals(role.getRoleKey()) || "管理员".equals(role.getRoleName()))) {
                    
                    String title = "新项目询价通知";
                    String content = String.format("收到新的项目询价：\n" +
                        "项目订单号：%s\n" +
                        "项目类型：%s\n" +
                        "始发地：%s\n" +
                        "目的地：%s\n" +
                        "客户：%s\n" +
                        "下单时间：%s",
                        cgoProjectOrderInfo.getProjectOrderNo(),
                        cgoProjectOrderInfo.getProjectType(),
                        cgoProjectOrderInfo.getProjectStartPlace(),
                        cgoProjectOrderInfo.getProjectEndPlace(),
                        cgoProjectOrderInfo.getCreator(),
                        DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", cgoProjectOrderInfo.getCreateTime())
                    );
                    
                    SysNotify notify = new SysNotify(admin.getUserId(), title, content, "system");
                    sysNotifyService.sendNotify(notify);
                    
                    log.info("项目询价通知已发送给管理员：{}", admin.getUserName());
                }
            }
        } catch (Exception e) {
            log.error("发送项目询价通知失败", e);
            throw e;
        }
    }

    /**
     * 修改项目订单信息
     * 
     * @param cgoProjectOrderInfo 项目订单信息
     * @return 结果
     */
    @Override
    public int updateCgoProjectOrderInfo(CgoProjectOrderInfo cgoProjectOrderInfo)
    {
        cgoProjectOrderInfo.setUpdateTime(DateUtils.getNowDate());
        return cgoProjectOrderInfoMapper.updateCgoProjectOrderInfo(cgoProjectOrderInfo);
    }

    /**
     * 批量删除项目订单信息
     * 
     * @param ids 需要删除的项目订单信息主键
     * @return 结果
     */
    @Override
    public int deleteCgoProjectOrderInfoByIds(Long[] ids)
    {
        return cgoProjectOrderInfoMapper.deleteCgoProjectOrderInfoByIds(ids);
    }

    /**
     * 删除项目订单信息信息
     * 
     * @param id 项目订单信息主键
     * @return 结果
     */
    @Override
    public int deleteCgoProjectOrderInfoById(Long id)
    {
        return cgoProjectOrderInfoMapper.deleteCgoProjectOrderInfoById(id);
    }
    
    /**
     * 项目附件上传
     * 
     * @param file 上传的文件
     * @param fileRemark 文件备注
     * @return 上传结果信息
     */
    @Override
    public Map<String, Object> uploadProjectFile(MultipartFile file, String fileRemark)
    {
        Map<String, Object> result = new HashMap<>();
        
        try {
            if (file.isEmpty()) {
                result.put("success", false);
                result.put("message", "上传文件不能为空");
                return result;
            }
            
            // 检查文件大小 (限制为50MB)
            if (file.getSize() > 50 * 1024 * 1024) {
                result.put("success", false);
                result.put("message", "文件大小不能超过50MB");
                return result;
            }
            
            // 上传文件路径
            String filePath = RuoYiConfig.getUploadPath() + "/projectFiles";
            
            // 上传并返回新文件名称
            String fileName = FileUploadUtils.upload(filePath, file);
            String url = serverConfig.getUrl() + fileName;
            
            result.put("success", true);
            result.put("message", "文件上传成功");
            result.put("url", url);
            result.put("fileName", fileName);
            result.put("originalFilename", file.getOriginalFilename());
            result.put("fileSize", file.getSize());
            result.put("fileFormat", getFileExtension(file.getOriginalFilename()));
            result.put("fileRemark", fileRemark);
            
            log.info("项目附件上传成功：{}", fileName);
            
        } catch (Exception e) {
            log.error("项目附件上传失败", e);
            result.put("success", false);
            result.put("message", "文件上传失败：" + e.getMessage());
        }
        
        return result;
    }
    
    /**
     * 项目附件下载
     * 
     * @param fileName 文件名
     * @return 文件路径
     */
    @Override
    public String downloadProjectFile(String fileName)
    {
        try {
            String filePath = RuoYiConfig.getUploadPath() + "/projectFiles/" + fileName;
            File file = new File(filePath);
            
            if (!file.exists()) {
                log.warn("项目附件文件不存在：{}", filePath);
                return null;
            }
            
            log.info("项目附件下载：{}", fileName);
            return filePath;
            
        } catch (Exception e) {
            log.error("项目附件下载失败", e);
            return null;
        }
    }
    
    /**
     * 获取文件扩展名
     * 
     * @param fileName 文件名
     * @return 文件扩展名
     */
    private String getFileExtension(String fileName) {
        if (fileName == null || fileName.lastIndexOf(".") == -1) {
            return "";
        }
        return fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
    }

    /**
     * 模糊匹配订单号查询订单列表
     * 
     * @param orderNoKeyword 订单号关键词（模糊匹配）
     * @return 项目订单信息集合
     */
    @Override
    public List<CgoProjectOrderInfo> selectCgoProjectOrderInfoByOrderNoLike(String orderNoKeyword)
    {
        // 获取当前用户的企业名称，如果是企业用户则返回企业名称，如果是管理员则返回null
        String companyName = null;
        try {
            String userName = SecurityUtils.getUsername();
            CgoCompanyUserInfo companyUserInfo = cgoCompanyUserInfoService.selectCgoCompanyUserInfoByUserName(userName);
            if (companyUserInfo != null && companyUserInfo.getCompanyId() != null) {
                // 企业用户：获取企业名称
                CgoCompanyInfo companyInfo = cgoCompanyInfoService.selectCgoCompanyInfoById(companyUserInfo.getCompanyId());
                if (companyInfo != null) {
                    companyName = companyInfo.getCompanyName();
                }
            }
        } catch (Exception e) {
            log.error("获取企业用户信息失败", e);
        }
        // 如果是管理员，companyName为null，查询所有订单
        
        return cgoProjectOrderInfoMapper.selectCgoProjectOrderInfoByOrderNoLike(orderNoKeyword, companyName);
    }
}
