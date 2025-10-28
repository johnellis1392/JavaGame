package rp.game.objects;

public class Vertex {
    public final float x;
    public final float y;
    public final float z;
    public final float w;

    public Vertex(float x, float y) {
        this(x, y, 0.0f);
    }

    public Vertex(float x, float y, float z) {
        this(x, y, z, 0.0f);
    }

    public Vertex(float x, float y, float z, float w) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
    }

    public static Vertex from(String[] s) {
        if (s.length == 4) {
            return new Vertex(
                Float.parseFloat(s[1]),
                Float.parseFloat(s[2]),
                Float.parseFloat(s[3])
            );
        } else if (s.length == 5) {
            return new Vertex(
                Float.parseFloat(s[1]),
                Float.parseFloat(s[2]),
                Float.parseFloat(s[3]),
                Float.parseFloat(s[4])
            );
        } else {
            return null;
        }
    }
}
