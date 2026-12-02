package dev.aoc.solution.utils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DirectedGraphTest {

    DirectedGraph<Character> graph = new DirectedGraph<>();

    @BeforeEach
    void setUp() {

        graph.addVertex('r');
        graph.addVertex('o');
        graph.addVertex('y');
        graph.addVertex('g');
        graph.addVertex('b');
        graph.addVertex('v');

        graph.addEdge('r', 'o');
        graph.addEdge('o', 'y');
        graph.addEdge('y', 'g');
        graph.addEdge('g', 'b');
        graph.addEdge('b', 'v');
        graph.addEdge('v', 'r');

    }

    @Test
    void getDistance1() {
        assertEquals(1, graph.getDistance('r', 'o'));
    }

    @Test
    void getDistance2() {
        assertEquals(2, graph.getDistance('r', 'y'));
    }

    @Test
    void getDistance6() {
        assertEquals(6, graph.getDistance('r', 'r'));
    }
}