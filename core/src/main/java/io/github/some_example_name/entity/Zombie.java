package io.github.some_example_name.entity;


import com.badlogic.gdx.graphics.g2d.TextureRegion;
import io.github.some_example_name.player.Player;

public class Zombie extends LivingEntity {
    private final Player target;
    private float attackCooldown = 0;

    public Zombie(float x, float y, TextureRegion tex, Player target) {
        super(x, y, 16, 32, tex, 20f);  // 20 Leben
        this.speed = 60f;
        this.attackDamage = 3f;
        this.target = target;
    }

    @Override
    public void update(float delta) {
        // einfache KI: auf den Spieler zulaufen
        float dist = target.getX() - x;
        if (Math.abs(dist) > 4) {
            velocityX = Math.signum(dist) * speed;
            facingRight = dist > 0;
        } else {
            velocityX = 0;
        }

        // angreifen bei Berührung
        if (attackCooldown > 0) attackCooldown -= delta;
        if (bounds.overlaps(target.getBounds()) && attackCooldown <= 0) {
            target.damage(attackDamage);
            attackCooldown = 1f;   // 1x pro Sekunde
        }

        super.update(delta);
    }
}
