package rp.game.events;

import java.util.Objects;

public class MouseButtonEvent implements Event {
    public final int button;
    public final int action;
    public final int mods;

    public MouseButtonEvent(int button) {
        this(button, 0);
    }

    public MouseButtonEvent(int button, int mods) {
        this(button, 0, mods);
    }

    public MouseButtonEvent(int button, int action, int mods) {
        this.button = button;
        this.action = action;
        this.mods = mods;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MouseButtonEvent that)) return false;
        return button == that.button && action == that.action && mods == that.mods;
    }

    @Override
    public int hashCode() {
        return Objects.hash(button, action, mods);
    }

    @Override
    public String toString() {
        return String.format(
            "MouseEvent(button=%d, action=%d, mods=%d)",
            this.button,
            this.action,
            this.mods
        );
    }
}
