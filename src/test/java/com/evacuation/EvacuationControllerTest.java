package com.evacuation;

import com.evacuation.controller.EvacuationController;
import com.evacuation.model.GeoJsonRoute;
import com.evacuation.service.RouteService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@SpringBootTest
public class EvacuationControllerTest {

    @Mock
    RouteService routeService;

    @InjectMocks
    EvacuationController evacuationController;

    @Test
    public void getEvacuationRouteTest() {
        when(routeService.generateRouteWithNoFloodZones(anyDouble(),anyDouble(),anyDouble(),anyDouble()))
                .thenReturn(new GeoJsonRoute());

        GeoJsonRoute route = evacuationController.getEvacuationRoute(52.2296756, 21.0122287, 52.406374, 16.9251681);

        assertNotNull(route);
    }
}
