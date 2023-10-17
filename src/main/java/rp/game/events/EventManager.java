package rp.game.events;

import org.lwjgl.glfw.GLFWKeyCallbackI;
import rp.game.Context;

import java.util.function.Consumer;

public interface EventManager {
    // Lifecycle Methods
    void start();
    void stop();

    // Event Management Methods
    void register(final int key, final Callback<Event> callback);
    void register(final int key, final int mods, final Callback<Event> callback);
    void register(final int key, final int action, final int mods, final Callback<Event> callback);
    void register(final Event event, final Callback<Event> callback);

    void registerMouseMotionHandler(final Callback<MouseMotionEvent> callback);
    void registerMouseButtonHandler(final Callback<MouseButtonEvent> callback);

    void dispatch(final int key);
    void dispatch(final int key, final int mods);
    void dispatch(final int key, final int action, final int mods);
    void dispatch(final Event event);

    void remove(final int key);
    void remove(final int key, final int mods);
    void remove(final int key, final int action, final int mods);
    void remove(final Event event);

    void processEvents(final Context ctx);

    interface Callback<A extends Event> extends Consumer<A> {}
}
