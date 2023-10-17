package rp.game;

import rp.game.events.EventManager;
import rp.game.scenes.SceneManager;

public interface Context {
    EventManager getEventManager();
    SceneManager getSceneManager();
    Window getWindow();
}
