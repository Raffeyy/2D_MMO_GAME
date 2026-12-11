package io.github.some_example_name;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.Input;
import io.github.some_example_name.entity.EntityManager;
import io.github.some_example_name.entity.Zombie;
import io.github.some_example_name.hud.HealthBar;
import io.github.some_example_name.hud.Hotbar;
import io.github.some_example_name.hud.Inventory;
import io.github.some_example_name.player.BlockBreaker;
import io.github.some_example_name.player.BlockPlacer;
import io.github.some_example_name.player.Player;
import io.github.some_example_name.player.PlayerSpawn;
import io.github.some_example_name.world.Background;
import io.github.some_example_name.world.World;


public class Main extends ApplicationAdapter {
    private SpriteBatch batch;
    private ShapeRenderer shapes;


    private float velocityY;
    private Player player;
    private Inventory inventory;
    private BlockBreaker blockBreaker;
    private BlockPlacer blockPlacer;
    private World world;
    private HealthBar healthBar;
    private Background background;

    private OrthographicCamera camera;
    private OrthographicCamera hudCamera;
    private Texture testCharacter;
    private Texture charakterAttack;
    private Animation<TextureRegion> charAttack;
    private Texture playerLookingLeft;
    private boolean isAttacking = false;
    private float stateTime = 0;
    private Hotbar hotbar;
    private Animation<TextureRegion> walkLeft;
    private Texture walkLeftTex;
    private Animation<TextureRegion> walkRight;
    private Texture walkRightTex;
    private EntityManager entityManager;
    private Texture wood_Sword;



    @Override
    public void create ( ) {
        camera = new OrthographicCamera(1280, 720);
        hudCamera = new OrthographicCamera(1280, 720);
        hudCamera.setToOrtho(false, 1280, 720);
        shapes = new ShapeRenderer();
        batch = new SpriteBatch();
        player = new Player(100, 50);
        world = new World();
        inventory = new Inventory();
        background = new Background();
        blockBreaker = new BlockBreaker();
        blockPlacer = new BlockPlacer();
        healthBar = new HealthBar(100,  400);
        testCharacter = new Texture("Hero.png");
        charakterAttack = new Texture("hero_attack.png");
        walkLeftTex = new Texture("Player/hero_walk_left.png");
        walkRightTex = new Texture("Player/hero_walk_right.png");
        entityManager = new EntityManager();
        Texture zombieTex = new Texture("zombie.png");
        Vector2 spawn = PlayerSpawn.findGroundSpawn(world, world.getWidth() / 2);  // Mitte der Welt
        player = new Player(spawn.x, spawn.y);
        System.out.println(spawn.x+ "X" + spawn.y+ "Y");
        entityManager.add(new Zombie(8000, 3000, new TextureRegion(zombieTex), player));


// in render():

        TextureRegion[][] tmp = TextureRegion.split(walkRightTex, 32, 40);

        walkRight = new Animation<>(0.13f, tmp[0]);
        walkRight.setPlayMode(Animation.PlayMode.LOOP);

        TextureRegion[][] tmpLeft = TextureRegion.split(walkLeftTex, 32, 40);
        walkLeft = new Animation<>(0.13f, tmpLeft[0]);
        walkLeft.setPlayMode(Animation.PlayMode.LOOP);


        TextureRegion[][] frames = TextureRegion.split(charakterAttack, 64, 48);
        walkLeft.setPlayMode(Animation.PlayMode.LOOP);
        charAttack = new Animation<>(0.08f, frames [0]);
        playerLookingLeft = new Texture("Player/hero_left.png");
        hotbar= new Hotbar(534, 10);
    }
    @Override
    public void render( ) {
        boolean playerLeft = false;
        boolean playerRight = false;


        float delta = Gdx.graphics.getDeltaTime();
        camera.position.set(player.getX(), player.getY(), 0);
        camera.update();
        entityManager.update(delta);


        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            playerRight = true;
            player.Move(200 * delta , 0);

        }
        if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            player.Move(-200 * delta, 0);
            playerLeft = true;
        }

        if (Gdx.input.isKeyPressed(Input.Keys.S)) {
            player.Move(0, -200 * delta);
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            System.exit(1);
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            velocityY = 600;
        }
        if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
            stateTime = 0;
            isAttacking = true;
        }



        boolean inventoryToggle= false;
        if (Gdx.input.isKeyPressed(Input.Keys.B)) {
            inventoryToggle = true;

        }

        blockBreaker.update(camera, world, inventory);
        blockPlacer.update(camera, world, inventory, hotbar);




        velocityY = velocityY - 1000 * delta;   // Schwerkraft
        player.Move(0, velocityY * delta);

        if (world.isSolid(player.getX(), player.getY())) {
            velocityY = 0;
            int zeile = (int) (player.getY() / World.TILE);
            player.setY((zeile + 1) * World.TILE);

        }




        camera.position.set(player.getX(), player.getY(), 0);
        camera.update();


        ScreenUtils.clear(0.5f, 0.75f, 1f, 1f);

        batch.begin();
        hotbar.draw(batch, inventory);




        batch.setProjectionMatrix(camera.combined);
        background.draw(batch, camera);
        world.draw(batch);
        entityManager.render(batch);


        stateTime += delta;


        if (isAttacking) {
            TextureRegion bild = charAttack.getKeyFrame(stateTime);
            batch.draw(bild, player.getX() - 18, player.getY(), 64, 48);
            if (charAttack.isAnimationFinished(stateTime)) {
                isAttacking = false;
            }
        } else if (playerLeft) {
            TextureRegion walk = walkLeft.getKeyFrame(stateTime);
            batch.draw(walk, player.getX() - 10, player.getY(), 32, 40);
        } else if (playerRight) {
            TextureRegion walk = walkRight.getKeyFrame(stateTime);
            batch.draw(walk, player.getX() - 10, player.getY(), 32, 40);
        } else {
            batch.draw(testCharacter, player.getX() - 10, player.getY(), 32, 40);
        }

        batch.setProjectionMatrix(hudCamera.combined);





        if (inventoryToggle) {
            inventory.draw(batch);
        }



        hotbar.draw(batch, inventory);
        healthBar.draw(batch, player);
        healthBar.showPlayerHealth(batch);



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
                playerLookingLeft.dispose();
                hotbar.dispose();

            }

        }
