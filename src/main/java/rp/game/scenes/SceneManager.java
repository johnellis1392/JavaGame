package rp.game.scenes;

import rp.game.Context;

import java.util.Collection;

public interface SceneManager {
    Collection<Scene> getScenes();
    void loadScene(final Context ctx, Scene scene);

    void start(final Context ctx);
    void update(final Context ctx, final double deltaTime);
    void stop(final Context ctx);
}
