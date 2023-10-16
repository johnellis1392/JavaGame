package rp.game;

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

public class Main {

    private static final int FRAME_RATE = 60;
    private static final int FRAME_RATE_DELTA = 1000 / FRAME_RATE;

    private Window window;
    private EventManager eventManager;

    public void run() {
        setup();
        start();
        loop();
        stop();
    }

    private void setup() {
        this.window = Window.get();
        this.eventManager = new EventManagerImpl(this.window);
    }

    private void start() {
        this.window.start();
        this.eventManager.start();
    }

    private void stop() {
        this.window.stop();
        this.eventManager.stop();
    }

    private float r = 0.0f;
    private float g = 0.0f;
    private float b = 0.0f;
    private float a = 0.0f;
    private void update(final long deltaTime) {
        final float dc = 0.05f;
        r += dc;
        if (r >= 1.0f) { r = 0.0f; g += dc; }
        if (g >= 1.0f) { g = 0.0f; b += dc; }
        if (b >= 1.0f) { b = 0.0f; }
    }

    private void render() {
        glClearColor(r, g, b, a);
        this.window.render();
    }

    private void loop() {
        long previousTime, deltaTime;
        long currentTime = System.currentTimeMillis();

        glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        while (!this.window.shouldClose()) {
            previousTime = currentTime;
            currentTime = System.currentTimeMillis();
            deltaTime = currentTime - previousTime;

            update(deltaTime);
            render();
            glfwPollEvents();

            try {
                Thread.sleep(Math.max(0, FRAME_RATE_DELTA - deltaTime));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) {
        new Main().run();
    }
}