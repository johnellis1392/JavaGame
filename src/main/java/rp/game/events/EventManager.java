package rp.game.events;

import org.lwjgl.glfw.GLFWKeyCallbackI;

import java.util.function.Consumer;

public interface EventManager {
    // Lifecycle Methods
    void start();
    void stop();

    // Event Management Methods
    void register(final int key, final Callback callback);
    void register(final int key, final int mods, final Callback callback);
    void register(final Event event, final Callback callback);
    void dispatch(final int key);
    void dispatch(final int key, final int mods);
    void dispatch(final Event event);
    void remove(final int key);
    void remove(final int key, final int mods);
    void remove(final Event event);

    interface Callback extends Consumer<Event> {}
}
