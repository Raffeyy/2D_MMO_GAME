package io.github.some_example_name.world;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;

public class World {
    public static final int TILE = 16;

    private Texture grassTex;
    private Texture dirtTex;
    private Texture stoneTex;
    private Texture skyTex;

    private static final int WIDTH  = 200;
    private static final int HEIGHT = 60;
    private int[][] map = new int[HEIGHT][WIDTH];

    private void generate() {
        int groundHeight = 30;

        for (int col = 0; col < WIDTH; col++) {

            groundHeight += MathUtils.random(-1, 1);

            if (groundHeight < 10) groundHeight = 10;
            if (groundHeight > HEIGHT - 10) groundHeight = HEIGHT - 10;

            for (int row = 0; row < HEIGHT; row++) {
                if (row < groundHeight - 5) {
                    map[row][col] = 3;
                } else if (row < groundHeight) {
                    map[row][col] = 2;
                } else if (row == groundHeight) {
                    map[row][col] = 1;
                }

            }
        }
    }

    public World() {
        generate();
        grassTex = new Texture("tiles/grass.png");
        dirtTex  = new Texture("tiles/dirt.png");
        stoneTex = new Texture("tiles/stone.png");
        skyTex   = new Texture("sky.png");
    }

    public void draw(SpriteBatch batch) {
        batch.draw(skyTex, 1000, 0, 6400, 4800);
        for (int zeile = 0; zeile < map.length; zeile++) {
            for (int spalte = 0; spalte < map[zeile].length; spalte++) {
                int tile = map[zeile][spalte];
                if (tile == 0) continue;
                Texture tex;
                if (tile == 1) tex = grassTex;
                else if (tile == 2) tex = dirtTex;
                else tex = stoneTex;
                batch.draw(tex, spalte * TILE, zeile * TILE, TILE, TILE);
            }
        }
    }

    public boolean isSolid(float x, float y) {
        int spalte = (int) (x / TILE);
        int zeile  = (int) (y / TILE);
        if (zeile < 0 || zeile >= map.length || spalte < 0 || spalte >= map[0].length) {
            return false;
        }
        return map[zeile][spalte] != 0;
    }

    public void dispose() {
        grassTex.dispose();
        dirtTex.dispose();
        stoneTex.dispose();
        skyTex.dispose();
    }
}
