package rp.game.utils;

public class DefaultLogger extends AbstractLogger {
    private static final LogLevel logLevel = Constants.LOG_LEVEL;

    @Override
    public LogLevel getLogLevel() {
        return logLevel;
    }

    @Override
    protected void log(String message, Object... args) {
        System.out.println(String.format(message, args));
    }
}
