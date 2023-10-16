package rp.game;

import org.lwjgl.*;
import org.lwjgl.glfw.*;
import org.lwjgl.opengl.*;
//import org.lwjgl.openal.*;
import org.lwjgl.system.*;
import rp.game.events.EventManager;
import rp.game.events.KeyEvent;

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
        GL.createCapabilities();
    }

    public void render() {
        glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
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

    public void close() {
        glfwSetWindowShouldClose(this.windowId, true);
    }

    public void setKeyCallback(final EventManager.Callback callback) {
        glfwSetKeyCallback(
            this.windowId,
            (windowId, key, scancode, action, mods) ->
                callback.accept(new KeyEvent(key, scancode, action, mods))
        );
    }

    public static Window get() {
        if (instance == null) {
            instance = new Window();
        }
        return instance;
    }

//    public long getId() {
//        return this.windowId;
//    }

    public record Config(

    ) {}
}
