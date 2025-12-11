package com.evacuation.controller;

import com.evacuation.model.GeoJsonRoute;
import com.evacuation.service.RouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EvacuationController {

    @Autowired
    private RouteService routeService;

    @GetMapping("api/evac/route")
    public GeoJsonRoute getEvacuationRoute(@RequestParam Double startLat,
                                           @RequestParam Double startLon,
                                           @RequestParam Double endLat,
                                           @RequestParam Double endLon) {
        try{
            return routeService.generateRouteWithNoFloodZones(startLat, startLon, endLat, endLon);
        } catch (Exception e) {
            return new GeoJsonRoute();
        }
    }
}
