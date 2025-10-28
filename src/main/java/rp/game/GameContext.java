package rp.game;

import rp.game.assets.loaders.MaterialLoader;
import rp.game.assets.loaders.MeshLoader;
import rp.game.assets.loaders.ObjLoader;
import rp.game.events.EventManager;
import rp.game.scenes.SceneManager;
import rp.game.utils.Logger;

public class GameContext implements Context {
    private Logger logger;
    private EventManager eventManager;
    private SceneManager sceneManager;
    private MeshLoader meshLoader;
    private ObjLoader objLoader;
    private MaterialLoader materialLoader;
    private Window window;

    private GameContext() {}

    @Override
    public Logger getLogger() {
        return this.logger;
    }

    @Override
    public EventManager getEventManager() {
        return this.eventManager;
    }

    @Override
    public SceneManager getSceneManager() {
        return this.sceneManager;
    }

    @Override
    public MeshLoader getMeshLoader() {
        return this.meshLoader;
    }

    @Override
    public ObjLoader getObjLoader() {
        return this.objLoader;
    }

    @Override
    public MaterialLoader getMaterialLoader() {
        return this.materialLoader;
    }

    @Override
    public Window getWindow() {
        return this.window;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Logger logger;
        private EventManager eventManager;
        private SceneManager sceneManager;
        private MeshLoader meshLoader;
        private ObjLoader objLoader;
        private MaterialLoader materialLoader;
        private Window window;

        private Builder() {}

        public GameContext build() {
            var ctx = new GameContext();
            ctx.logger = this.logger;
            ctx.eventManager = this.eventManager;
            ctx.sceneManager = this.sceneManager;
            ctx.meshLoader = this.meshLoader;
            ctx.objLoader = this.objLoader;
            ctx.materialLoader = this.materialLoader;
            ctx.window = this.window;
            return ctx;
        }

        public Builder logger(final Logger logger) {
            this.logger = logger;
            return this;
        }

        public Builder eventManager(final EventManager eventManager) {
            this.eventManager = eventManager;
            return this;
        }

        public Builder sceneManager(final SceneManager sceneManager) {
            this.sceneManager = sceneManager;
            return this;
        }

        public Builder meshLoader(final MeshLoader meshLoader) {
            this.meshLoader = meshLoader;
            return this;
        }

        public Builder objLoader(final ObjLoader objLoader) {
            this.objLoader = objLoader;
            return this;
        }

        public Builder materialLoader(final MaterialLoader materialLoader) {
            this.materialLoader = materialLoader;
            return this;
        }

        public Builder window(final Window window) {
            this.window = window;
            return this;
        }
    }
}
