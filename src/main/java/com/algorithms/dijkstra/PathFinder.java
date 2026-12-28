package com.algorithms.dijkstra;

import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class PathFinder {
    public static void main(String[] args) {
        Node A = new Node("A");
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
        Map<@NotNull String, @NotNull Integer> distances = new HashMap<>(Map.of(A.name,0,B.name, -1, C.name,-1, D.name,-1 ));
        Map<String, Node> parents = new HashMap<>();
        dijkstra(A, distances, parents);
        for(Map.Entry<String, Integer> entry : distances.entrySet()){
            System.out.println(printPath(parents, entry.getKey()) + " : " + entry.getValue());
        }
    }

    public static void dijkstra(
            Node source,
            Map<String, Integer> distances,
            Map<String, Node> parents) {

        PriorityQueue<QueueEntry> queue = new PriorityQueue<>();

        distances.put(source.name, 0);
        queue.add(new QueueEntry(source, 0));

        while (!queue.isEmpty()) {
            QueueEntry queueEntry = queue.poll();
            // Get the node with the smallest distance to reach, essentially we are traversing the closet node first

            Node currentNode = queueEntry.node();
            int currentDistance = queueEntry.distance();

            // Ignore outdated queue entries, we can safely skip them because the distance to the node has already been updated with a smaller distance
            // because the priority queue will always give us the smallest distance first
            if (currentDistance != distances.get(currentNode.name)) {
                continue;
            }

            for (Edge edge : currentNode.edges) {
                //for each edge of the current node, we do two things:
                //1. We calculate the total distance from source to the neighbor node the edge leads to
                //2. If the distance to the neighbor node is so far -1 i.e. not yet reached or greater than the distance through the current node i.e. distance to the neighbor node can be improved, we do:
                //  a. update the distance in the distances map to reflect the latest finding
                //  b. add to PriorityQueue this neighbor node wrapped in an QueueEntry object with the new distance. This queue entry becomes the current node candidate for the next iteration of the while loop
                //  c. update the parents map so that this neighbor node's parent is the current node, so that we can later reconstruct the path from source to this neighbor node
                Node neighbor = edge.to;
                int newDistance = currentDistance + edge.distance;
                int oldDistance = distances.get(neighbor.name);

                if (oldDistance == -1 || newDistance < oldDistance) {
                    // Update the distance and parent for the neighbor node to be polled in the future
                    distances.put(neighbor.name, newDistance);
                    parents.put(neighbor.name, currentNode);

                    queue.add(new QueueEntry(neighbor, newDistance));
                }
            }
        }
    }

    public static String printPath(Map<String, Node> parents, String name) {
        StringBuilder path = new StringBuilder();
        while (name != null) {
            path.insert(0, name + " ");
            Node parent = parents.get(name);
            if(parent == null) {
                break;
            }
            name = parent.name;
        }
        return path.toString().trim();
    }
}
