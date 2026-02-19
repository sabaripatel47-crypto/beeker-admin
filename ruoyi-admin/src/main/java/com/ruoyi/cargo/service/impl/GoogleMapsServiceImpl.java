package com.ruoyi.cargo.service.impl;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.ruoyi.cargo.domain.dto.RouteRequestDto;
import com.ruoyi.cargo.service.IGoogleMapsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Google Maps服务实现
 * 
 * @author A1
 * @date 2025-01-24
 */
@Service
public class GoogleMapsServiceImpl implements IGoogleMapsService 
{
    private static final Logger log = LoggerFactory.getLogger(GoogleMapsServiceImpl.class);
    @Value("${google.maps.api.key:}")
    private String apiKey;

    @Value("${google.maps.api.url:https://maps.googleapis.com/maps/api}")
    private String apiUrl;

    /**
     * 计算两点之间的距离
     * 
     * @param originLat 起点纬度
     * @param originLng 起点经度
     * @param destinationLat 终点纬度
     * @param destinationLng 终点经度
     * @return 距离（公里）
     */
    @Override
    public Double calculateDistance(BigDecimal originLat, BigDecimal originLng, 
                                   BigDecimal destinationLat, BigDecimal destinationLng)
    {
        try {
            String origin = originLat + "," + originLng;
            String destination = destinationLat + "," + destinationLng;
            
            String url = apiUrl + "/directions/json?origin=" + URLEncoder.encode(origin, StandardCharsets.UTF_8.toString()) +
                        "&destination=" + URLEncoder.encode(destination, StandardCharsets.UTF_8.toString()) +
                        "&key=" + apiKey;
            
            String response = sendHttpRequest(url);
            ObjectMapper mapper = new ObjectMapper();
            JsonNode jsonResponse = mapper.readTree(response);
            
            if ("OK".equals(jsonResponse.get("status").asText())) {
                JsonNode route = jsonResponse.get("routes").get(0);
                JsonNode leg = route.get("legs").get(0);
                JsonNode distance = leg.get("distance");
                String distanceText = distance.get("text").asText();
                // 解析距离文本，例如 "100 km" -> 100.0
                return parseDistance(distanceText);
            }
        } catch (Exception e) {
            // 如果API调用失败，使用Haversine公式计算直线距离
//            return calculateHaversineDistance(originLat, originLng, destinationLat, destinationLng);
            return 0.0;
        }
        
        return 0.0;
    }

    /**
     * 根据地址获取经纬度
     * 
     * @param address 地址
     * @return 经纬度数组 [纬度, 经度]
     */
    @Override
    public BigDecimal[] getCoordinates(String address)
    {
        try {
            String url = apiUrl + "/geocode/json?address=" + URLEncoder.encode(address, StandardCharsets.UTF_8.toString()) +
                        "&key=" + apiKey;
            
            String response = sendHttpRequest(url);
            ObjectMapper mapper = new ObjectMapper();
            JsonNode jsonResponse = mapper.readTree(response);
            
            if ("OK".equals(jsonResponse.get("status").asText())) {
                JsonNode location = jsonResponse.get("results")
                    .get(0)
                    .get("geometry")
                    .get("location");
                
                BigDecimal lat = location.get("lat").decimalValue();
                BigDecimal lng = location.get("lng").decimalValue();
                return new BigDecimal[]{lat, lng};
            }
        } catch (Exception e) {
            // 如果API调用失败，返回null
        }
        
        return null;
    }

