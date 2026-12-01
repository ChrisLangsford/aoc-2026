package dev.aoc.solution;

import java.time.Duration;
import java.util.Optional;

import dev.aoc.input.PuzzleInput;
import dev.aoc.input.PuzzleInputService;

import org.springframework.stereotype.Service;

/** Loads the input for a day and runs one part of its solution. */
@Service
public class PuzzleRunner {

	private final PuzzleInputService inputs;

	private final SolutionRegistry registry;

	public PuzzleRunner(PuzzleInputService inputs, SolutionRegistry registry) {
		this.inputs = inputs;
		this.registry = registry;
	}

	/**
	 * Runs a puzzle. The input is loaded even when the day has no solution yet, so it is
	 * ready to look at while you write one.
	 * @return the result, or empty if there is no solution class for the day
	 */
	public Optional<Result> run(int day, Part part) {
		PuzzleInput input = inputs.load(day);
		return registry.find(day).map(solution -> {
			long start = System.nanoTime();
			Object answer = switch (part) {
				case ONE -> solution.part1(input);
				case TWO -> solution.part2(input);
			};
			return new Result(String.valueOf(answer), Duration.ofNanos(System.nanoTime() - start));
		});
	}

	public record Result(String answer, Duration elapsed) {
	}

}
