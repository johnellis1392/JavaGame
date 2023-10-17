package rp.game;

import rp.game.events.EventManager;
import rp.game.scenes.SceneManager;

public class GameContext implements Context {
    private EventManager eventManager;
    private SceneManager sceneManager;
    private Window window;

    private GameContext() {}

    @Override
    public EventManager getEventManager() {
        return this.eventManager;
    }

    @Override
    public SceneManager getSceneManager() {
        return this.sceneManager;
    }

    @Override
    public Window getWindow() {
        return this.window;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private EventManager eventManager;
        private SceneManager sceneManager;
        private Window window;

        private Builder() {}

        public GameContext build() {
            var ctx = new GameContext();
            ctx.eventManager = this.eventManager;
            ctx.sceneManager = this.sceneManager;
            ctx.window = this.window;
            return ctx;
        }

        public Builder eventManager(final EventManager eventManager) {
            this.eventManager = eventManager;
            return this;
        }

        public Builder sceneManager(final SceneManager sceneManager) {
            this.sceneManager = sceneManager;
            return this;
        }

        public Builder window(final Window window) {
            this.window = window;
            return this;
        }
    }
}
