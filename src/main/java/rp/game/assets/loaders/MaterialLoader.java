package rp.game.assets.loaders;

import rp.game.Context;
import rp.game.assets.Mesh;
import rp.game.utils.FileUtils;

import java.io.FileNotFoundException;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;

public class MaterialLoader {
    private Map<String, Mesh.Material> loadedMaterials;

    public MaterialLoader() {
        this.loadedMaterials = new HashMap<>();
    }

    public Mesh.Material load(Context ctx, String path) throws FileNotFoundException, URISyntaxException {
        if (this.loadedMaterials.containsKey(path)) {
            return this.loadedMaterials.get(path);
        }

        var data = FileUtils.readFile(path).lines();

        var mat = new Mesh.Material();
        this.loadedMaterials.put(path, mat);
        return mat;
    }

}
