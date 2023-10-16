package rp.game.events;

import java.util.Objects;

public class KeyEvent extends AbstractEvent {
    public final int key;
    public final int scancode;
    public final int action;
    public final int mods;

    public KeyEvent(final int key) {
        this(key, 0);
    }

    public KeyEvent(final int key, final int mods) {
        this(key, 0, mods);
    }

    public KeyEvent(final int key, final int action, final int mods) {
        this(key, 0, action, mods);
    }

    public KeyEvent(final int key, final int scancode, final int action, final int mods) {
        this.key = key;
        this.scancode = scancode;
        this.action = action;
        this.mods = mods;
    }

    @Override
    public String toString() {
        return String.format(
            "KeyCode(key=%d, scancode=%d, action=%d, mods=%d)",
            this.key,
            this.scancode,
            this.action,
            this.mods
        );
    }

    // NB: Leaving scancodes out for equals and hashCode since it's not
    // really relevant to uniquely identify an event when we have the other
    // information.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof KeyEvent keyEvent)) return false;
        return key == keyEvent.key
            && action == keyEvent.action
            && mods == keyEvent.mods;
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, action, mods);
    }
}
