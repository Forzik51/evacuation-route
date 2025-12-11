package com.evacuation.service;

import com.evacuation.model.*;
import com.evacuation.util.FloodZoneUtil;
import com.evacuation.util.OSMUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import tools.jackson.databind.JsonNode;

import java.util.List;

@Service
public class RouteService {
    private static final Logger logger = LoggerFactory.getLogger(RouteService.class);

    public GeoJsonRoute generateRouteWithNoFloodZones(double startLat, double startLon, double endLat, double endLon) {
        try {
            //Load roads from file GeoJSON
            GeoJsonRoute roads = OSMUtil.loadRoadNetworkFromGeoJson("path/to/file");

            //Load dangerous areas
            JsonNode floodZones = FloodZoneUtil.getFloodZones(startLat, startLon, endLat, endLon);

            Graph graph = new Graph();

            for(Edge edge : graph.getEdges())
            {
                if(FloodZoneUtil.isInFloodZone(edge.getStart(), floodZones) || FloodZoneUtil.isInFloodZone(edge.getEnd(), floodZones)) {
                    graph.removeEdge(edge);
                }
            }

            DijkstraAlgorithm dijkstra = new DijkstraAlgorithm(graph);
            List<Node> shortestPath = dijkstra.calculateShortestPath(startLat, startLon, endLat, endLon);

            return new GeoJsonRoute(shortestPath);
        } catch (Exception e) {
            e.printStackTrace();
            return new GeoJsonRoute();
        }
    }

}
