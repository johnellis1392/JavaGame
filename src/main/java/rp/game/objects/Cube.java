package rp.game.objects;

import rp.game.Context;

public class Cube extends MeshGameObject {
    public static final String ObjPath = "assets/meshes/Cube.obj";
    public static final String MatPath = "assets/meshes/Cube.mtl";

    @Override
    public void start(final Context ctx) {
        super.start(ctx);
        this.loadMesh(ctx, ObjPath, MatPath);
    }

    @Override
    public void render(Context ctx) {

    }
}
