package io.github.some_example_name.hud;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import io.github.some_example_name.player.Player;



public class HealthBar {
    private Texture healthBarFilled;
    private Texture healthFrame;
    private float x;
    private float y;
    private BitmapFont font;

    {
        font = new BitmapFont();
    }

    private Player player;
    {
        player = new Player(150, 100);
    }



    public HealthBar (float x, float y) {


        this.x = (1280 - 212 * SCALE) / 2;
        this.y = y;

        healthBarFilled = new Texture("items/hp_fill.png");
        healthFrame = new Texture("items/hp_frame.png");


    }

    private static final int SCALE = 2;
    public void draw (SpriteBatch batch, Player player) {

        batch.draw(healthFrame, 1050, 670, 200, 20);

        batch.draw(healthBarFilled, 1055, 673, player.getHealth(), 13);

    }

    public void showPlayerHealth(SpriteBatch batch) {
        font.draw(batch, player.getHealth() + "hp", 1050, 700);
    }

}
