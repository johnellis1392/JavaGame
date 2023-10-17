package rp.game.impl;

import org.joml.Vector3f;
import rp.game.Context;
import rp.game.GLUtils;
import rp.game.events.MouseMotionEvent;
import rp.game.impl.scenes.FirstScene;

public class Gameplay {
    private Context ctx;
    private FirstScene firstScene;

    public Gameplay(final Context ctx) {
        this.ctx = ctx;
        this.firstScene = new FirstScene();
    }

    public void onStart() {
        this.ctx.getSceneManager().loadScene(this.ctx, this.firstScene);
        this.ctx.getEventManager().registerMouseMotionHandler(e -> {
//            System.out.printf("Mouse Position: x=%f, y=%f\n", e.x, e.y);
//            this.firstScene.getPlayer().setPosition((float) e.x, (float) e.y, 0.0f);
        });
    }

    public void onUpdate() {
//        System.out.println("TEST");
//        GLUtils.drawSquare(
//            ctx,
//            new Vector3f(100.0f, 100.0f, 0.0f),
//            1.0f,
//            1.0f,
//            new Vector3f(0.0f, 1.0f, 0.0f)
//        );
    }
}
