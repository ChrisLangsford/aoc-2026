package dev.aoc.tui;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
class TuiConfig {

	/**
	 * Taking this bean name replaces Spring Shell's command prompt, so the application
	 * opens directly in the puzzle menu.
	 */
	@Bean
	ApplicationRunner springShellApplicationRunner(PuzzleMenu menu) {
		return args -> menu.run();
	}

}
