package rp.game.objects;

import org.joml.Vector3f;
import rp.game.Context;
import rp.game.GLUtils;

public class Character extends MeshGameObject {
    protected Vector3f color;
    protected float size = 0.5f;

    public Character() {
        super();
        this.components.add(new BasicMovementComponent(this));
        this.color = new Vector3f(1.0f, 0.0f, 0.0f);
        this.transform.setPosition(0.25f, 0.25f, 0.0f);
    }

    @Override
    public void update(final Context ctx, final double deltaTime) {
        super.update(ctx, deltaTime);
//        var position = this.transform.getPosition();
//        System.out.printf("x=%f, y=%f\n", position.get(0), position.get(1));
    }

    @Override
    public void render(final Context ctx) {
        GLUtils.drawSquare(
            ctx,
            this.transform.getPosition(),
            this.size,
            this.color
        );
    }
}
