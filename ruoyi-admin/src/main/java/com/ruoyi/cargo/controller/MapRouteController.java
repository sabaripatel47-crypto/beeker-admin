package com.ruoyi.cargo.controller;

import com.ruoyi.cargo.domain.dto.RouteRequestDto;
import com.ruoyi.cargo.service.IGoogleMapsService;
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.core.domain.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.ruoyi.common.core.domain.AjaxResult.error;
import static com.ruoyi.common.core.domain.AjaxResult.success;

@RestController
@RequestMapping("/cargo/map")
public class MapRouteController {

    @Autowired
    private IGoogleMapsService googleMapService;

//    @Anonymous
//    @PostMapping(value = "/route", produces = "application/json;charset=UTF-8")
//    public AjaxResult getRoute(@RequestBody RouteRequestDto dto) {
//        try {
//            return success(googleMapService.getRoute(dto));
//        } catch (Exception e) {
//            return error("路线规划失败");
//        }
//    }
}

