package rp.game.events;

import java.util.Objects;

public class MouseMotionEvent implements Event {
    public final double x;
    public final double y;

    public MouseMotionEvent(double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MouseMotionEvent that)) return false;
        return x == that.x && y == that.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return String.format(
            "MouseMotionEvent(x=%d, y=%d)",
            this.x,
            this.y
        );
    }
}
