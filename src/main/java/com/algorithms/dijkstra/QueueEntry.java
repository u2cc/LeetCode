package com.algorithms.dijkstra;

public record QueueEntry (Node node, int distance) implements Comparable<QueueEntry> {
    @Override
    public int compareTo(QueueEntry other) {
        return Integer.compare(this.distance, other.distance);
    }
}