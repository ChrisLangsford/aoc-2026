package dev.aoc.input;

import java.time.Clock;
import java.time.LocalDate;
import java.time.Month;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import dev.aoc.config.AocProperties;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

/** Downloads puzzle inputs from the Advent of Code website. */
@Component
public class AocClient {

	/** Puzzles unlock at midnight US Eastern Standard Time. */
	private static final ZoneOffset UNLOCK_ZONE = ZoneOffset.ofHours(-5);

	private static final DateTimeFormatter UNLOCK_FORMAT = DateTimeFormatter.ofPattern("EEE d MMM yyyy HH:mm z",
			Locale.ENGLISH);

	private final RestClient restClient;

	private final AocProperties properties;

	private final Clock clock;

	public AocClient(RestClient.Builder builder, AocProperties properties, Clock clock) {
		String userAgent = "advent-of-code-java-runner/0.1";
		if (!properties.contact().isBlank()) {
			userAgent += " (contact: " + properties.contact().strip() + ")";
		}
		this.restClient = builder.baseUrl(properties.baseUrl().toString())
			.defaultHeader(HttpHeaders.USER_AGENT, userAgent)
			.build();
		this.properties = properties;
		this.clock = clock;
	}

	public String fetchInput(int day) {
		requireUnlocked(day);
		String session = properties.session().strip();
		if (session.isEmpty()) {
			throw new PuzzleInputException("""
					No Advent of Code session cookie is configured.
					Set aoc.session in application-local.yaml, or the AOC_SESSION environment variable.""");
		}

		String body;
		try {
			body = restClient.get()
				.uri("/{year}/day/{day}/input", properties.year(), day)
				.header(HttpHeaders.COOKIE, "session=" + session)
				.retrieve()
				// Anything but 200 is a failure, so an error page or redirect is never cached
				.onStatus(status -> !status.isSameCodeAs(HttpStatus.OK), (request, response) -> {
					throw new PuzzleInputException(describeFailure(day, response.getStatusCode().value()));
				})
				.body(String.class);
		}
		catch (RestClientException ex) {
			throw new PuzzleInputException("Could not reach " + properties.baseUrl() + ": " + ex.getMessage(), ex);
		}

		if (body == null || body.isBlank()) {
			throw new PuzzleInputException("Advent of Code returned an empty input for day " + day + ".");
		}
		return body;
	}

	/** Avoids sending requests for puzzles that do not exist yet. */
	private void requireUnlocked(int day) {
		ZonedDateTime unlock = LocalDate.of(properties.year(), Month.DECEMBER, day).atStartOfDay(UNLOCK_ZONE);
		if (clock.instant().isBefore(unlock.toInstant())) {
			String localTime = UNLOCK_FORMAT.format(unlock.withZoneSameInstant(ZoneId.systemDefault()));
			throw new PuzzleInputException(
					"Day %d has not unlocked yet. It unlocks at %s (your time).".formatted(day, localTime));
		}
	}

	private static String describeFailure(int day, int status) {
		String hint = switch (status) {
			case 302, 303, 400, 401, 403, 500 -> "Your session cookie is probably wrong or has expired.";
			case 404 -> "The puzzle was not found. It may not be available yet.";
			default -> "Please try again later.";
		};
		return "Could not download the input for day %d (HTTP %d). %s".formatted(day, status, hint);
	}

}
