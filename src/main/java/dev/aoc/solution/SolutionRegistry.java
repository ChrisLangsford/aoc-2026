package dev.aoc.solution;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import dev.aoc.config.AocProperties;

import org.springframework.stereotype.Component;

/** Looks up solutions by day, rejecting duplicate or out-of-range days at startup. */
@Component
public class SolutionRegistry {

	private final Map<Integer, Solution> solutions = new HashMap<>();

	public SolutionRegistry(List<Solution> beans, AocProperties properties) {
		for (Solution solution : beans) {
			String name = solution.getClass().getName();
			if (solution.day() < 1 || solution.day() > properties.days()) {
				throw new IllegalStateException(
						"%s has day %d, expected 1 to %d".formatted(name, solution.day(), properties.days()));
			}
			Solution existing = solutions.putIfAbsent(solution.day(), solution);
			if (existing != null) {
				throw new IllegalStateException("Day %d is claimed by both %s and %s".formatted(solution.day(),
						existing.getClass().getName(), name));
			}
		}
	}

	public Optional<Solution> find(int day) {
		return Optional.ofNullable(solutions.get(day));
	}

}
