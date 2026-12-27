package com.algorithms.dijkstra;

public class Edge {
    public Node from;
    public Node to;
    public int distance;
    public Edge(Node from, Node to, int distance){
       this.from = from;
       this.to = to;
       this.distance = distance;
    }
}
