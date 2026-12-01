package dev.aoc.solution.days;

import dev.aoc.input.PuzzleInput;
import dev.aoc.solution.Solution;

import org.springframework.stereotype.Component;

import java.util.HashMap;

@Component
public class Day01 implements Solution {

	@Override
	public int day() {
		return 1;
	}

	@Override
	public Object part1(PuzzleInput input) {
		HashMap<Integer, Integer> frequencies = new HashMap<>();

		input.lines().forEach(line -> frequencies.merge(Integer.parseInt(line), 1, Integer::sum));
		//sort frequencies by value
		var sorted = frequencies.entrySet().stream().sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue())).toList();

		return sorted.get(0).getKey() * sorted.get(1).getKey() * sorted.get(2).getKey();
	}

	@Override
	public Object part2(PuzzleInput input) {
		HashMap<Integer, Integer> frequencies = new HashMap<>();

		input.lines().forEach(line -> frequencies.merge(Integer.parseInt(line), 1, Integer::sum));
		//sort frequencies by value
		var sorted = frequencies.entrySet().stream().sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue())).toList();

		return sorted.get(sorted.size()-1).getKey() * sorted.get(sorted.size()-2).getKey() * sorted.get(sorted.size()-3).getKey();
	}

}
