package rp.game.scenes;

import rp.game.Context;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SceneManagerImpl implements SceneManager {
    private Map<String, Scene> scenes;

    public SceneManagerImpl() {
        this.scenes = new HashMap<>();
    }

    @Override
    public Collection<Scene> getScenes() {
        return this.scenes.values();
    }

    @Override
    public void loadScene(Context ctx, Scene scene) {
        var sceneName = scene.getName();
        if (!this.scenes.containsKey(sceneName)) {
            this.scenes.put(sceneName, scene);
            scene.start(ctx);
        }
    }

    @Override
    public void start(final Context ctx) {
        for (var scene : this.scenes.values()) {
            scene.start(ctx);
        }
    }

    @Override
    public void update(final Context ctx, final double deltaTime) {
        for (var scene : this.scenes.values()) {
            scene.update(ctx, deltaTime);
        }
    }

    @Override
    public void stop(final Context ctx) {
        for (var scene : this.scenes.values()) {
            scene.stop(ctx);
        }
    }
}
