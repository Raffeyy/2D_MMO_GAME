package io.github.some_example_name.player;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Vector3;
import io.github.some_example_name.hud.Inventory;
import io.github.some_example_name.item.Item;
import io.github.some_example_name.world.World;

public class BlockBreaker {
    private Item dirtItem;
    private Item stoneItem;
    private Item woodItem;
    private Item leafItem;

    public BlockBreaker() {
        dirtItem  = new Item("dirt",  new Texture("tiles/dirt.png"));
        stoneItem = new Item("stone", new Texture("tiles/stone.png"));
        woodItem = new Item("wood", new Texture("tiles/wood.png"));
        leafItem = new Item("leaf", new Texture("tiles/leaves.png"));

    }

    public void update(OrthographicCamera camera, World world, Inventory inventory) {
        if (Gdx.input.isButtonJustPressed(Input.Buttons.RIGHT)) {
            Vector3 maus = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(maus);
            int col = (int) (maus.x / World.TILE);
            int row = (int) (maus.y / World.TILE);

            int block = world.getBlock(col, row);
            if (block != 0) {
                Item drop = null;
                if (block == 2) drop = dirtItem;
                else if (block == 3) drop = stoneItem;
                else if (block == 4) drop =  woodItem;
                else if (block == 5) drop = leafItem;



                if (drop != null) inventory.addItem(drop);
                world.removeBlock(col, row);
            }
        }
    }
}
