package gamecharacters;


import gameframework.GameThread;
import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gamecharacters.GameCharacter;
import gameframework.gamecharacters.Player;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.GameObjects;
import gameobjects.NinjaGameObjectType;


import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.LinkedList;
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
        if(spawnPoint == null) {
            spawnPoint = new Point(getX(), getY());
            leftPatrol = new Point(spawnPoint.x - 100, spawnPoint.y);
            rightPatrol = new Point(spawnPoint.x + 100, spawnPoint.y);
            movingRight = true;
        }
        if(movingRight) {
            setX(getX() + speed);
            if(getX() >= rightPatrol.x) {
                movingRight = false;
                curAnimation = walkLeft;
            }
        } else {
            setX(getX() - speed);
            if(getX() <= leftPatrol.x) {
                movingRight = true;
                curAnimation = walkRight;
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




