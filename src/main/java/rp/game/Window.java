package rp.game;

import org.lwjgl.*;
import org.lwjgl.glfw.*;
import org.lwjgl.opengl.*;
//import org.lwjgl.openal.*;
import org.lwjgl.system.*;
import rp.game.events.EventManager;
import rp.game.events.KeyEvent;
import rp.game.events.MouseButtonEvent;
import rp.game.events.MouseMotionEvent;
import rp.game.utils.Constants;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.system.MemoryUtil.NULL;

public final class Window {
    private long windowId;

    private static final String WINDOW_TITLE = "Game";
    private static final double ASPECT_RATIO = 16.0 / 9.0;
    private static final int DEFAULT_WINDOW_WIDTH = 800;
    private static final int DEFAULT_WINDOW_HEIGHT = (int) (DEFAULT_WINDOW_WIDTH / ASPECT_RATIO);

    private static Window instance = null;
    private Window() {}

    public void start() {
        if (Constants.DEBUG) {
            System.out.printf("LWJGL Version: %s\n", Version.getVersion());
        }

        GLFWErrorCallback.createPrint(System.err).set();
        if (!glfwInit()) {
            throw new IllegalStateException("Unable to initialize GLFW");
        }

        glfwDefaultWindowHints();
        glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
        glfwWindowHint(GLFW_RESIZABLE, GLFW_TRUE);

        this.windowId = glfwCreateWindow(DEFAULT_WINDOW_WIDTH, DEFAULT_WINDOW_HEIGHT, WINDOW_TITLE, NULL, NULL);
        if (this.windowId == NULL) {
            throw new RuntimeException("Failed to create GLFW Window");
        }

        try (var stack = MemoryStack.stackPush()) {
            var pWidth = stack.mallocInt(1);
            var pHeight = stack.mallocInt(1);
            glfwGetWindowSize(this.windowId, pWidth, pHeight);
            var vidMode = glfwGetVideoMode(glfwGetPrimaryMonitor());
            glfwSetWindowPos(
                    this.windowId,
                    (vidMode.width() - pWidth.get(0)) / 2,
                    (vidMode.height() - pHeight.get(0)) / 2
            );
        }

        glfwMakeContextCurrent(this.windowId);
        glfwSwapInterval(1);
        glfwShowWindow(this.windowId);

        // Init OpenGL
        GL.createCapabilities();
        if (Constants.DEBUG) {
            System.out.printf("OpenGL Version: %s\n", glGetString(GL_VERSION));
        }
    }

    public void render() {
//        glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
        glfwSwapBuffers(this.windowId);
    }

    public void stop() {
        Callbacks.glfwFreeCallbacks(this.windowId);
        glfwDestroyWindow(this.windowId);
        glfwTerminate();
        glfwSetErrorCallback(null).free();
    }

    public boolean shouldClose() {
        return glfwWindowShouldClose(this.windowId);
    }

    public void pollEvents() {
        glfwPollEvents();
    }

    public void close() {
        glfwSetWindowShouldClose(this.windowId, true);
    }

    public void setKeyCallback(final EventManager.Callback<KeyEvent> callback) {
        glfwSetKeyCallback(
            this.windowId,
            (windowId, key, scancode, action, mods) ->
                callback.accept(new KeyEvent(key, scancode, action, mods))
        );
    }

    public void setMouseButtonCallback(final EventManager.Callback<MouseButtonEvent> callback) {
        glfwSetMouseButtonCallback(this.windowId, (windowId, button, action, mods) ->
            callback.accept(new MouseButtonEvent(button, action, mods)));
    }

    public void setMouseMotionCallback(final EventManager.Callback<MouseMotionEvent> callback) {
        glfwSetCursorPosCallback(this.windowId, (windowId, x, y) ->
            callback.accept(new MouseMotionEvent(x, y)));
    }

    public void getDimensions(int[] width, int[] height) {
        glfwGetWindowSize(this.windowId, width, height);
    }

    public static Window get() {
        if (instance == null) {
            instance = new Window();
        }
        return instance;
    }

    public record Config(

    ) {}
}
