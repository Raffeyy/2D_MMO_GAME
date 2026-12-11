package io.github.some_example_name.entity;


import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public abstract class LivingEntity extends Entity {
    protected float maxHealth;
    protected float health;
    protected float attackDamage;

    // kurze Unverwundbarkeit nach Treffer, sonst stirbt man in einem Frame
    protected float invincibleTimer = 0;
    protected static final float INVINCIBLE_TIME = 0.5f;

    public LivingEntity(float x, float y, float w, float h, TextureRegion tex, float maxHealth) {
        super(x, y, w, h, tex);
        this.maxHealth = maxHealth;
        this.health = maxHealth;
    }

    public void damage(float amount, Entity source) {
        if (invincibleTimer > 0 || isDead()) return;
        health -= amount;
        invincibleTimer = INVINCIBLE_TIME;

        // Rückstoß weg von der Quelle
        if (source != null) velocityX = (x < source.getX() ? -1 : 1) * 200f;

        if (health <= 0) die();
    }

    public void heal(float amount) {
        health = Math.min(maxHealth, health + amount);
    }

    protected void die() {
        removed = true;
        // später: Drops, Sound, Animation
    }

    public boolean isDead() { return health <= 0; }

    @Override
    public void update(float delta) {
        if (invincibleTimer > 0) invincibleTimer -= delta;
        super.update(delta);
    }

    @Override
    public void render(SpriteBatch batch) {
        // beim Treffer rot aufblinken
        if (invincibleTimer > 0) batch.setColor(1, 0.5f, 0.5f, 1);
        super.render(batch);
        batch.setColor(1, 1, 1, 1);
    }
}
