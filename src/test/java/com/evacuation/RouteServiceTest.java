package com.evacuation;

import com.evacuation.model.GeoJsonRoute;
import com.evacuation.service.RouteService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class RouteServiceTest {
    @Test
    public void testGenerateRoute() {
        RouteService routeService = new RouteService();
        GeoJsonRoute route = routeService.generateRouteWithNoFloodZones("52.2296756", "21.0122287", "52.406374", "16.9251681", "floodZoneData");

        assertNotNull(route);
        assertEquals(2, route.getCoordinates().size());
    }
}
