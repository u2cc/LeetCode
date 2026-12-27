package com.algorithms.dijkstra;

import java.util.ArrayList;
import java.util.List;

public class Node implements Comparable<Node> {
    public int distance;
    public List<Edge> edges = new ArrayList<>();
    public String name;

    public Node(String name) {
        this.name = name;
    }
    public int compareTo(Node other) {
        return Integer.compare(distance, other.distance);
    }
}
