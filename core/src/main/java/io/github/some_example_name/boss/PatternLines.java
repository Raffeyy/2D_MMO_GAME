package io.github.some_example_name.boss;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class PatternLines {
    private ShapeRenderer shapeRenderer;
    private float startX;
    private float startY;



    public PatternLines() {
        shapeRenderer = new ShapeRenderer();

    }

    public void draw(ShapeRenderer shape) {
        shape.begin(ShapeRenderer.ShapeType.Filled);

        shape.setColor(Color.RED);
        startX = 40;
        startY = 200;
        shape.

        shape.end();

    }




}
