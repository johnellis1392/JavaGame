package rp.game;

import rp.game.events.Event;

import java.util.Map;

public final class Utils {
    private Utils() {}

    public static String stringify(final Map<Event, String> m) {
        var result = new StringBuilder();
        result.append("{");
        for (final var entry : m.entrySet()) {
            result.append(
                    String.format(
                            "%s => %s,",
                            entry.getKey(),
                            entry.getValue()
                    )
            );
        }
        result.append("}");
        return result.toString();
    }
}
