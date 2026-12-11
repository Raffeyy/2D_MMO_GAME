package io.github.some_example_name.hud;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.some_example_name.item.Item;


public class Hotbar {

    private Texture hotbarTex;
    private Texture hotbarSlotTex;
    private Texture hotbarSelectedTex;
    private float x, y;
    private int selectedSlot = 0;
    private Inventory inventory;

    public int getSelectedSlot() {
        return selectedSlot;
    }

    public Hotbar(float x, float y) {
        this.x = (1280 - 212 * SCALE) / 2;
        this.y = y;

        hotbarTex = new Texture("items/hotbar_bg.png");
        hotbarSlotTex = new Texture("items/slot.png");
        hotbarSelectedTex = new Texture("items/slot_selected.png");
    }


    private static final int SCALE = 2;

    public void draw(SpriteBatch batch, Inventory inventory) {
        batch.draw(hotbarTex, x, y, 210 * SCALE, 28 * SCALE);

        for (int i = 0; i < 10; i++) {
            float slotX = x + (5 + i * 20) * SCALE;
            float slotY = y + 4 * SCALE;

            Texture tex;

            if (i == selectedSlot) tex = hotbarSelectedTex;
            else tex = hotbarSlotTex;


            batch.draw(tex, slotX, slotY, 20 * SCALE, 20 * SCALE);
            Item item = inventory.getItem(i);
            if (item != null) {
                batch.draw(item.getDirt_block(), slotX + 4 * SCALE, slotY + 4 * SCALE, 12 * SCALE, 12 * SCALE);
            }


        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_1)) {
            selectedSlot = 0;
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_2)) {
            selectedSlot = 1;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_3)) {
            selectedSlot = 2;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_4)) {
            selectedSlot = 3;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_5)) {
            selectedSlot = 4;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_6)) {
            selectedSlot = 5;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_7)) {
            selectedSlot = 6;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_8)) {
            selectedSlot = 7;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_9)) {
            selectedSlot = 8;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_0)) {
            selectedSlot = 9;
        }



    }

    public void update() {




    }

    public void dispose() {
        hotbarTex.dispose();
        hotbarSlotTex.dispose();
        hotbarSelectedTex.dispose();
    }

    public void isHotbarFull( ) {


    }























}
