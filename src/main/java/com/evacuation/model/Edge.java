package com.evacuation.model;

import java.util.Objects;

public class Edge {
    private final Node start;
    private final Node end;
    private final double length;

    public Edge(Node start, Node end, double length) {
        this.start = start;
        this.end = end;
        this.length = length;

    }
    public Node getStart() {
        return start;
    }
    public Node getEnd() {
        return end;
    }
    public double getLength() {
        return length;
    }
}
