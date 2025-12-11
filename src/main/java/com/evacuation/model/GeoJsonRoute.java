package com.evacuation.model;

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.geom.Coordinate;

public class GeoJsonRoute {
    private List<Node> coordinates;

    public GeoJsonRoute() {}

    public GeoJsonRoute(List<Node> coordinates) {
        this.coordinates = coordinates;
    }
    public List<Node> getPoints() {
        return coordinates;
    }

    public void setCoordinates(Node node) {
        this.coordinates.add(node);
    }

    @Override
    public String toString() {
        return "GeoJsonRoute [points=" + coordinates + "]";
    }
}
