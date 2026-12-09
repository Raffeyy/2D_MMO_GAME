package io.github.some_example_name;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.Input;
import io.github.some_example_name.player.Player;
import io.github.some_example_name.world.World;


public class Main extends ApplicationAdapter {
    private SpriteBatch batch;
    private ShapeRenderer shapes;


    private float velocityY;
    private Player player;
    private World world;
    private OrthographicCamera camera;
    private OrthographicCamera hudCamera;
    private Texture testCharacter;
    private Texture charakterAttack;
    private Animation<TextureRegion> charAttack;
    private boolean isAttacking = false;
    private float stateTime = 0;


    @Override
    public void create ( ) {
        camera = new OrthographicCamera(640, 480);
        hudCamera = new OrthographicCamera(640, 480);
        shapes = new ShapeRenderer();
        batch = new SpriteBatch();
        player = new Player(100, 50);
        world = new World();
        testCharacter = new Texture("Hero.png");
        charakterAttack = new Texture("hero_attack.png");
        TextureRegion[][] frames = TextureRegion.split(charakterAttack, 64, 48);
        charAttack = new Animation<>(0.08f, frames [0]);
    }
    @Override
    public void render( ) {

        float delta = Gdx.graphics.getDeltaTime();
        camera.position.set(player.getX(), player.getY(), 0);
        camera.update();

        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            player.Move(200 * delta , 0);

        }
        if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            player.Move(-200 * delta, 0);
        }

        if (Gdx.input.isKeyPressed(Input.Keys.S)) {
            player.Move(0, -200 * delta);
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            System.exit(1);
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            velocityY = 400;
        }
        if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
            stateTime = 0;
            isAttacking = true;
        }


        velocityY = velocityY - 1000 * delta;   // Schwerkraft
        player.Move(0, velocityY * delta);

        if (world.isSolid(player.getX(), player.getY())) {
            velocityY = 0;
            int zeile = (int) (player.getY() / World.TILE);   // ← diese fehlt bei dir
            player.setY((zeile + 1) * World.TILE);

        }


        camera.position.set(player.getX(), player.getY(), 0);
        camera.update();


        ScreenUtils.clear(0.5f, 0.75f, 1f, 1f);   // Himmel

        batch.begin();
        TextureRegion bild = charAttack.getKeyFrame(stateTime);
        if (isAttacking = true ){
            stateTime += delta;
            charAttack.isAnimationFinished(stateTime);
        }
        isAttacking = false;



        batch.setProjectionMatrix(camera.combined);
        world.draw(batch);
        batch.draw(bild, player.getX() - 18, player.getY(), 64, 48);
        batch.draw(testCharacter, player.getX() - 10, player.getY(), 32, 40);
        batch.end();

        shapes.begin(ShapeRenderer.ShapeType.Filled);


        shapes.end();



            }


            @Override
            public void dispose () {
                shapes.dispose();
                batch.dispose();
                testCharacter.dispose();
                world.dispose();
                charakterAttack.dispose();

            }

        }
