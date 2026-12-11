package io.github.some_example_name.player;

import com.badlogic.gdx.math.Vector2;
import io.github.some_example_name.world.World;


public class PlayerSpawn {
    private static final float playerX = 100;
    private static final float playerY =  200;
    public static final int BLOCK_SIZE = 16;



    public static Vector2 findGroundSpawn(World world, int blockX) {
            for (int y = world.getHEIGHT() - 1; y >= 0; y--) {
                if (world.isSolid(blockX, y)) {
                    return new Vector2(blockX * BLOCK_SIZE, (y + 1) * BLOCK_SIZE);
                }
            }
            return new Vector2(blockX * BLOCK_SIZE, 0);
        }



}
