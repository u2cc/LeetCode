package com.algorithms.dijkstra;

import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class PathFinder {
    public static void main(String[] args) {
        Node A = new Node("A");
        A.distance = 0;
        Node B = new Node("B");
        Node C = new Node("C");
        Node D = new Node("D");
        Edge AB = new Edge(A, B, 1);
        Edge AC = new Edge(A, C, 4);
        A.edges.add(AB);
        A.edges.add(AC);
        Edge BC = new Edge(B, C, 2);
        Edge BD = new Edge(B, D, 1);
        B.edges.add(BC);
        B.edges.add(BD);
        Edge CD = new Edge(C, D, 3);
        C.edges.add(CD);
        Map<@NotNull Node, @NotNull Integer> distances = new HashMap<>(Map.of(A,0,B, -1, C,-1, D,-1 ));
        Map<Node, Node> parents = new HashMap<>();
        dijkstra(A, distances, parents);
        for(Map.Entry<Node, Integer> entry : distances.entrySet()){
            System.out.println(printPath(parents, entry.getKey()) + " : " + entry.getValue());
        }
    }

    public static void dijkstra(
            Node source,
            Map<Node, Integer> distances,
            Map<Node, Node> parents) {

        PriorityQueue<QueueEntry> queue = new PriorityQueue<>();

        distances.put(source, 0);
        queue.add(new QueueEntry(source, 0));

        while (!queue.isEmpty()) {
            QueueEntry entry = queue.poll();
            // Get the node with the smallest distance, essentially we are visiting the node with the smallest distance first

            Node currentNode = entry.node();
            int currentDistance = entry.distance();

            // Ignore outdated queue entries, we can safely skip them because the distance to the node has already been updated with a smaller distance
            // because the priority queue will always give us the smallest distance first
            if (currentDistance != distances.get(currentNode)) {
                continue;
            }

            for (Edge edge : currentNode.edges) {
                Node neighbor = edge.to;
                int newDistance = currentDistance + edge.distance;
                int oldDistance = distances.get(neighbor);

                if (oldDistance == -1 || newDistance < oldDistance) {
                    // Update the distance and parent for the neighbor node to be polled in the future
                    distances.put(neighbor, newDistance);
                    parents.put(neighbor, currentNode);

                    queue.add(new QueueEntry(neighbor, newDistance));
                }
            }
        }
    }

    public static String printPath(Map<Node, Node> parents, Node node) {
        StringBuilder path = new StringBuilder();
        while (node != null) {
            path.insert(0, node.name + " ");
            node = parents.get(node);
        }
        return path.toString().trim();
    }
}
