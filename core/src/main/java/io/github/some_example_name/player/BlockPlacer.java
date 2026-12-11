package io.github.some_example_name.player;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Vector3;
import io.github.some_example_name.hud.Hotbar;
import io.github.some_example_name.hud.Inventory;
import io.github.some_example_name.item.Item;
import io.github.some_example_name.world.World;

public class BlockPlacer {


    private Item dirtItem;
    private Item stoneItem;
    private Item woodItem;
    private Item leafItem;

    public BlockPlacer() {

        dirtItem = new Item("dirt", new Texture("tiles/dirt.png"));
        stoneItem = new Item("stone", new Texture("tiles/stone.png"));
        woodItem = new Item("wood", new Texture("tiles/wood.png"));
        leafItem = new Item("leaf", new Texture("tiles/leaves.png"));


    }


    public void update(OrthographicCamera camera, World world, Inventory inventory, Hotbar hotbar) {
        if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
            Vector3 maus = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(maus);
            int col = (int) (maus.x / World.TILE);
            int row = (int) (maus.y / World.TILE);

            int block = world.getBlock(col, row);

            if (block != 0) {return;}


            int slot = hotbar.getSelectedSlot();
            Item item = inventory.getItem(slot);
            if (item == null) return;

            int newBlock = 0;
            if ("dirt".equals(item.getDirt()))  newBlock = 2;
            if ("stone".equals(item.getDirt())) newBlock = 3;
            if ("wood".equals(item.getDirt())) newBlock = 4;

            if (newBlock == 0) return;

            world.setBlock(col, row, newBlock);
            inventory.removeItem(slot);






        }


    }
}



