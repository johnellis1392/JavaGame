package rp.game.assets.loaders;

import rp.game.Context;
import rp.game.assets.Mesh;
import rp.game.objects.Vertex;
import rp.game.utils.FileUtils;

import java.io.FileNotFoundException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ObjLoader {
    private Map<String, Mesh.Obj> loadedObjs;

    public ObjLoader() {
        this.loadedObjs = new HashMap<>();
    }

    public Mesh.Obj load(Context ctx, String path) throws FileNotFoundException, URISyntaxException {
        if (this.loadedObjs.containsKey(path)) {
            return this.loadedObjs.get(path);
        }

        var b = new ObjBuilder();
        FileUtils.readFile(path).lines().forEach(line -> {
            var data = line.split("\\s+");
            if (data.length == 0) return;
            switch (data[0]) {
                case "#":
                    // Comment: Skip
                    break;
                case "mtllib":
                    b.mtllib(data[1]);
                    break;
                case "o":
                    b.o(data[1]);
                    break;
                case "v":
                    b.v(data);
                    break;
                case "vn":
                    b.vn(data);
                    break;
                case "vt":
                    b.vt(data);
                    break;
                case "s":
                    b.s(data);
                    break;
                case "usemtl":
                    b.usemtl(data[1]);
                    break;
                case "f":
                    b.f(data);
                    break;
                default:
                    // Other: Skip
                    break;
            }
        });

        var obj = new Mesh.Obj();
        this.loadedObjs.put(path, obj);
        return obj;
    }

    private static class ObjBuilder {
        // Vertices (x, y, z, [w])
        List<Vertex> vs;

        // Vertex Normals (u, [v, w])
        List<Vertex> vns;

        // Texture Coordinates (x, y, z)
        List<Vertex> vts;

        //
        List<Integer> ss;

        // Polygonal Faces
        List<Vertex> fs; // TODO: Fix this

        String o;

        String mtllib;

        String usemtl;

        ObjBuilder() {
            this.vs = new ArrayList<>();
            this.vns = new ArrayList<>();
            this.vts = new ArrayList<>();
            this.ss = new ArrayList<>();
            this.fs = new ArrayList<>();
        }

        void v(String[] s) {
            vs.add(Vertex.from(s));
        }

        void vn(String[] s) {
            vns.add(Vertex.from(s));
        }

        void vt(String[] s) {
            vts.add(Vertex.from(s));
        }

        void s(String[] s) {
            ss.add(Integer.parseInt(s[1]));
        }

        void f(String[] s) {
            // TODO
        }

        void o(String s) {
            this.o = s;
        }

        void mtllib(String s) {
            this.mtllib = s;
        }

        void usemtl(String s) {
            this.usemtl = s;
        }

        Mesh.Obj build() {
            return null;
        }
    }
}
