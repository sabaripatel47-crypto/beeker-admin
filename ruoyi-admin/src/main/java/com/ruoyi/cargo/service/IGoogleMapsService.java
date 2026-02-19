package com.ruoyi.cargo.service;

import com.ruoyi.cargo.domain.dto.RouteRequestDto;

import java.math.BigDecimal;
import java.util.List;

/**
 * Google Maps服务接口
 * 
 * @author A1
 * @date 2025-01-24
 */
public interface IGoogleMapsService 
{
    /**
     * 计算两点之间的距离
     * 
     * @param originLat 起点纬度
     * @param originLng 起点经度
     * @param destinationLat 终点纬度
     * @param destinationLng 终点经度
     * @return 距离（公里）
     */
    public Double calculateDistance(BigDecimal originLat, BigDecimal originLng, 
                                   BigDecimal destinationLat, BigDecimal destinationLng);

    /**
     * 根据地址获取经纬度
     * 
     * @param address 地址
     * @return 经纬度数组 [纬度, 经度]
     */
    public BigDecimal[] getCoordinates(String address);

    /**
     * 验证地址是否有效
     * 
     * @param address 地址
     * @return 是否有效
     */
    public Boolean validateAddress(String address);

    /**
     * 使用Directions API计算路线距离
     * 
     * @param waypoints 路线点列表，包含起点、经停点、终点
     * @return 路线总距离（公里）
     */
    public Double calculateRouteDistance(List<RoutePoint> waypoints);

    /**
     * 判断经停点是否在主要路线上
     * 
     * @param mainRoutePoints 主要路线点（起点、终点）
     * @param stopPoint 经停点
     * @param threshold 判断阈值（公里），默认5公里
     * @return 是否在路线上
     */
    public Boolean isStopPointOnRoute(List<RoutePoint> mainRoutePoints, RoutePoint stopPoint, Double threshold);

    /**
     * 获取路线规划结果
     *
     * @param requestDto 路线规划请求参数
     * @return 路线规划结果
     */
//    public String getRoute(RouteRequestDto requestDto) throws Exception;

    /**
     * 路线点类
     */
    class RoutePoint {
        private BigDecimal latitude;
        private BigDecimal longitude;
        private String address;

        public RoutePoint(BigDecimal latitude, BigDecimal longitude) {
            this.latitude = latitude;
            this.longitude = longitude;
        }

        public RoutePoint(BigDecimal latitude, BigDecimal longitude, String address) {
            this.latitude = latitude;
            this.longitude = longitude;
            this.address = address;
        }

        public BigDecimal getLatitude() {
            return latitude;
        }

        public void setLatitude(BigDecimal latitude) {
            this.latitude = latitude;
        }

        public BigDecimal getLongitude() {
            return longitude;
        }

        public void setLongitude(BigDecimal longitude) {
            this.longitude = longitude;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }
    }
}
