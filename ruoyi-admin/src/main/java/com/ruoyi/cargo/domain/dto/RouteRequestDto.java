package com.ruoyi.cargo.domain.dto;

import java.util.List;

public class RouteRequestDto {
    private String origin;
    private String destination;
    private List<String> waypoints;

    public String getOrigin() {
        return origin;
    }
    public void setOrigin(String origin) {
        this.origin = origin;
    }
    public String getDestination() {
        return destination;
    }
    public void setDestination(String destination) {
        this.destination = destination;
    }
    public List<String> getWaypoints() {
        return waypoints;
    }
    public void setWaypoints(List<String> waypoints) {
        this.waypoints = waypoints;
    }
    @Override
    public String toString() {
        return "RouteRequestDto [origin=" + origin + ", destination=" + destination + ", waypoints=" + waypoints + "]";
    }
}
