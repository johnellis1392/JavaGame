package rp.game.impl.scenes;

import org.joml.Vector3f;
import rp.game.Context;
import rp.game.objects.Character;
import rp.game.objects.Cube;
import rp.game.scenes.AbstractScene;

public class FirstScene extends AbstractScene {
    private final Character player;

    public FirstScene() {
        super();
        this.player = new Character();
        this.gameObjects.add(this.player);
        this.gameObjects.add(new Cube());

//        this.gameObjects.add(new Character() {{
//            this.setPosition(-1.0f, -1.0f, 0.0f);
//            this.color = new Vector3f(1.0f, 0.0f, 0.0f);
//            this.size = 1.0f;
//        }});
//        this.gameObjects.add(new Character() {{
//            this.setPosition(-1.0f, 0.0f, 0.0f);
//            this.color = new Vector3f(0.0f, 1.0f, 0.0f);
//            this.size = 1.0f;
//        }});
//        this.gameObjects.add(new Character() {{
//            this.setPosition(0.0f, 0.0f, 0.0f);
//            this.color = new Vector3f(0.0f, 0.0f, 1.0f);
//            this.size = 1.0f;
//        }});
//        this.gameObjects.add(new Character() {{
//            this.setPosition(0.0f, -1.0f, 0.0f);
//            this.color = new Vector3f(1.0f, 1.0f, 1.0f);
//            this.size = 1.0f;
//        }});
    }

    @Override
    public String getName() {
        return "FirstScene";
    }

    public Character getPlayer() {
        return this.player;
    }

    @Override
    protected void onStart(Context ctx) { }

    @Override
    protected void onUpdate(Context ctx, double deltaTime) { }

    @Override
    protected void onStop(Context ctx) { }
}
