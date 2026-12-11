package io.github.some_example_name.entity;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import java.awt.*;

public abstract class Entity {
    // Position & Größe
    protected float x, y;
    protected float width, height;

    // Bewegung
    protected float velocityX, velocityY;
    protected float speed;
    protected boolean onGround;

    // Aussehen
    protected TextureRegion texture;
    protected boolean facingRight = true;

    // Kollision
    protected Rectangle bounds = new Rectangle();



    protected boolean removed = false;   // zum Entfernen aus der Welt

    public Entity(float x, float y, float width, float height, TextureRegion texture) {
        this.x = x; this.y = y;
        this.width = width; this.height = height;
        this.texture = texture;
    }

    public void update(float delta) {
        x += velocityX * delta;
        y += velocityY * delta;
        bounds.set(x, y, width, height);
    }

    public void render(SpriteBatch batch) {
        if (facingRight) batch.draw(texture, x, y, width, height);
        else             batch.draw(texture, x + width, y, -width, height); // gespiegelt
    }

    public Rectangle getBounds() { return bounds; }
    public boolean isRemoved() { return removed; }
    public float getX() { return x; }
    public float getY() { return y; }
}
