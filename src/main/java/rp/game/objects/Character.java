package rp.game.objects;

import org.joml.Vector3f;
import rp.game.Context;
import rp.game.utils.GLUtils;

public class Character extends MeshGameObject {
    protected Vector3f color;
    protected double speed = 10.0;
    protected double size = 0.25;
    protected double angle = 0.0;

    public Character() {
        super();
        this.components.add(new BasicMovementComponent(this));
        this.color = new Vector3f(1.0f, 0.0f, 0.0f);
        this.transform.setPosition(0.5f, 0.0f, 0.0f);
    }

    @Override
    public void update(final Context ctx, final double deltaTime) {
        super.update(ctx, deltaTime);
        angle += deltaTime;
        if (angle > 3.14) angle = 0.0;
        var v = this.speed * angle;
        var dx = this.size * Math.cos(v);
        var dy = this.size * Math.sin(v);
        this.transform.setPosition((float) dx, (float) dy, 0.0f);
    }

    @Override
    public void render(final Context ctx) {
        GLUtils.drawSquare(
            ctx,
            this.transform.getPosition(),
            (float) this.size,
            this.color
        );
    }
}
