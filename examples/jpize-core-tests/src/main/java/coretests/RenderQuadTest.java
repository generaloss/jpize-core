package coretests;

import jpize.context.JpizeApplication;
import jpize.lwjgl.glfw.context.GlfwContextBuilder;
import jpize.lwjgl.glfw.context.GlfwContextManager;
import jpize.opengl.gl.GL;
import jpize.opengl.texture.Texture2D;
import jpize.util.RenderQuad;

public class RenderQuadTest extends JpizeApplication {

    private final Texture2D texture = new Texture2D("/background.png");

    public void init() {
        GL.clearColor(0.3, 0.6, 0.9);
    }

    @Override
    public void render() {
        GL.clearColorBuffer();
        RenderQuad.instance().render(texture);
    }

    @Override
    public void dispose() {
        texture.dispose();
    }

    public static void main(String[] args) {
        GlfwContextBuilder.create(1280, 720, "RenderQuad Test")
            .icon("/icon.png")
            .build()
            .setApp(new RenderQuadTest());

        GlfwContextManager.run();
    }

}