package rp.game.utils;

public interface Logger {
    enum LogLevel {
        INFO(0),
        DEBUG(1),
        WARN(2),
        ERROR(3);
        public final int code;
        LogLevel(final int code) {
            this.code = code;
        }

        boolean includes(final LogLevel o) {
            return this.code <= o.code;
        }
    }

    LogLevel getLogLevel();

    void log(LogLevel level, String message, Object... args);

    default void info(String message, Object... args) {
        this.log(LogLevel.INFO, message, args);
    }

    default void debug(String message, Object... args) {
        this.log(LogLevel.DEBUG, message, args);
    }

    default void warn(String message, Object... args) {
        this.log(LogLevel.WARN, message, args);
    }

    default void error(String message, Object...args) {
        this.log(LogLevel.ERROR, message, args);
    }
}
