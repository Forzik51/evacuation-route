package com.evacuation.model;

import java.security.PublicKey;
import java.util.*;
public class Graph {
    private final Map<Node, List<Edge>> adjList = new HashMap<>();

    public void addNode(Node node) {
        adjList.putIfAbsent(node, new ArrayList<>());
    }

    public void addEdge(Edge edge) {
        adjList.putIfAbsent(edge.getStart(), new ArrayList<>());
        adjList.putIfAbsent(edge.getEnd(), new ArrayList<>());
        adjList.get(edge.getStart()).add(edge);
        adjList.get(edge.getEnd()).add(edge);
    }

    public List<Edge> getEdgesFromNode(Node node) {
        return adjList.getOrDefault(node, Collections.emptyList());
    }

    public Set<Node> getNodes() {
        return adjList.keySet();
    }

    public List<Edge> getEdges() {
        List<Edge> edges = new ArrayList<>();
        for (List<Edge> edgesList : adjList.values()) {
            edges.addAll(edgesList);
        }
        return edges;
    }

    public void removeEdge(Edge edge) {
        adjList.get(edge.getStart()).remove(edge);
        adjList.get(edge.getEnd()).remove(edge);
    }
}
