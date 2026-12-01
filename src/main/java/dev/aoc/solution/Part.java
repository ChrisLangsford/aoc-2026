package dev.aoc.solution;

public enum Part {

	ONE(1), TWO(2);

	private final int number;

	Part(int number) {
		this.number = number;
	}

	public int number() {
		return number;
	}

}
