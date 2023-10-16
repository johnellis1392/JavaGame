package rp.game.events;

import java.util.Objects;

public class KeyEvent extends AbstractEvent {
    public final int key;
    public final int mods;

    public KeyEvent(final int key) {
        this(key, 0);
    }

    public KeyEvent(final int key, final int mods) {
        this.key = key;
        this.mods = mods;
    }

    @Override
    public String toString() {
        return String.format("KeyCode(%d, %d)", this.key, this.mods);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof KeyEvent keyEvent)) return false;
        return key == keyEvent.key && mods == keyEvent.mods;
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, mods);
    }
}
