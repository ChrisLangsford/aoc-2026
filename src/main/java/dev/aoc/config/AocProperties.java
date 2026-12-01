package dev.aoc.config;

import java.net.URI;
import java.nio.file.Path;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

/**
 * Settings under the {@code aoc} prefix.
 *
 * @param year event year
 * @param days number of puzzle days in the event
 * @param baseUrl Advent of Code website
 * @param inputDir folder where puzzle inputs are cached
 * @param session value of the {@code session} cookie from a logged-in browser
 * @param contact optional email or repository URL, sent in the User-Agent so the site
 * owner can reach you about your requests
 */
@ConfigurationProperties("aoc")
public record AocProperties(@DefaultValue("2026") int year, @DefaultValue("12") int days,
		@DefaultValue("https://adventofcode.com") URI baseUrl, @DefaultValue("inputs") Path inputDir,
		@DefaultValue("") String session, @DefaultValue("") String contact) {

	/** Keeps the session cookie out of logs and error messages. */
	@Override
	public String toString() {
		return "AocProperties[year=%d, days=%d, baseUrl=%s, inputDir=%s, session=%s]".formatted(year, days, baseUrl,
				inputDir, session.isBlank() ? "<not set>" : "<redacted>");
	}

}
