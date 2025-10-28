package rp.game;

//import org.lwjgl.openal.*;
import rp.game.assets.Mesh;
import rp.game.assets.loaders.MaterialLoader;
import rp.game.assets.loaders.MeshLoader;
import rp.game.assets.loaders.ObjLoader;
import rp.game.events.EventManager;
import rp.game.events.EventManagerImpl;
import rp.game.impl.Gameplay;
import rp.game.objects.MeshGameObject;
import rp.game.scenes.SceneManager;
import rp.game.scenes.SceneManagerImpl;
import rp.game.utils.DefaultLogger;

import java.net.URISyntaxException;

import static org.lwjgl.assimp.Assimp.*;
import static org.lwjgl.opengl.GL11.*;

public class Main {

    private static final int FRAME_RATE = 20;
    private static final int FRAME_RATE_DELTA = 1000 / FRAME_RATE;

    private Window window;
    private EventManager eventManager;
    private SceneManager sceneManager;
    private MeshLoader meshLoader;
    private ObjLoader objLoader;
    private MaterialLoader materialLoader;
    private Gameplay gameplay;
    private Context ctx;

    public void run() {
        setup();
        start();
        loop();
        stop();
    }

    private Context createContext() {
        return GameContext.builder()
            .logger(new DefaultLogger())
            .eventManager(this.eventManager)
            .sceneManager(this.sceneManager)
            .meshLoader(this.meshLoader)
            .objLoader(this.objLoader)
            .materialLoader(this.materialLoader)
            .window(this.window)
            .build();
    }

    private void setup() {
        this.window = Window.get();
        this.eventManager = new EventManagerImpl(this.window);
        this.meshLoader = new MeshLoader();
        this.objLoader = new ObjLoader();
        this.materialLoader = new MaterialLoader();
        this.sceneManager = new SceneManagerImpl();

        this.ctx = createContext();
        this.gameplay = new Gameplay(this.ctx);
    }

    private void start() {
        this.window.start();
        this.eventManager.start();

        this.sceneManager.start(this.ctx);
        this.gameplay.onStart();
    }

    private void update(final double deltaTime) {
        this.eventManager.processEvents(this.ctx);
        for (var scene : this.sceneManager.getScenes()) {
            scene.update(this.ctx, deltaTime);
        }
        this.gameplay.onUpdate();
    }

    private void stop() {
        this.window.stop();
        this.eventManager.stop();
        this.sceneManager.stop(this.ctx);
    }

    private void render() {
//        int[] width = new int[1];
//        int[] height = new int[1];
//        this.window.getDimensions(width, height);
//        glViewport(0, 0, width[0], height[0]);

        for (var scene : this.sceneManager.getScenes()) {
            for (var go : scene.getGameObjects()) {
                if (go instanceof MeshGameObject m) {
                    m.render(this.ctx);
                }
            }
        }

        this.window.render();
    }

    private void loop() {
        long previousTime;
        long currentTime = System.currentTimeMillis();
        long deltaTime;

        glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        while (!this.window.shouldClose()) {
            previousTime = currentTime;
            currentTime = System.currentTimeMillis();
            deltaTime = currentTime - previousTime;

            glClear(GL_COLOR_BUFFER_BIT);
            update(deltaTime / 1000.0);

            render();
            this.window.pollEvents();

            try {
                Thread.sleep(Math.max(0, FRAME_RATE_DELTA - (System.currentTimeMillis() - currentTime)));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) {
//        new Main().run();
//            var path = Main.class.getClassLoader().getResource("assets/Cube.blend").toURI().toString();
        var path = Main.class.getClassLoader().getResource("assets/Cube.blend").getFile();
        var aiScene = aiImportFile(path, aiProcess_JoinIdenticalVertices | aiProcess_Triangulate | aiProcess_FixInfacingNormals);
        System.out.println("aiScene: " + aiScene);

        path = Main.class.getClassLoader().getResource("assets/animations/Cube.fbx").getFile();
        var aiScene2 = aiImportFile(path, aiProcess_JoinIdenticalVertices | aiProcess_Triangulate | aiProcess_FixInfacingNormals);
        System.out.println("aiScene2: " + aiScene2);
    }
}