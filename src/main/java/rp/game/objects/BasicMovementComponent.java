package rp.game.objects;

import org.joml.Vector3f;
import rp.game.Context;

public class BasicMovementComponent extends Component {
    private Vector3f center;
    private float radius;

    public BasicMovementComponent(final GameObject gameObject) {
        super(gameObject);
    }

    @Override
    public void start(Context ctx) {
        var window = ctx.getWindow();
        int[] width = new int[1];
        int[] height = new int[1];
        window.getDimensions(width, height);
        this.center = new Vector3f(width[0] / 2.0f, height[0] / 2.0f, 0.0f);
        this.radius = 10.0f;
    }

    @Override
    public void update(Context ctx, double deltaTime) {
//        final double x = this.radius * Math.cos(deltaTime) + this.center.get(0);
//        final double y = this.radius * Math.sin(deltaTime) + this.center.get(1);
//        this.gameObject.setPosition((float) x, (float) y, 0.0f);
    }

    @Override
    public void stop(Context ctx) {

    }
}
