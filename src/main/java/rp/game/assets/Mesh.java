package rp.game.assets;

public class Mesh {
    private Obj obj;
    private Material material;

    public Mesh(Obj obj, Material mat) {
        this.obj = obj;
        this.material = mat;
    }

    public static class Obj {
        public Obj() {}
    }

    public static class Material {
        public Material() {}
    }
}
