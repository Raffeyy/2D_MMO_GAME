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
    private Texture woodTex;
    private Texture leafTex;
    private float x;
    private float y;


    private static final int WIDTH  = 1000;
    private static final int HEIGHT = 400;
    private static final int treeHeight = 60;
    private int blockType;
    private int[][] map = new int[HEIGHT][WIDTH];

    public void removeBlock(int col, int row) { map[row][col] = 0; }
    public void setBlock(int col, int row, int blockType){map[row][col] = blockType;}

    public int getHEIGHT() {
        return HEIGHT;
    }
    public int getWidth() {
        return WIDTH;
    }

    private void generate() {
        int groundHeight = 200;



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
            if (MathUtils.randomBoolean(0.1f)) {
                int trunkHeight = 8;
                int trunkPoint = groundHeight + trunkHeight;

                for (int i = 1; i <= trunkHeight; i++) {
                    map[groundHeight + i][col] = 4;
                }

                for (int dy = -2; dy <= 2; dy++) {
                    for (int dx = -1; dx <= 1; dx++) {
                        boolean isCorner =  Math.abs(dx) == 1 && (dy == 0 || dy == 2);
                        if (isCorner) {
                            continue;
                        }

                        int c = col + dx, r = trunkPoint + dy;
                        if (c >= 0 && c < WIDTH && r < HEIGHT) {
                            map[r][c] = 5;
                        }
                    }

                }
            }

        }

    }


    public World() {
        generate();

        grassTex = new Texture("tiles/grass.png");
        dirtTex  = new Texture("tiles/dirt.png");
        stoneTex = new Texture("tiles/stone.png");
        woodTex = new Texture("tiles/wood.png");
        leafTex = new Texture("tiles/leaves.png");

    }

    public void draw(SpriteBatch batch) {
        for (int zeile = 0; zeile < map.length; zeile++) {
            for (int spalte = 0; spalte < map[zeile].length; spalte++) {
                int tile = map[zeile][spalte];
                if (tile == 0) continue;
                Texture tex;
                if (tile == 1) tex = grassTex;
                else if (tile == 2) tex = dirtTex;
                else if (tile == 4) tex = woodTex;
                else if (tile == 5) tex = leafTex;


                 else tex = stoneTex;
                    float hell;

                if (zeile >= 28) hell = 1f;
                else if (zeile >= 20) hell = 0.7f;
                else if (zeile >= 10) hell = 0.45f;
                else hell = 0.25f;
                batch.setColor(hell, hell, hell, 1f);



                     batch.draw(tex, spalte * TILE, zeile * TILE, TILE, TILE);

            }
        }
        batch.setColor(1f, 1f, 1f, 1f);
    }

    public boolean isSolid(float x, float y) {
        int spalte = (int) (x / TILE);
        int zeile  = (int) (y / TILE);
        int baum = (int) (treeHeight / TILE);

        if (zeile < 0 || zeile >= map.length ||spalte < 0 || spalte >= map[0].length) {
            return false;
        }
        return map[zeile][spalte] != 0;
    }

    public int getBlock(int col, int row) {
        if (row < 0 || row >= map.length || col < 0 || col >= map[0].length) return 0;
        return map[row][col];
    }



    public void dispose() {
        grassTex.dispose();
        dirtTex.dispose();
        stoneTex.dispose();
        woodTex.dispose();
        leafTex.dispose();
    }
}
