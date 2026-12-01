package dev.aoc;

import dev.aoc.tui.PuzzleMenu;
import org.junit.jupiter.api.Test;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.mockito.Mockito.verify;

@SpringBootTest
class AdventOfCode2026ApplicationTests {

	/** Mocked so that starting the context does not wait for keyboard input. */
	@MockitoBean
	PuzzleMenu menu;

	@Test
	void opensTheMenuOnStartup() {
		verify(menu).run();
	}

}
