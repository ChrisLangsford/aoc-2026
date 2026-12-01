package dev.aoc.input;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import dev.aoc.config.AocProperties;

import org.springframework.stereotype.Service;

/**
 * Loads puzzle inputs from {@code <input-dir>/<year>/dayNN.txt}, downloading and saving a
 * file the first time it is needed.
 */
@Service
public class PuzzleInputService {

	private final AocClient client;

	private final AocProperties properties;

	public PuzzleInputService(AocClient client, AocProperties properties) {
		this.client = client;
		this.properties = properties;
	}

	public PuzzleInput load(int day) {
		Path file = inputFile(day);
		try {
			if (Files.exists(file)) {
				return new PuzzleInput(Files.readString(file));
			}
			String text = client.fetchInput(day);
			save(file, text);
			return new PuzzleInput(text);
		}
		catch (IOException ex) {
			throw new PuzzleInputException("Could not read or write " + file.toAbsolutePath() + ": " + ex, ex);
		}
	}

	public Path inputFile(int day) {
		return properties.inputDir()
			.resolve(Integer.toString(properties.year()))
			.resolve("day%02d.txt".formatted(day));
	}

	/** Writes through a temporary file so a partial file is never left behind. */
	private static void save(Path file, String text) throws IOException {
		Path directory = file.toAbsolutePath().getParent();
		Files.createDirectories(directory);
		Path temp = Files.createTempFile(directory, "download", ".tmp");
		try {
			Files.writeString(temp, text);
			Files.move(temp, file, StandardCopyOption.ATOMIC_MOVE);
		}
		finally {
			Files.deleteIfExists(temp);
		}
	}

}
