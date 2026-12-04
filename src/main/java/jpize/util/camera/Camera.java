package jpize.util.camera;

import generaloss.spatialmath.matrix.Matrix4f;
import generaloss.spatialmath.vector.Vec2f;
import jpize.context.Jpize;

public abstract class Camera {

    protected int width;
    protected int height;

    public Camera(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public abstract void update();

    public abstract Matrix4f getView();

    public abstract Matrix4f getProjection();

    public abstract Matrix4f getCombined();


    public void resize(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }


    public float getHalfWidth() {
        return width * 0.5F;
    }

    public float getHalfHeight() {
        return height * 0.5F;
    }


    public Vec2f getWorldPointAt(float x, float y) {
        final float[] val = this.getCombined().values;

        final float nx = 2F * x / width  - 1F - val[Matrix4f.M30];
        final float ny = 2F * y / height - 1F - val[Matrix4f.M31];

        final float det = val[Matrix4f.M00] * val[Matrix4f.M11] - val[Matrix4f.M10] * val[Matrix4f.M01];
        return new Vec2f(
            (val[Matrix4f.M11] * nx - val[Matrix4f.M10] * ny) / det,
            (val[Matrix4f.M00] * ny - val[Matrix4f.M01] * nx) / det
        );
    }

    public Vec2f getCursorWorldPos(int index) {
        return this.getWorldPointAt(Jpize.getX(index), Jpize.getY(index));
    }

    public Vec2f getCursorWorldPos() {
        return this.getCursorWorldPos(0);
    }

}
