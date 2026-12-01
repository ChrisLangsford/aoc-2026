package dev.aoc.input;

/** A puzzle input could not be loaded. The message is shown to the user as is. */
public class PuzzleInputException extends RuntimeException {

	public PuzzleInputException(String message) {
		super(message);
	}

	public PuzzleInputException(String message, Throwable cause) {
		super(message, cause);
	}

}
