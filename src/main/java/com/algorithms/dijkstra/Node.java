package com.algorithms.dijkstra;

import java.util.ArrayList;
import java.util.List;

public class Node {
    public List<Edge> edges = new ArrayList<>();
    public String name;

    public Node(String name) {
        this.name = name;
    }
}
