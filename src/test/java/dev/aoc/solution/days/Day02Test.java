package dev.aoc.solution.days;

import dev.aoc.input.PuzzleInput;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day02Test {

    String INPUT = "";

    @Test
    void part1_0() {
        final String INPUT = "obbvb";
        assertEquals(16, new Day02().part1(new PuzzleInput(INPUT)));
    }    @Test
    void part1_1() {
        final String INPUT = "roygbv";
        assertEquals(11, new Day02().part1(new PuzzleInput(INPUT)));
    }

    @Test
    void part1_2() {
        final String INPUT = "vbgyor";
        assertEquals(30, new Day02().part1(new PuzzleInput(INPUT)));
    }

    @Test
    void part1_3() {
        final String INPUT = "vvvvvv";
        assertEquals(35, new Day02().part1(new PuzzleInput(INPUT)));
    }

    @Test
    void part2_0() {
        final String INPUT = "rybryb";
        assertEquals(32, new Day02().part2(new PuzzleInput(INPUT)));
    }

    @Test
    void part2_1() {
        final String INPUT = "vrvbvg";
        assertEquals(33, new Day02().part2(new PuzzleInput(INPUT)));
    }

    @Test
    void part2_2() {
        final String INPUT = "groovyyoyo";
        assertEquals(55, new Day02().part2(new PuzzleInput(INPUT)));
    }

    @Test
    void part2_3() {
        final String INPUT = "roygbvroygbvroygbv";
        assertEquals(103, new Day02().part2(new PuzzleInput(INPUT)));
    }
}