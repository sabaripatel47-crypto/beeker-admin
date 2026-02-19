package com.ruoyi.cargo.service;

/**
 * 订单号生成服务接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface IOrderNumberService 
{
    /**
     * 生成集卡订单号
     * 格式：JK + 时间戳 + 三位随机数
     * 
     * @return 订单号
     */
    public String generateTruckOrderNumber();

    /**
     * 生成散卡订单号
     * 格式：SH + 时间戳 + 三位随机数
     *
     * @return 订单号
     */
    public String generateBulkOrderNumber();

    /**
     * 生成散卡订单号
     * 格式：proj + 时间戳 + 三位随机数
     *
     * @return 订单号
     */
    public String generateProjectOrderNumber();

    /**
     * 生成唯一标识ID
     * 
     * @param prefix 前缀
     * @return 唯一标识ID
     */
    public String generateUniqueId(String prefix);
}
