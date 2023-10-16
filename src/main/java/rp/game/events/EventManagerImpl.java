package rp.game.events;

import org.lwjgl.*;
import org.lwjgl.glfw.*;
import org.lwjgl.opengl.*;
//import org.lwjgl.openal.*;
import org.lwjgl.system.*;
import rp.game.events.EventManager;
import rp.game.events.EventManagerImpl;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.system.MemoryUtil.NULL;
import org.lwjgl.glfw.GLFWKeyCallbackI;
import rp.game.Window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class EventManagerImpl implements EventManager {
    private final Window window;
    private final Map<Event, ArrayList<EventManager.Callback>> eventRegistry = new HashMap<>();

    public EventManagerImpl(final Window window) {
        this.window = window;
    }

    @Override
    public void start() {
        this.register(new KeyEvent(GLFW_KEY_ESCAPE, 0, GLFW_RELEASE, 0), e -> this.window.close());
        this.register(GLFW_KEY_W, GLFW_MOD_SUPER, e -> this.window.close());
        this.window.setKeyCallback(this::dispatch);
    }

    @Override
    public void stop() {
        this.eventRegistry.clear();
    }

    @Override
    public void register(final int key, final Callback callback) {
        this.register(key, 0, callback);
    }

    @Override
    public void register(final int key, final int mods, final Callback callback) {
        this.register(new KeyEvent(key, mods), callback);
    }

    @Override
    public void register(final Event event, final Callback callback) {
        if (this.eventRegistry.containsKey(event)) {
            this.eventRegistry.get(event).add(callback);
        } else {
            this.eventRegistry.put(event, new ArrayList<>() {{
                add(callback);
            }});
        }
    }

    @Override
    public void dispatch(final int key) {
        this.dispatch(key, 0);
    }

    @Override
    public void dispatch(final int key, final int mods) {
        this.dispatch(new KeyEvent(key, mods));
    }

    @Override
    public void dispatch(final Event event) {
        if (this.eventRegistry.containsKey(event)) {
            for (var callback : this.eventRegistry.get(event)) {
                callback.accept(event);
            }
        }
    }

    @Override
    public void remove(final int key) {
        this.remove(key, 0);
    }

    @Override
    public void remove(final int key, final int mods) {
        this.remove(new KeyEvent(key, mods));
    }

    @Override
    public void remove(final Event event) {
        this.eventRegistry.remove(event);
    }
}
