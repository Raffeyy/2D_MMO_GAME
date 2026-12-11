package io.github.some_example_name.player;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import io.github.some_example_name.world.World;

public class Player {



    private float x;
    private float y;
    private float health = 190;
    private float maxHealth;

    public Player (float startX, float startY) {
        this.x = startX;
        this.y = startY;
        this.maxHealth = 190;
        this.health = maxHealth;

    }
    public float getX() { return x; }
    public float getY() { return y; }
    public float getHealth() { return health; }

    public void setY(float y) {
        this.y = y;
    }

    public void setHealth(float health) {
        this.health = health;
    }

    public void Move (float dx, float dy) {
        x = x + dx;
        y = y + dy;

    }


}
