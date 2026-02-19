package com.ruoyi.framework.web.service;

import org.springframework.stereotype.Service;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.exception.ServiceException;

/**
 * 统一登录服务
 * 
 * @author ruoyi
 */
@Service
public class UnifiedLoginService
{
    /**
     * 企业用户登录
     * 注意：这个方法需要在运行时通过反射或接口调用来实现
     * 因为ruoyi-framework模块不能直接依赖ruoyi-admin模块
     */
    public LoginUser loginAsCompanyUser(String email, String password)
    {
        // 这里需要通过Spring的ApplicationContext来获取企业用户服务
        // 或者通过其他方式来实现企业用户登录逻辑
        throw new ServiceException("企业用户登录功能需要在具体实现中完成");
    }
}
