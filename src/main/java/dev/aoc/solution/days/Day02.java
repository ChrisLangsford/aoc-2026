package dev.aoc.solution.days;

import dev.aoc.input.PuzzleInput;
import dev.aoc.solution.Solution;
import dev.aoc.solution.utils.DirectedGraph;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class Day02 implements Solution {

    final String START = "R";
    private DirectedGraph<Character> graph;

    public Day02() {
        graph = initGraph();
    }

    private DirectedGraph<Character> initGraph() {
        DirectedGraph<Character> graph = new DirectedGraph<>();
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

        return graph;
    }

    @Override
    public int day() {
        return 2;
    }

    @Override
    public Object part1(PuzzleInput input) {
        char current = 'r';
        int distance = 0;
        String str = input.text();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            System.out.println("Moving from " + current + " to " + c);
            distance += graph.getDistance(current, c);
            System.out.println("Distance =  " + distance);
            current = c;
        }

        return distance;
    }

    @Override
    public Object part2(PuzzleInput input) {
//        String out = customSort("roygbv", input.text());
        String out = customSort("rvbgyo", input.text());

        System.out.println("Input: " + input.text() + " -> " + out);

        return part1(new PuzzleInput(out));

    }

    public static String customSort(String order, String input) {
        // 1. Count frequencies of each character in the input string (assumes ASCII)
        int[] count = new int[128];
        for (char c : input.toCharArray()) {
            count[c]++;
        }

        StringBuilder result = new StringBuilder();

        // 2. Append characters that appear in the custom 'order' string first
        for (char c : order.toCharArray()) {
            while (count[c] > 0) {
                result.append(c);
                count[c]--;
            }
        }
        // 3. Append any remaining characters not specified in 'order'
        for (int i = 0; i < 128; i++) {
            while (count[i] > 0) {
                result.append((char) i);
                count[i]--;
            }
        }

        return result.toString();
    }

}
