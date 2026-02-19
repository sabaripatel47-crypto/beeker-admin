package com.ruoyi.cargo.domain.dto;

/**
 * 更新订单备注请求类
 */
public class UpdateBulkOrderRemarkRequest {

    private String bulkOrderId;
    private String remark;

    public String getBulkOrderId() { return bulkOrderId; }
    public void setBulkOrderId(String bulkOrderId) { this.bulkOrderId = bulkOrderId; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
}
