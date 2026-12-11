package io.github.some_example_name.hud;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.some_example_name.item.Item;


public class Inventory {

    private Texture inventoryFrame;
    private Texture inventorySlot;
    private float x;
    private float y;
    private Item[] items = new Item[40];


    public Inventory() {
        //inventoryFrame = new Texture("items/inventory_bg.png");
        inventorySlot = new Texture("items/slot.png");

    }





    private static final int SCALE = 2;
    public void draw (SpriteBatch batch) {

        for (int row = 0; row < 4; row++) {        // 4 Zeilen
            for (int col = 0; col < 10; col++) {   // je 10 Slots
                float slotX = x + (6 + col * 20) * SCALE;
                float slotY = y + (6 + row * 20) * SCALE;

                batch.draw(inventorySlot, slotX, slotY, 20 * SCALE, 20 * SCALE);
                int index = row * 10 + col;
                if (items[index] != null) {
                    batch.draw(items[index].getDirt_block(), slotX + 2 * SCALE, slotY + 2 * SCALE, 16 * SCALE, 16 * SCALE);
                }
            }
        }




        }
    public Item getItem(int index) {
        return items[index];
    }

            public void removeItem(int index) {
                    items[index] = null;
                }

        public void addItem(Item item) {
        for (int i = 0; i < items.length; i++) {
            if (items[i] == null) {
                items[i] = item;
                return;
            }
        }

        }




    }


