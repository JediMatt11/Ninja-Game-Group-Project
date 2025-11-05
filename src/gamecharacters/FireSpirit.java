package gamecharacters;


import gameframework.GameThread;
import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gamecharacters.GameCharacter;
import gameframework.gamecharacters.Player;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.GameObjects;
import gameobjects.NinjaGameObjectType;

import java.awt.image.BufferedImage;
import java.util.LinkedList;
import java.util.Random;

public class FireSpirit extends GameCharacter {

    private int dx = 1;
    private int dy = 1;
    private Random rand = new Random();
    private int changeTimer = 0;
    private Player elfPlayer;

    public FireSpirit(String name,
                      int x, int y, int z,
                      int scaleWidth, int scaleHeight) {
        super(name, NinjaGameObjectType.FIRE_SPIRIT,
                x, y, scaleWidth, scaleHeight);
    }

    @Override
    public void initializeStatus() {
        speed = 2;
        setTotalHealth(100);
        setCurHealth(100);
        curAnimation = idle;

    }

    @Override
    public void initializeAnimations() {

        BufferedImage image = GameThread.resourceManager.loadImageResource("fire_idle.png", "");
        idle = new Animation(image, "fire_idle", scaleWidth, scaleHeight);

        Spritesheet spritesheet = new Spritesheet("fire_right.png", 4, 4, 3);
        walkRight = new Animation(spritesheet, scaleWidth, scaleHeight);
        walkRight.setSpeed(3);
        runRight = walkRight;

        spritesheet = new Spritesheet("fire_left.png", 4, 4, 3);
        walkLeft = new Animation(spritesheet, scaleWidth, scaleHeight);
        walkLeft.setSpeed(3);
        runLeft = walkLeft;

    }

    public void update(GameObjects objects)
    {
        super.update(objects);

        changeTimer++;
        if (changeTimer > 60) { // Change direction every 60 frames
            dx = rand.nextBoolean() ? 1 : -1;
            dy = rand.nextBoolean() ? 1 : -1;
            changeTimer = 0;
        }

        setPosition(getX() + dx * speed, getY() + dy * speed);

        // Update animation based on when my little fire dude moves
        if (dx > 0) {
            curAnimation = walkRight;
        } else if (dx < 0) {
            curAnimation = walkLeft;
        } else {
            curAnimation = idle;
        }
    }

    public void hometowardsPlayer() // start of the homing method, unfinished
    {   if (elfPlayer != null) {

        int dx = elfPlayer.getX() - getX();
        int dy = elfPlayer.getY() - getY();
    }



    }
    }




