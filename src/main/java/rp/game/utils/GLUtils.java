package rp.game.utils;

import org.joml.Vector3f;
import rp.game.Context;

import static org.lwjgl.opengl.GL11.*;

public class GLUtils {
    public static void drawSquare(
        final Context ctx,
        final Vector3f position,
        final float size,
        final Vector3f color
    ) {
//        var window = ctx.getWindow();
        glColor3d(color.get(0), color.get(1), color.get(2));
        glBegin(GL_POLYGON);

        float x = position.get(0), y = position.get(1);
//        glVertex2f(x + size, y + size);
//        glVertex2f(x + size, y - size);
//        glVertex2f(x - size, y + size);
//        glVertex2f(x - size, y - size);

        glVertex3f(x, y, 0.0f);
        glVertex3f(x + size, y, 0.0f);
        glVertex3f(x + size, y + size, 0.0f);
        glVertex3f(x, y + size, 0.0f);

        glEnd();
        glFlush();
    }
}
