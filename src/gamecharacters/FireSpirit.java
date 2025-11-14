package gamecharacters;

import gameframework.GameThread;
import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gamecharacters.GameCharacter;
import gameframework.gamecharacters.Player;
import gameframework.gameobjects.GameObjects;
import gameobjects.AwarenessIndicator;
import gameobjects.NinjaGameObjectType;


import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Random;

public class FireSpirit extends GameCharacter {

    private int dx = 1;
    private int dy = 1;
    private Point spawnPoint;
    private Point leftPatrol;
    private Point rightPatrol;
    private boolean movingRight = true;


    private Player elfPlayer;

    public FireSpirit(String name,
                      int x, int y, int z,
                      int scaleWidth, int scaleHeight) {
        super(name, NinjaGameObjectType.FIRE_SPIRIT,
                x, y, scaleWidth, scaleHeight);
        System.out.println("constructed");
    }

    @Override
    public void initializeStatus() {
        speed = 2;
        setTotalHealth(100);
        setCurHealth(100);
        curAnimation = walkLeft;

    }

    @Override
    public void initializeAnimations() {

        Spritesheet spritesheet = new Spritesheet("fire_idle.png", 1, 2, 2, false);
        idle = new Animation(spritesheet, scaleWidth, scaleHeight);
        idle.setSpeed(8);


        Spritesheet spritesheet1 = new Spritesheet("fire_right.png", 2, 1, 2,false);
        walkRight = new Animation(spritesheet1, scaleWidth, scaleHeight);
        walkRight.setSpeed(10);
        runRight = walkRight;


        Spritesheet spritesheet2 = new Spritesheet("fire_left.png", 2, 1, 2,false);
        walkLeft = new Animation(spritesheet2, scaleWidth, scaleHeight);
        walkLeft.setSpeed(10);
        runLeft = walkLeft;

    }

    public void update(GameObjects objects)
    {
        super.update(objects);


        if(spawnPoint == null) {
            spawnPoint = new Point((int)getX(), (int)getY());
            leftPatrol = new Point(spawnPoint.x - 100, spawnPoint.y);
            rightPatrol = new Point(spawnPoint.x + 100, spawnPoint.y);
            movingRight = true;

        }

        if (spawnPoint == null) {
            return;
        }



        if (movingRight) {

            velX = speed;
            curAnimation = walkRight;


            if (getX() >= rightPatrol.x) {
                movingRight = false;
            }
        } else {

            velX = -speed;
            curAnimation = walkLeft;


            if (getX() <= leftPatrol.x) {
                movingRight = true;
            }
        }
    }

    public void hometowardsPlayer() // start of the homing method, unfinished
    {   if (elfPlayer != null)
    {

        int dx = elfPlayer.getX() - getX();
        int dy = elfPlayer.getY() - getY();
    }



    }
}




