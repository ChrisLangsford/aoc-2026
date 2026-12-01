package dev.aoc.tui;

import java.io.PrintWriter;
import java.time.Clock;
import java.time.LocalDate;
import java.time.Month;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

import dev.aoc.config.AocProperties;
import dev.aoc.input.PuzzleInputException;
import dev.aoc.input.PuzzleInputService;
import dev.aoc.solution.Part;
import dev.aoc.solution.PuzzleRunner;
import dev.aoc.solution.SolutionRegistry;
import org.jline.terminal.Terminal;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.shell.jline.tui.component.flow.ComponentFlow;
import org.springframework.shell.jline.tui.component.flow.SelectItem;
import org.springframework.stereotype.Component;

/** The interactive day and part picker. */
@Component
public class PuzzleMenu {

	private static final String QUIT = "quit";

	private static final String BACK = "back";

	private final Terminal terminal;

	/** The builder is stateful, so each prompt asks for a new one. */
	private final ObjectProvider<ComponentFlow.Builder> flows;

	private final PuzzleRunner runner;

	private final SolutionRegistry registry;

	private final PuzzleInputService inputs;

	private final AocProperties properties;

	private final Clock clock;

	public PuzzleMenu(Terminal terminal, ObjectProvider<ComponentFlow.Builder> flows, PuzzleRunner runner,
			SolutionRegistry registry, PuzzleInputService inputs, AocProperties properties, Clock clock) {
		this.terminal = terminal;
		this.flows = flows;
		this.runner = runner;
		this.registry = registry;
		this.inputs = inputs;
		this.properties = properties;
		this.clock = clock;
	}

	/** Shows the menu until the user chooses to quit. */
	public void run() {
		PrintWriter out = terminal.writer();
		if (Terminal.TYPE_DUMB.equals(terminal.getType()) || Terminal.TYPE_DUMB_COLOR.equals(terminal.getType())) {
			out.println("""
					The menu needs an interactive terminal. Run it from Windows Terminal or PowerShell.
					In IntelliJ, enable "Emulate terminal in output console" in the run configuration.""");
			out.flush();
			return;
		}

		out.printf("%nAdvent of Code %d  (arrows to move, type to filter, Enter to select)%n%n", properties.year());
		out.flush();

		String selectedDay = Integer.toString(defaultDay());
		while (true) {
			String dayChoice = select("Day", dayItems(), selectedDay);
			if (dayChoice == null || QUIT.equals(dayChoice)) {
				return;
			}
			selectedDay = dayChoice;

			String partChoice = select("Part", List.of(SelectItem.of("Part 1", Part.ONE.name()),
					SelectItem.of("Part 2", Part.TWO.name()), SelectItem.of("Back", BACK)), Part.ONE.name());
			if (partChoice == null) {
				return;
			}
			if (!BACK.equals(partChoice)) {
				execute(Integer.parseInt(dayChoice), Part.valueOf(partChoice), out);
			}
		}
	}

	private List<SelectItem> dayItems() {
		List<SelectItem> items = new ArrayList<>();
		for (int day = 1; day <= properties.days(); day++) {
			String label = "Day %02d".formatted(day);
			if (registry.find(day).isEmpty()) {
				label += "  (no solution yet)";
			}
			items.add(SelectItem.of(label, Integer.toString(day)));
		}
		items.add(SelectItem.of("Quit", QUIT));
		return items;
	}

	/** Today's puzzle during the event, otherwise day 1. */
	private int defaultDay() {
		LocalDate today = LocalDate.now(clock.withZone(ZoneOffset.ofHours(-5)));
		boolean eventDay = today.getYear() == properties.year() && today.getMonth() == Month.DECEMBER
				&& today.getDayOfMonth() <= properties.days();
		return eventDay ? today.getDayOfMonth() : 1;
	}

	/**
	 * Shows a single-choice list.
	 * @return the value of the chosen item, or null if nothing was chosen
	 */
	private String select(String title, List<SelectItem> items, String defaultValue) {
		String defaultName = items.stream()
			.filter(item -> item.item().equals(defaultValue))
			.map(SelectItem::name)
			.findFirst()
			.orElse(null);
		var context = flows.getObject()
			.withSingleItemSelector(title)
			.name(title)
			.selectItems(items)
			.defaultSelect(defaultName)
			// Keep the items in the order they were added
			.sort((left, right) -> 0)
			.max(items.size())
			.and()
			.build()
			.run()
			.getContext();
		return context.containsKey(title) ? context.get(title, String.class) : null;
	}

	private void execute(int day, Part part, PrintWriter out) {
		try {
			runner.run(day, part)
				.ifPresentOrElse(
						result -> out.printf("%nDay %d, part %d: %s  (%.3f ms)%n%n", day, part.number(),
								result.answer(), result.elapsed().toNanos() / 1_000_000.0),
						() -> out.printf(
								"%nInput ready at %s%nThere is no solution yet: add Day%02d to dev.aoc.solution.days.%n%n",
								inputs.inputFile(day).toAbsolutePath(), day));
		}
		catch (PuzzleInputException | UnsupportedOperationException ex) {
			out.printf("%n%s%n%n", ex.getMessage());
		}
		catch (RuntimeException | StackOverflowError ex) {
			// A bug in a solution should not end the session
			out.printf("%nDay %d, part %d failed:%n", day, part.number());
			ex.printStackTrace(out);
			out.println();
		}
		out.flush();
	}

}
