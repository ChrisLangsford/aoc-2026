package dev.aoc.solution;

import dev.aoc.input.PuzzleInput;

/**
 * The solution for one day. Implementations annotated with {@code @Component} are picked
 * up automatically. Answers may be any type and are displayed using
 * {@link String#valueOf(Object)}.
 */
public interface Solution {

	int day();

	Object part1(PuzzleInput input);

	Object part2(PuzzleInput input);

}
