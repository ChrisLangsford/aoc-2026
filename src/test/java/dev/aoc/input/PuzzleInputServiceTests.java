package dev.aoc.input;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;

import dev.aoc.config.AocProperties;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.header;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withStatus;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

/** No test here talks to the real website: the HTTP layer is mocked. */
class PuzzleInputServiceTests {

	private static final String URL = "https://aoc.test/2026/day/1/input";

	private static final Instant DAY_1_UNLOCK = Instant.parse("2026-12-01T05:00:00Z");

	@TempDir
	Path dir;

	private MockRestServiceServer server;

	private PuzzleInputService service(String session, Instant now) {
		var properties = new AocProperties(2026, 12, URI.create("https://aoc.test"), dir, session, "");
		RestClient.Builder builder = RestClient.builder();
		server = MockRestServiceServer.bindTo(builder).build();
		var client = new AocClient(builder, properties, Clock.fixed(now, ZoneOffset.UTC));
		return new PuzzleInputService(client, properties);
	}

	@Test
	void readsAnExistingFileWithoutCallingTheWebsite() throws IOException {
		var service = service("", DAY_1_UNLOCK);
		Files.createDirectories(dir.resolve("2026"));
		Files.writeString(service.inputFile(1), "  a\r\nb\r\n");

		assertThat(service.load(1).lines()).containsExactly("  a", "b");
		server.verify();
	}

	@Test
	void downloadsOnceThenUsesTheSavedFile() {
		var service = service("abc123", DAY_1_UNLOCK);
		server.expect(requestTo(URL))
			.andExpect(header(HttpHeaders.COOKIE, "session=abc123"))
			.andExpect(header(HttpHeaders.USER_AGENT, "advent-of-code-java-runner/0.1"))
			.andRespond(withSuccess("  1\n2\n", MediaType.TEXT_PLAIN));

		assertThat(service.load(1).text()).isEqualTo("  1\n2");
		assertThat(service.load(1).text()).isEqualTo("  1\n2");
		assertThat(service.inputFile(1)).hasContent("  1\n2\n");
		server.verify();
	}

	@ParameterizedTest
	@ValueSource(ints = { 302, 400, 404, 500 })
	void doesNotSaveAFailedResponse(int status) {
		var service = service("expired", DAY_1_UNLOCK);
		server.expect(requestTo(URL)).andRespond(withStatus(HttpStatus.valueOf(status)).body("error page"));

		assertThatThrownBy(() -> service.load(1)).isInstanceOf(PuzzleInputException.class)
			.hasMessageContaining("HTTP " + status);
		assertThat(service.inputFile(1)).doesNotExist();
	}

	@Test
	void explainsAMissingSessionWithoutCallingTheWebsite() {
		var service = service(" ", DAY_1_UNLOCK);

		assertThatThrownBy(() -> service.load(1)).hasMessageContaining("AOC_SESSION");
		server.verify();
	}

	@Test
	void doesNotRequestALockedPuzzle() {
		var service = service("abc123", DAY_1_UNLOCK.minusSeconds(1));

		assertThatThrownBy(() -> service.load(1)).hasMessageContaining("has not unlocked yet");
		server.verify();
	}

}
