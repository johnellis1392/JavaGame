package rp.game.utils;

public abstract class AbstractLogger implements Logger {

    @Override
    public abstract LogLevel getLogLevel();

    @Override
    public void log(LogLevel level, String message, Object... args) {
        if (this.getLogLevel().includes(level)) {
            this.log(message, args);
        }
    }

    protected abstract void log(String message, Object... args);
}
