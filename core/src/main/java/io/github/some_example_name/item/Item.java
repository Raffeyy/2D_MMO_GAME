package io.github.some_example_name.item;

import com.badlogic.gdx.graphics.Texture;

public class Item {

    private String dirt;
    private Texture dirt_block;


    public Item(String dirt, Texture texture) {
        this.dirt = new String();
        dirt_block = new Texture("tiles/dirt.png");



    }
    public String getDirt() {
        return dirt;
    }

    public Texture getDirt_block() {
        return dirt_block;
    }
}
