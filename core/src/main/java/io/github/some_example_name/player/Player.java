package io.github.some_example_name.player;

import com.badlogic.gdx.math.Rectangle;

public class Player {

    private float x;
    private float y;
    private float width = 16;
    private float height = 32;
    private float health;
    private float maxHealth;

    private final Rectangle bounds = new Rectangle();

    public Player(float startX, float startY) {
        this.x = startX;
        this.y = startY;
        this.maxHealth = 190;
        this.health = maxHealth;
        bounds.set(x, y, width, height);
    }

    public float getX() { return x; }
    public float getY() { return y; }
    public float getHealth() { return health; }

    public void setY(float y) {
        this.y = y;
        bounds.setPosition(x, y);
    }

    public void setHealth(float health) {
        this.health = health;
    }

    public void Move(float dx, float dy) {
        x += dx;
        y += dy;
        bounds.setPosition(x, y);   // Hitbox mitbewegen
    }

    // NEU: Hitbox für Kollisionen
    public Rectangle getBounds() {
        return bounds;
    }

    // NEU: Schaden nehmen
    public void damage(float amount) {
        health -= amount;
        if (health < 0) health = 0;
    }

    public boolean isDead() {
        return health <= 0;
    }
}
