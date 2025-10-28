package rp.game.assets.loaders;

import rp.game.Context;
import rp.game.assets.AssetNotFoundException;
import rp.game.assets.Mesh;

import java.io.*;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;

public class MeshLoader {
    public MeshLoader() {}



    public Mesh load(Context ctx, String objPath, String matPath) throws AssetNotFoundException {
        try {
            var obj = ctx.getObjLoader().load(ctx, objPath);
            var mat = ctx.getMaterialLoader().load(ctx, matPath);
            return new Mesh(obj, mat);
        } catch (IOException e) {
            throw new AssetNotFoundException(objPath, e);
        } catch (URISyntaxException e) {
            throw new AssetNotFoundException(objPath, e);
        }
    }
}
