package dev.aoc.solution.days;

import dev.aoc.input.PuzzleInput;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Day01Test {

    final String INPUT = "57\n" +
            "57\n" +
            "55\n" +
            "57\n" +
            "76\n" +
            "78\n" +
            "57\n" +
            "45\n" +
            "43\n" +
            "78\n" +
            "43\n" +
            "76\n" +
            "43\n" +
            "78\n" +
            "57\n" +
            "45\n" +
            "57\n" +
            "76\n" +
            "43\n" +
            "43\n" +
            "76";

    @Test
    void part1() {
        assertEquals(186276, new Day01().part1(new PuzzleInput(INPUT)));
    }

    @Test
    void part2() {
        assertEquals(193050, new Day01().part2(new PuzzleInput(INPUT)));
    }
}