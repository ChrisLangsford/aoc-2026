package dev.aoc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class AdventOfCode2026Application {

	public static void main(String[] args) {
		SpringApplication.run(AdventOfCode2026Application.class, args);
	}

}
