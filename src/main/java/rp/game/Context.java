package rp.game;

import rp.game.assets.loaders.MaterialLoader;
import rp.game.assets.loaders.MeshLoader;
import rp.game.assets.loaders.ObjLoader;
import rp.game.events.EventManager;
import rp.game.scenes.SceneManager;
import rp.game.utils.Logger;

public interface Context {
    Logger getLogger();
    EventManager getEventManager();
    SceneManager getSceneManager();
    MeshLoader getMeshLoader();
    ObjLoader getObjLoader();
    MaterialLoader getMaterialLoader();
    Window getWindow();
}
