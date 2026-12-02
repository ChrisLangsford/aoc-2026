package dev.aoc.solution.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import java.util.*;

public class DirectedGraph<T> {
    private final Map<T, List<T>> adjList = new HashMap<>();

    // Add a vertex if it doesn't already exist
    public void addVertex(T vertex) {
        adjList.putIfAbsent(vertex, new ArrayList<>());
    }

    // Add a one-way edge from source -> destination
    public void addEdge(T source, T destination) {
        addVertex(source);
        addVertex(destination);
        adjList.get(source).add(destination);
    }

    // Remove a one-way edge
    public void removeEdge(T source, T destination) {
        List<T> neighbors = adjList.get(source);
        if (neighbors != null) {
            neighbors.remove(destination);
        }
    }

    // Get all outgoing neighbors of a vertex
    public List<T> getNeighbors(T vertex) {
        return adjList.getOrDefault(vertex, Collections.emptyList());
    }

    // Print the graph structure
    public void printGraph() {
        for (Map.Entry<T, List<T>> entry : adjList.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    /**
     * Finds the shortest one-way distance from start to target.
     * If start == target, finds the shortest cycle back to start (at least 1).
     * Returns -1 if no path or cycle exists.
     */
    public int getDistance(T start, T target) {
        if (!adjList.containsKey(start) || !adjList.containsKey(target)) {
            return -1;
        }

        Queue<T> queue = new LinkedList<>();
        Map<T, Integer> distances = new HashMap<>();

        // Seed the queue with immediate neighbors at distance 1
        // Do NOT put 'start' in 'distances' yet so it can be revisited via a cycle
        for (T neighbor : adjList.getOrDefault(start, Collections.emptyList())) {
            if (neighbor.equals(target)) {
                return 1; // Handles direct edges and self-loops (A -> A)
            }
            if (!distances.containsKey(neighbor)) {
                distances.put(neighbor, 1);
                queue.offer(neighbor);
            }
        }

        while (!queue.isEmpty()) {
            T current = queue.poll();
            int currentDist = distances.get(current);

            for (T neighbor : adjList.getOrDefault(current, Collections.emptyList())) {
                if (neighbor.equals(target)) {
                    return currentDist + 1;
                }
                if (!distances.containsKey(neighbor)) {
                    distances.put(neighbor, currentDist + 1);
                    queue.offer(neighbor);
                }
            }
        }

        return -1; // No path or cycle back to target exists
    }

}

