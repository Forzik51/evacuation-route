package com.evacuation.model;

import java.util.Objects;

public class Node {
    private double lon;
    private double lat;

    public Node (double lon, double lat) {
        this.lon = lon;
        this.lat = lat;
    }
    public double getLon() {
        return lon;
    }
    public void setLon(double lon) {
        this.lon = lon;
    }
    public double getLat() {
        return lat;
    }
    public void setLat(double lat) {
        this.lat = lat;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Node node = (Node) obj;
        return Double.compare(node.lat, lat) == 0 && Double.compare(node.lon, lon) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(lat, lon);
    }

    @Override
    public String toString() {
        return "LngLatAlt [lon=" + lon + ", lat=" + lat + "]";
    }
}