    /**
     * 验证地址是否有效
     * 
     * @param address 地址
     * @return 是否有效
     */
    @Override
    public Boolean validateAddress(String address)
    {
        try {
            String url = apiUrl + "/geocode/json?address=" + URLEncoder.encode(address, StandardCharsets.UTF_8.toString()) +
                        "&key=" + apiKey;
            
            String response = sendHttpRequest(url);
            ObjectMapper mapper = new ObjectMapper();
            JsonNode jsonResponse = mapper.readTree(response);
            
            return "OK".equals(jsonResponse.get("status").asText()) && 
                   jsonResponse.get("results").size() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 发送HTTP请求
     */
    private String sendHttpRequest(String urlString) throws Exception
    {
        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setConnectTimeout(60000);
        connection.setReadTimeout(60000);
        
        BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;
        
        while ((line = reader.readLine()) != null) {
            response.append(line);
        }
        
        reader.close();
        connection.disconnect();
        
        return response.toString();
    }

    /**
     * 解析距离文本
     */
    private Double parseDistance(String distanceText)
    {
        // 匹配数字，例如 "100 km" -> 100.0
        Pattern pattern = Pattern.compile("([\\d.]+)\\s*km");
        Matcher matcher = pattern.matcher(distanceText);
        
        if (matcher.find()) {
            return Double.parseDouble(matcher.group(1));
        }
        
        return 0.0;
    }

    /**
     * 使用Directions API计算路线距离
     * 
     * @param waypoints 路线点列表，包含起点、经停点、终点
     * @return 路线总距离（公里）
     */
    @Override
    public Double calculateRouteDistance(List<RoutePoint> waypoints)
    {
        if (waypoints == null || waypoints.size() < 2) {
            return 0.0;
        }

        try {
            StringBuilder urlBuilder = new StringBuilder();
            urlBuilder.append(apiUrl).append("/directions/json?");
            
            // 起点
            RoutePoint origin = waypoints.get(0);
            urlBuilder.append("origin=").append(URLEncoder.encode(
                origin.getLatitude() + "," + origin.getLongitude(), StandardCharsets.UTF_8.toString()));
            
            // 终点
            RoutePoint destination = waypoints.get(waypoints.size() - 1);
            urlBuilder.append("&destination=").append(URLEncoder.encode(
                destination.getLatitude() + "," + destination.getLongitude(), StandardCharsets.UTF_8.toString()));
            
            // 经停点
            if (waypoints.size() > 2) {
                urlBuilder.append("&waypoints=");
                for (int i = 1; i < waypoints.size() - 1; i++) {
                    if (i > 1) {
                        urlBuilder.append("|");
                    }
                    RoutePoint waypoint = waypoints.get(i);
                    urlBuilder.append(URLEncoder.encode(
                        waypoint.getLatitude() + "," + waypoint.getLongitude(), StandardCharsets.UTF_8.toString()));
                }
            }
            
            urlBuilder.append("&key=").append(apiKey);
            
            String response = sendHttpRequest(urlBuilder.toString());
            ObjectMapper mapper = new ObjectMapper();
            JsonNode jsonResponse = mapper.readTree(response);
            
            if ("OK".equals(jsonResponse.get("status").asText())) {
                JsonNode route = jsonResponse.get("routes").get(0);
                JsonNode legs = route.get("legs");
                
                double totalDistance = 0.0;
                for (JsonNode leg : legs) {
                    JsonNode distance = leg.get("distance");
                    String distanceText = distance.get("text").asText();
                    totalDistance += parseDistance(distanceText);
                }
                
                return totalDistance;
            }
        } catch (Exception e) {
            // 如果API调用失败，使用Haversine公式计算直线距离
            log.error("Google Maps距离计算失败");
            return null;
        }
        
        return 0.0;
    }

    /**
     * 判断经停点是否在主要路线上
     * 
     * @param mainRoutePoints 主要路线点（起点、终点）
     * @param stopPoint 经停点
     * @param threshold 判断阈值（公里），默认5公里
     * @return 是否在路线上
     */
    @Override
    public Boolean isStopPointOnRoute(List<RoutePoint> mainRoutePoints, RoutePoint stopPoint, Double threshold)
    {
        if (mainRoutePoints == null || mainRoutePoints.size() < 2 || stopPoint == null) {
            return false;
        }

        if (threshold == null) {
            threshold = 5.0; // 默认5公里阈值
        }

        try {
            // 获取主要路线的详细路径
            List<RoutePoint> routePath = getRoutePath(mainRoutePoints);
            if (routePath == null || routePath.isEmpty()) {
                return false;
            }

            // 计算经停点到路线的最短距离
            double minDistance = Double.MAX_VALUE;
            for (RoutePoint routePoint : routePath) {
                double distance = calculateHaversineDistance(
                    stopPoint.getLatitude(), stopPoint.getLongitude(),
                    routePoint.getLatitude(), routePoint.getLongitude()
                );
                minDistance = Math.min(minDistance, distance);
            }

            return minDistance <= threshold;
        } catch (Exception e) {
            // 如果API调用失败，使用简单的直线距离判断
            return calculateHaversineDistance(
                mainRoutePoints.get(0).getLatitude(), mainRoutePoints.get(0).getLongitude(),
                stopPoint.getLatitude(), stopPoint.getLongitude()
            ) <= threshold * 2; // 放宽阈值
        }
    }

    /**
     * 获取路线的详细路径点
     * 
     * @param waypoints 路线点
     * @return 详细路径点列表
     */
    private List<RoutePoint> getRoutePath(List<RoutePoint> waypoints)
    {
        try {
            StringBuilder urlBuilder = new StringBuilder();
            urlBuilder.append(apiUrl).append("/directions/json?");
            
            // 起点
            RoutePoint origin = waypoints.get(0);
            urlBuilder.append("origin=").append(URLEncoder.encode(
                origin.getLatitude() + "," + origin.getLongitude(), StandardCharsets.UTF_8.toString()));
            
            // 终点
            RoutePoint destination = waypoints.get(waypoints.size() - 1);
            urlBuilder.append("&destination=").append(URLEncoder.encode(
                destination.getLatitude() + "," + destination.getLongitude(), StandardCharsets.UTF_8.toString()));
            
            urlBuilder.append("&key=").append(apiKey);
            
            String response = sendHttpRequest(urlBuilder.toString());
            ObjectMapper mapper = new ObjectMapper();
            JsonNode jsonResponse = mapper.readTree(response);
            
            if ("OK".equals(jsonResponse.get("status").asText())) {
                JsonNode route = jsonResponse.get("routes").get(0);
                JsonNode overviewPolyline = route.get("overview_polyline");
                String encodedPolyline = overviewPolyline.get("points").asText();
                
                return decodePolyline(encodedPolyline);
            }
        } catch (Exception e) {
            // 如果API调用失败，返回原始路径点
            return waypoints;
        }
        
        return waypoints;
    }

    /**
     * 解码Google Maps的polyline编码
     * 
     * @param encoded 编码的polyline字符串
     * @return 路径点列表
     */
    private List<RoutePoint> decodePolyline(String encoded)
    {
        List<RoutePoint> poly = new ArrayList<>();
        int index = 0;
        int len = encoded.length();
        int lat = 0;
        int lng = 0;

        while (index < len) {
            int b, shift = 0, result = 0;
            do {
                b = encoded.charAt(index++) - 63;
                result |= (b & 0x1f) << shift;
                shift += 5;
            } while (b >= 0x20);
            int dlat = ((result & 1) != 0 ? ~(result >> 1) : (result >> 1));
            lat += dlat;

            shift = 0;
            result = 0;
            do {
                b = encoded.charAt(index++) - 63;
                result |= (b & 0x1f) << shift;
                shift += 5;
            } while (b >= 0x20);
            int dlng = ((result & 1) != 0 ? ~(result >> 1) : (result >> 1));
            lng += dlng;

            RoutePoint p = new RoutePoint(
                new BigDecimal(lat / 1E5),
                new BigDecimal(lng / 1E5)
            );
            poly.add(p);
        }

        return poly;
    }

    /**
     * 使用Haversine公式计算路线总距离
     */
    private Double calculateHaversineRouteDistance(List<RoutePoint> waypoints)
    {
        if (waypoints == null || waypoints.size() < 2) {
            return 0.0;
        }

        double totalDistance = 0.0;
        for (int i = 0; i < waypoints.size() - 1; i++) {
            RoutePoint current = waypoints.get(i);
            RoutePoint next = waypoints.get(i + 1);
            totalDistance += calculateHaversineDistance(
                current.getLatitude(), current.getLongitude(),
                next.getLatitude(), next.getLongitude()
            );
        }

        return totalDistance;
    }

    /**
     * 使用Haversine公式计算直线距离
     */
    private Double calculateHaversineDistance(BigDecimal lat1, BigDecimal lng1, 
                                            BigDecimal lat2, BigDecimal lng2)
    {
        final int R = 6371; // 地球半径（公里）
        
        double lat1Rad = Math.toRadians(lat1.doubleValue());
        double lat2Rad = Math.toRadians(lat2.doubleValue());
        double deltaLatRad = Math.toRadians(lat2.doubleValue() - lat1.doubleValue());
        double deltaLngRad = Math.toRadians(lng2.doubleValue() - lng1.doubleValue());
        
        double a = Math.sin(deltaLatRad / 2) * Math.sin(deltaLatRad / 2) +
                   Math.cos(lat1Rad) * Math.cos(lat2Rad) *
                   Math.sin(deltaLngRad / 2) * Math.sin(deltaLngRad / 2);
        
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        
        return R * c;
    }

//    /**
//     * 对地址进行 URL Encode
//     */
//    private String encodeAddress(String address) {
//        try {
//            return URLEncoder.encode(address, "UTF-8");
//        } catch (UnsupportedEncodingException e) {
//            return address;
//        }
//    }
//
//    /**
//     * 获取路线信息
//     *
//     * @param dto 路线请求参数
//     * @return 路线信息
//     * @throws Exception 获取路线信息异常
//     */
//    @Override
//    public String getRoute(RouteRequestDto dto) throws Exception {
//        String origin = encodeAddress(dto.getOrigin());
//        String destination = encodeAddress(dto.getDestination());
//
//        StringBuilder url = new StringBuilder("https://maps.googleapis.com/maps/api/directions/json");
//        url.append("?origin=").append(origin)
//                .append("&destination=").append(destination)
//                .append("&key=").append(apiKey);
//
//        if (dto.getWaypoints() != null && !dto.getWaypoints().isEmpty()) {
//            String waypointStr = dto.getWaypoints().stream()
//                    .map(this::encodeAddress)
//                    .collect(Collectors.joining("|"));
//            url.append("&waypoints=").append(waypointStr);
//        }
//
//        log.info("获取路线信息 URL: {}", url);
//
//        // Hutool HttpUtil 发送 GET 请求
//        return HttpUtil.get(url.toString());
//    }

}
