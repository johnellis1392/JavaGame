package rp.game.events;

import rp.game.Context;

import static org.lwjgl.glfw.GLFW.*;
import rp.game.Window;

import java.util.*;

public class EventManagerImpl implements EventManager {
    private static final int MAX_INPUT_EVENTS = 3;
    private final Window window;
    private final Map<Event, ArrayList<EventManager.Callback<Event>>> eventRegistry;
    private final List<Callback<MouseButtonEvent>> mouseButtonHandlers;
    private final List<Callback<MouseMotionEvent>> mouseMotionHandlers;
    private final Queue<Event> inputEvents;
    private final Queue<Event> gameEvents;

    public EventManagerImpl(final Window window) {
        this.window = window;
        this.eventRegistry = new HashMap<>();
        this.mouseButtonHandlers = new ArrayList<>();
        this.mouseMotionHandlers = new ArrayList<>();
        this.inputEvents = new ArrayDeque<>(MAX_INPUT_EVENTS);
        this.gameEvents = new ArrayDeque<>();
    }

    @Override
    public void start() {
        this.register(new KeyEvent(GLFW_KEY_ESCAPE, 0, GLFW_RELEASE, 0), e -> this.window.close());
        this.register(GLFW_KEY_W, GLFW_MOD_SUPER, e -> this.window.close());
        this.window.setKeyCallback(this::handleKeyEvent);
        this.window.setMouseButtonCallback(this::handleMouseButtonEvent);
        this.window.setMouseMotionCallback(this::handleMouseMotionEvent);
    }

    private void handleKeyEvent(final KeyEvent event) {
        this.dispatch(event);
    }

    private void handleMouseButtonEvent(final MouseButtonEvent event) {
        synchronized (this.mouseButtonHandlers) {
            for (var handler : this.mouseButtonHandlers) {
                handler.accept(event);
            }
        }
    }

    private void handleMouseMotionEvent(final MouseMotionEvent event) {
        synchronized (this.mouseMotionHandlers) {
            for (var handler : this.mouseMotionHandlers) {
                handler.accept(event);
            }
        }
    }

    @Override
    public void stop() {
        this.eventRegistry.clear();
        this.inputEvents.clear();
        this.gameEvents.clear();
    }

    @Override
    public void register(final int key, final Callback<Event> callback) {
        this.register(key, 0, callback);
    }

    @Override
    public void register(final int key, final int mods, final Callback<Event> callback) {
        this.register(key, 0, mods, callback);
    }

    @Override
    public void register(final int key, final int action, final int mods, final Callback<Event> callback) {
        this.register(new KeyEvent(key, action, mods), callback);
    }

    @Override
    public void register(final Event event, final Callback<Event> callback) {
        if (this.eventRegistry.containsKey(event)) {
            this.eventRegistry.get(event).add(callback);
        } else {
            this.eventRegistry.put(event, new ArrayList<>() {{
                add(callback);
            }});
        }
    }

    @Override
    public void registerMouseMotionHandler(final Callback<MouseMotionEvent> callback) {
        this.mouseMotionHandlers.add(callback);
    }

    @Override
    public void registerMouseButtonHandler(final Callback<MouseButtonEvent> callback) {
        this.mouseButtonHandlers.add(callback);
    }

    @Override
    public void dispatch(final int key) {
        this.dispatch(key, 0);
    }

    @Override
    public void dispatch(final int key, final int mods) {
        this.dispatch(key, 0, mods);
    }

    @Override
    public void dispatch(final int key, final int action, final int mods) {
        this.dispatch(new KeyEvent(key, action, mods));
    }

    @Override
    public void dispatch(final Event event) {
        if (event instanceof KeyEvent keyEvent) {
            synchronized (this.inputEvents) {
                this.inputEvents.add(keyEvent);
            }
        } else {
            synchronized (this.gameEvents) {
                this.gameEvents.add(event);
            }
        }
    }

    @Override
    public void remove(final int key) {
        this.remove(key, 0);
    }

    @Override
    public void remove(final int key, final int mods) {
        this.remove(key, 0, mods);
    }

    @Override
    public void remove(final int key, final int action, final int mods) {
        this.remove(new KeyEvent(key, action, mods));
    }

    @Override
    public void remove(final Event event) {
        this.eventRegistry.remove(event);
    }

    @Override
    public void processEvents(Context ctx) {
        synchronized (this.inputEvents) {
            while (!this.inputEvents.isEmpty()) {
                var e = this.inputEvents.remove();
                if (this.eventRegistry.containsKey(e)) {
                    for (var c : this.eventRegistry.get(e)) {
                        c.accept(e);
                    }
                }
            }
        }

        synchronized (this.gameEvents) {
            while (!this.gameEvents.isEmpty()) {
                var e = this.gameEvents.remove();
                if (this.eventRegistry.containsKey(e)) {
                    for (var c : this.eventRegistry.get(e)) {
                        c.accept(e);
                    }
                }
            }
        }
    }
}
