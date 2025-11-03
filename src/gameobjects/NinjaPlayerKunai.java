package gameobjects;

import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gameobjects.GameObjects;
import gameframework.gameobjects.InanimateObject;
import inputhandlers.NinjaMouseHandler;

import java.awt.*;
import java.util.Random;

import static java.lang.Math.sqrt;

public class NinjaPlayerKunai extends InanimateObject {
    Point targetPositon;
    Point startPosition;
    private int speed = 2;
    private long lastRecordedTime = 0;
    private long delay = 2000;
    private int vx;
    private int vy;
    private Animation disappear;
    private Animation staticView;
    private Random rand = new Random();

    public NinjaPlayerKunai(String name, int x, int y, int z, int scaleWidth, int scaleHeight, Point startPosition) {
        super(name, x, y, z, scaleWidth, scaleHeight);
        targetPositon.x = NinjaMouseHandler.targetX;
        targetPositon.y = NinjaMouseHandler.targetY;
        this.startPosition = startPosition;
        requiresUpdating = true;
        initVelocityVectors();
        initializeAnimations();
    }

    public void initializeAnimations(){
        Spritesheet emptySpritesheet = new Spritesheet("Kunai.png",
                1, 1, 1, false);
        Animation empty = new Animation(emptySpritesheet, scaleWidth, scaleHeight); // ISSUE IS HOW IMAGE IS HANDLED WITHIN SPRITESHEET
        empty.setSpeed(0);
        disappear = empty;

        Spritesheet staticSpritesheet = new Spritesheet("Kunai.png",
                1, 1, 1, false);
        Animation staticImage = new Animation(staticSpritesheet, scaleWidth, scaleHeight);
        empty.setSpeed(0);
        staticView = staticImage;
        curAnimation = staticImage;
    };

    @Override
    public boolean isUnmovable() {
        return false;
    }

    @Override
    public void update(GameObjects objects)
    {
        super.update(objects);

        // get the current system time
        long currentTime = System.currentTimeMillis();
        // If the initial delay has passed, then hone for a random amount of time
        if (currentTime - lastRecordedTime > delay){ // Check if we have passed the initial delay

        }
    }

    private void initVelocityVectors() {
        // Calculate the direction vector by getting the length to the target in X and length to the target in Y
        int dx = targetPositon.x - startPosition.x;
        int dy = targetPositon.y - startPosition.y;

        // Use the pythagorean theorem to determine the length of the hypotenuse (the distance between the start and the end point)
        int len = (int)(sqrt(dx*dx + dy*dy));

        // Normalize each point... Converts the vector into a unit that has a length of exactly one
        int nx = dx / len;
        int ny = dy / len;

        // Multiply a speed and get a projectile that moves in a constant way
        vx = nx * speed;
        vy = ny * speed;
    };
}
