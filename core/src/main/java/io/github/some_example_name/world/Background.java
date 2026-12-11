package io.github.some_example_name.world;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Background {

    private Texture sky, mountain, plains;

    public Background() {
        sky = new Texture("bg_0_himmel.png");
        mountain  = new Texture("bg_2_berge.png");
        plains = new Texture("sky.png");

        mountain.setWrap(Texture.TextureWrap.Repeat, Texture.TextureWrap.ClampToEdge);
    }

    public void draw(SpriteBatch batch, OrthographicCamera cam) {
        float links = cam.position.x - 640;
        float unten = cam.position.y - 360;

        batch.draw(sky, links, unten, 1280, 720);

        int offset = (int) (cam.position.x * 0.25f);
        batch.draw(mountain, links, unten, 1280, 720, offset, 0, 1280, 720, false, false);
    }



}
