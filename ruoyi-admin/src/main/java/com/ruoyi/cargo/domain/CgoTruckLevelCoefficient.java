package com.ruoyi.cargo.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 客户级别与利润系数对象 cgo_truck_level_coefficient
 * 
 * @author A1
 * @date 2025-01-24
 */
public class CgoTruckLevelCoefficient extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增主键 */
    private Long id;

    /** 用户等级，V1,V2,V3 */
    @Excel(name = "用户等级")
    private String levelCode;

    /** 利润系数 */
    @Excel(name = "利润系数")
    private BigDecimal profitCoefficient;

    /** 是否删除，0否1是 */
    private Long isDeleted;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setLevelCode(String levelCode) 
    {
        this.levelCode = levelCode;
    }

    public String getLevelCode() 
    {
        return levelCode;
    }
    public void setProfitCoefficient(BigDecimal profitCoefficient) 
    {
        this.profitCoefficient = profitCoefficient;
    }

    public BigDecimal getProfitCoefficient() 
    {
        return profitCoefficient;
    }
    public void setIsDeleted(Long isDeleted) 
    {
        this.isDeleted = isDeleted;
    }

    public Long getIsDeleted() 
    {
        return isDeleted;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("levelCode", getLevelCode())
            .append("profitCoefficient", getProfitCoefficient())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}