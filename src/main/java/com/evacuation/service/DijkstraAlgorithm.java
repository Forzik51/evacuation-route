package com.evacuation.service;


import com.evacuation.model.*;

import java.util.*;

public class DijkstraAlgorithm {
    private final Graph graph;
    private final Map<Node, Double> distances = new HashMap<>();
    private final Map<Node, Node> predecessors = new HashMap<>();


    public DijkstraAlgorithm(Graph graph) {
        this.graph = graph;
    }

    public List<Node> calculateShortestPath(double startLat, double startLon, double endLat, double endLon) {
        Node startNode = new Node(startLat, startLon);
        Node endNode = new Node(endLat, endLon);

        for (Node node : graph.getNodes()){
            distances.put(node, Double.MAX_VALUE);
            predecessors.put(node, null);
        }
        distances.put(startNode, 0.0);

        PriorityQueue<Node> queue = new PriorityQueue<>(Comparator.comparingDouble(distances::get));
        queue.add(startNode);

        while (!queue.isEmpty()){
            Node currentNode = queue.poll();
            if (currentNode.equals(endNode))break;

            for (Edge edge : graph.getEdgesFromNode(currentNode)){
                Node neighbor = edge.getEnd();
                double newDistance = distances.get(currentNode) + edge.getLength();
                if (newDistance < distances.get(neighbor)){
                    distances.put(neighbor, newDistance);
                    predecessors.put(neighbor, currentNode);
                    queue.add(neighbor);
                }
            }
        }

        List<Node> shortestPath = new ArrayList<>();
        Node currentNode = endNode;
        while (currentNode != null){
            shortestPath.add(currentNode);
            currentNode = predecessors.get(currentNode);
        }
        Collections.reverse(shortestPath);
        return shortestPath;
    }


}
