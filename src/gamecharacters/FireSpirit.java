package gamecharacters;

import gameframework.GameThread;
import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gamecharacters.GameCharacter;
import gameframework.gamecharacters.Player;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.GameObjects;
import gameobjects.AwarenessIndicator;
import gameobjects.NinjaGameObjectType;


import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Random;

public class FireSpirit extends GameCharacter {

    private final int MAX_CHARACTER_VISION = 500;
    private final int MAX_CHARACTER_SENSE = 700;
    private double distanceToPlayer;
    private Player currentPlayer;
    private int dx = 1;
    private int dy = 1;
    private Point spawnPoint;
    private Point leftPatrol;
    private Point rightPatrol;
    private boolean movingRight = true;
    int i = 0;


    private Player elfPlayer;

    public FireSpirit(String name,
                      int x, int y, int z,
                      int scaleWidth, int scaleHeight) {
        super(name, NinjaGameObjectType.FIRE_SPIRIT,
                x, y, scaleWidth, scaleHeight);
        //System.out.println("constructed");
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


    @Override
    public void update(GameObjects objects)
    {
        //System.out.println("update seen");
        super.update(objects);
        //homeAndExplode(objects);

        for (GameObject obj : objects) {
            currentPlayer = Player.getActivePlayer();
//                System.out.println("found the player!"); // Test debug statement
            break;
        }

        velY = 0;
        i++;
        if (isPlayerClose()) {
            homeAndExplode(objects);
        } else if (i < 60) {
            velX = 3;
            curAnimation = walkRight;
            //System.out.println("right");

            if (collidesWith(objects.get(13))) {
                i = 61; // Force switch to lft
            }
        } else if (i < 120) {
            velX = -3;
            curAnimation = walkLeft;
            //System.out.println("left");

            if (collidesWith(objects.get(13))) {
                i = 0; // Reset to turn right
            }
        } else {
            i = 0;
        }

    }

    public void homeAndExplode(GameObjects objects) {
        if (elfPlayer == null) {

            for (GameObject obj : objects) {
                if (obj instanceof Player) {
                    elfPlayer = (Player) obj;
                    break;
                }
            }
        }

        if (elfPlayer != null) {
            int dx = elfPlayer.getX() - getX();
            int dy = elfPlayer.getY() - getY();
            double distance = Math.sqrt(dx * dx + dy * dy);


            if (distance > 0) {
                velX = (int) (dx / distance * speed);
                velY = (int) (dy / distance * speed);
            }

            if (distance <= 50) {
                explode();
            }
        }
    }

    private void explode() {
        System.out.println("FireSpirit exploded!");
        GameThread.data.removeObjectWhenSafe(this);
    }

        public void hometowardsPlayer() // start of the homing method, unfinished
    {   if (elfPlayer != null)
        {

            int dx = elfPlayer.getX() - getX();
            int dy = elfPlayer.getY() - getY();

        }
    }

    private boolean isPlayerClose() {
        distanceToPlayer = calculateDistanceToObject(currentPlayer);
        if (distanceToPlayer <= MAX_CHARACTER_VISION) {
            return true;
        } else {
            return false;
        }
    };

    private boolean isPlayerNearby() {
        distanceToPlayer = calculateDistanceToObject(currentPlayer);
        if (distanceToPlayer <= MAX_CHARACTER_SENSE) {
            return true;
        } else {
            return false;
        }
    };
}




