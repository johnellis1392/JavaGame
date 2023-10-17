package rp.game.objects;

import org.joml.Vector3f;
import rp.game.Context;

import java.util.ArrayList;
import java.util.List;

public class GameObject {
    protected Transform transform;
    protected List<Component> components;

    public GameObject() {
        this.transform = new Transform();
        this.components = new ArrayList<>();
    }

    public void start(final Context ctx) {
        for (var component : this.components) {
            component.start(ctx);
        }
    }

    public void update(final Context ctx, final double deltaTime) {
        for (var component : this.components) {
            component.update(ctx, deltaTime);
        }
    }

    public void stop(final Context ctx) {
        for (var component : this.components) {
            component.stop(ctx);
        }
    }

    public Transform getTransform() {
        return transform;
    }

    public void setPosition(final float x, final float y, final float z) {
        this.setPosition(new Vector3f(x, y, z));
    }

    public void setPosition(final Vector3f v) {
        this.transform.setPosition(v);
    }
}
