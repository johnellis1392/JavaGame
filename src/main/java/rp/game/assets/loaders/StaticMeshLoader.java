package rp.game.assets.loaders;

import org.lwjgl.assimp.*;

import java.io.File;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;

import static org.lwjgl.assimp.Assimp.*;

// NB. Created this class by following this guide here:
// https://lwjglgamedev.gitbooks.io/3d-game-development-with-lwjgl/content/chapter27/chapter27.html
public class StaticMeshLoader {
//    public static Mesh[] load(String path, String texturesDir) throws Exception {
//        return load(path, texturesDir, aiProcess_JoinIdenticalVertices | aiProcess_Triangulate | aiProcess_FixInfacingNormals);
//    }
//
//    public static Mesh[] load(String path, String texturesDir, int flags) throws Exception {
//        var aiScene = aiImportFile(path, flags);
//        if (aiScene == null) {
//            throw new Exception("Error loading model");
//        }
//
//        final var numMaterials = aiScene.mNumMaterials();
//        var aiMaterials = aiScene.mMaterials();
//        var materials = new ArrayList<Material>();
//        for (int i = 0; i < numMaterials; i++) {
//            var aiMaterial = AIMaterial.create(aiMaterials.get(i));
//            processMaterial(aiMaterial, materials, texturesDir);
//        }
//
//        var numMeshes = aiScene.mNumMeshes();
//        var aiMeshes = aiScene.mMeshes();
//        Mesh[] meshes = new Mesh[numMeshes];
//        for (int i = 0; i < numMeshes; i++) {
//            var aiMesh = AIMesh.create(aiMeshes.get(i));
//            Mesh mesh = processMesh(aiMesh, materials);
//            meshes[i] = mesh;
//        }
//
//        return meshes;
//    }
//
//    private static void processMaterial(AIMaterial aiMaterial, List<Material> materials, String texturesDir) {
//        var color = AIColor4D.create();
//        var path = AIString.calloc();
//        Assimp.aiGetMaterialTexture(aiMaterial, aiTextureType_DIFFUSE, 0, path, (IntBuffer) null, null, null, null, null, null);
//        var textPath = path.dataString();
//        Texture texture = null;
//        if (textPath != null && textPath.length() > 0) {
//            var textCache = TextureCache.getInstance();
//            texture = textCache.getTexture(texturesDir + File.separator + textPath);
//        }
//
//        var ambient = Material.DEFAULT_COLOR;
//        var result = aiGetMaterialColor(aiMaterial, AI_MATKEY_COLOR_AMBIENT, aiTextureType_NONE, 0, color);
//        if (result == 0) {
//            ambient = new Vector4f(color.r(), color.g(), color.b(), color.a());
//        }
//
//        var diffuse = Material.DEFAULT_COLOR;
//    }
//
//    private static Mesh processMesh(AIMesh aiMesh, ArrayList<Material> materials) {
//        return null;
//    }
}
