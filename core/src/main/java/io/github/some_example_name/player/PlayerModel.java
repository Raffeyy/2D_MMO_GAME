package io.github.some_example_name.player;

import static com.badlogic.gdx.Gdx.input;

public class PlayerModel {

    public static void Model() {
        int x = 160;
        int y = 20;
        if (input.isCatchKey(1)) {
            x = x - 200;

        }

    }

}
