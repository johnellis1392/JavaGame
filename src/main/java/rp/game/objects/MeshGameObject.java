package rp.game.objects;

import rp.game.Context;
import rp.game.assets.AssetNotFoundException;
import rp.game.assets.Mesh;

public abstract class MeshGameObject extends GameObject {
    private Mesh mesh;

    public abstract void render(final Context ctx);


    protected void loadMesh(Context ctx, String obj, String mat) {
        try {
            this.mesh = ctx.getMeshLoader().load(ctx, obj, mat);
        } catch (AssetNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public Mesh getMesh() {
        return this.mesh;
    }
}
