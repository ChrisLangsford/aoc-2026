package dev.aoc.input;

import java.util.List;

/**
 * A puzzle input. Leading whitespace is preserved because some puzzles depend on it;
 * trailing line breaks are removed.
 */
public record PuzzleInput(String text) {

	public PuzzleInput {
		int end = text.length();
		while (end > 0 && (text.charAt(end - 1) == '\n' || text.charAt(end - 1) == '\r')) {
			end--;
		}
		text = text.substring(0, end);
	}

	public List<String> lines() {
		return text.lines().toList();
	}

}
