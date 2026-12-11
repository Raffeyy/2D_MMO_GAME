package io.github.some_example_name.entity;


import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Array;

public class EntityManager {
    private final Array<Entity> entities = new Array<>();

    public void add(Entity e) {
        entities.add(e);
    }

    public void update(float delta) {
        // rückwärts durchlaufen, damit Entfernen während der Schleife sicher ist
        for (int i = entities.size - 1; i >= 0; i--) {
            Entity e = entities.get(i);
            e.update(delta);
            if (e.isRemoved()) {
                entities.removeIndex(i);
            }
        }
    }

    public void render(SpriteBatch batch) {
        for (Entity e : entities) {
            e.render(batch);
        }
    }

    public Array<Entity> getEntities() {
        return entities;
    }
}
