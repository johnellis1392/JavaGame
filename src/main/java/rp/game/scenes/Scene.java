package rp.game.scenes;

import rp.game.Context;
import rp.game.objects.GameObject;

import java.util.List;

public interface Scene {
    // Data Methods
    List<GameObject> getGameObjects();
    String getName();

    // Lifecycle Methods
    void start(final Context ctx);
    void update(final Context ctx, final double deltaTime);
    void stop(final Context ctx);
}
