package rp.game.objects;

import rp.game.Context;

public abstract class Component {
    protected GameObject gameObject;

    protected Component(final GameObject gameObject) {
        this.gameObject = gameObject;
    }

    public abstract void start(final Context ctx);
    public abstract void update(final Context ctx, final double deltaTime);
    public abstract void stop(final Context ctx);
}
