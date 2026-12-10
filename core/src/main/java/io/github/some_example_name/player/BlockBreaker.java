package io.github.some_example_name.player;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector3;
import io.github.some_example_name.world.World;


    public class BlockBreaker {
        public void update(OrthographicCamera camera, World world) {

           if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
               Vector3 maus = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
               camera.unproject(maus);
                int col = (int) (maus.x / World.TILE);
                int row = (int) (maus.y / World.TILE);

               world.removeBlock(col, row);

           }




        }
    }

