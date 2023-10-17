package rp.game.scenes;

import rp.game.Context;
import rp.game.objects.GameObject;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractScene implements Scene {
    protected List<GameObject> gameObjects;

    public AbstractScene() {
        this.gameObjects = new ArrayList<>();
    }

    @Override
    public List<GameObject> getGameObjects() {
        return this.gameObjects;
    }

    @Override
    public void start(final Context ctx) {
        for (var go : this.gameObjects) {
            go.start(ctx);
        }
        this.onStart(ctx);
    }

    protected abstract void onStart(final Context ctx);

    @Override
    public void update(final Context ctx, final double deltaTime) {
        for (var go : this.gameObjects) {
            go.update(ctx, deltaTime);
        }
        this.onUpdate(ctx, deltaTime);
    }

    protected abstract void onUpdate(final Context ctx, final double deltaTime);

    @Override
    public void stop(final Context ctx) {
        for (var go : this.gameObjects) {
            go.stop(ctx);
        }
        this.onStop(ctx);
    }

    protected abstract void onStop(final Context ctx);
}
