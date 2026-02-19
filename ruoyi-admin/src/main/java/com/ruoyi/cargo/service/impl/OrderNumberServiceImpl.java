package com.ruoyi.cargo.service.impl;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import com.ruoyi.cargo.service.IOrderNumberService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

/**
 * 订单号生成服务实现
 * 基于Redis实现订单号生成，保证高并发场景下的唯一性
 * 订单号格式：年月日 + 5位顺序数字（如：2025092500001）
 * 三种订单类型共用每日序号，每日序号自动重置
 * 
 * @author A1
 * @date 2025-01-24
 */
@Service
public class OrderNumberServiceImpl implements IOrderNumberService 
{
    private static final Logger logger = LoggerFactory.getLogger(OrderNumberServiceImpl.class);
    
    @Autowired
    private RedisTemplate<String, String> redisTemplate;
    
    // Redis Key前缀，用于存储每日订单序号
    private static final String REDIS_ORDER_NUMBER_KEY = "order:daily:sequence:";
    
    // 订单号日期格式：yyyyMMdd
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyyMMdd");
    
    // 旧版本唯一ID日期格式：yyyyMMddHHmmss
    private static final SimpleDateFormat TIMESTAMP_FORMAT = new SimpleDateFormat("yyyyMMddHHmmss");
    
    private static final Random RANDOM = new Random();

    /**
     * 生成集卡订单号
     * 格式：年月日 + 5位顺序数字（如：2025092500001）
     * 
     * @return 订单号
     */
    @Override
    public String generateTruckOrderNumber()
    {
        return generateDailyOrderNumber();
    }

    /**
     * 生成散货订单号
     * 格式：年月日 + 5位顺序数字（如：2025092500001）
     *
     * @return 订单号
     */
    @Override
    public String generateBulkOrderNumber()
    {
        return generateDailyOrderNumber();
    }

    /**
     * 生成项目订单号
     * 格式：年月日 + 5位顺序数字（如：2025092500001）
     *
     * @return 订单号
     */
    @Override
    public String generateProjectOrderNumber() {
        return generateDailyOrderNumber();
    }

    /**
     * 生成每日订单号（基于Redis实现）
     * 格式：年月日 + 5位顺序数字
     * 三种订单类型共用每日序号，每日自动重置
     * 使用Redis的increment操作保证原子性，确保高并发下唯一性
     * 
     * @return 订单号
     */
    private String generateDailyOrderNumber()
    {
        try {
            // 获取当前日期（格式：yyyyMMdd）
            String dateStr = DATE_FORMAT.format(new Date());
            
            // 构造Redis Key：order:daily:sequence:20250925
            String redisKey = REDIS_ORDER_NUMBER_KEY + dateStr;
            
            // 使用Redis的increment操作原子性地获取并递增序号
            // 这保证了在高并发情况下序号的唯一性
            Long sequence = redisTemplate.opsForValue().increment(redisKey);
            
            // 如果是今天的第一个订单，设置Key的过期时间为2天
            // 这样可以保证第二天Key自动失效，序号从1重新开始
            if (sequence == 1) {
                redisTemplate.expire(redisKey, 2, TimeUnit.DAYS);
            }
            
            // 格式化序号为5位数字（如：00001）
            String sequenceStr = String.format("%05d", sequence);
            
            // 返回完整订单号：年月日 + 5位序号
            String orderNumber = dateStr + sequenceStr;
            
            logger.info("生成订单号成功：{}", orderNumber);
            
            return orderNumber;
            
        } catch (Exception e) {
            logger.error("生成订单号失败，使用备用方案", e);
            // 如果Redis出现异常，使用时间戳+随机数作为备用方案
            return generateFallbackOrderNumber();
        }
    }
    
    /**
     * 备用订单号生成方案（当Redis不可用时）
     * 格式：年月日 + 时分秒 + 3位随机数
     * 
     * @return 订单号
     */
    private String generateFallbackOrderNumber()
    {
        String timestamp = TIMESTAMP_FORMAT.format(new Date());
        int randomNumber = RANDOM.nextInt(1000);
        String randomStr = String.format("%03d", randomNumber);
        
        String orderNumber = timestamp + randomStr;
        logger.warn("使用备用方案生成订单号：{}", orderNumber);
        
        return orderNumber;
    }

    /**
     * 生成唯一标识ID
     * 
     * @param prefix 前缀
     * @return 唯一标识ID
     */
    @Override
    public String generateUniqueId(String prefix)
    {
        String timestamp = TIMESTAMP_FORMAT.format(new Date());
        int randomNumber = RANDOM.nextInt(10000); // 0-9999的四位随机数
        String randomStr = String.format("%04d", randomNumber);
        
        return prefix + timestamp + randomStr;
    }
}
