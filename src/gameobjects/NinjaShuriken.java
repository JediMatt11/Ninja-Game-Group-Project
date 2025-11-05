package gameobjects;

import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.InanimateObject;
import gameframework.gameobjects.GameObjects;

import java.awt.*;
import java.util.Random;

import static java.lang.Math.sqrt;


public class NinjaShuriken extends InanimateObject {
    Point targetPositon;
    Point startPosition;
    private boolean atNinja = true;
    private boolean atTarget = false;
    private boolean hone = false;
    private boolean honePeriodExhausted = false;
    private int speed = 2;
    private long lastRecordedTime = 0;
    private long delay = 2000;
    private int vx;
    private int vy;
    private Animation disappear;
    private Animation staticView;
    private Random rand = new Random();

    public NinjaShuriken(String name, int x, int y, int z, int scaleWidth, int scaleHeight, Point targetPositon) {
        super(name, x, y, z, scaleWidth, scaleHeight);
        this.targetPositon = targetPositon;
        this.startPosition = new Point(x, y);
        initVelocityVectors();
        initializeAnimations();

        requiresUpdating = true;
    }

    public void initializeAnimations(){
        Spritesheet emptySpritesheet = new Spritesheet("shuriken_static.png",
                1, 1, 1, false);
        Animation empty = new Animation(emptySpritesheet, scaleWidth, scaleHeight);
        empty.setSpeed(0);
        disappear = empty;

        Spritesheet staticSpritesheet = new Spritesheet("shuriken_static.png",
                1, 1, 1, false);
        Animation staticImage = new Animation(staticSpritesheet, scaleWidth, scaleHeight);
        empty.setSpeed(0);
        staticView = staticImage;
        curAnimation = staticImage;
    };

    @Override
    public boolean handleObjectCollision(GameObject object) {
        return false;
    }

    @Override
    public boolean isUnmovable() {
        return false;
    }

    @Override
        public void update(GameObjects objects) {
        super.update(objects);

        System.out.println(getName() + " is updating! Pos: " + getX() + ", " + getY());

        // If the projectile is at the target position then it is time to break the projectile motion loop
        if (getPosition() == targetPositon){
            atTarget = true;
        }

        // get the current system time
        long currentTime = System.currentTimeMillis();
        // If the initial delay has passed, then hone for a random amount of time
//        if (currentTime - lastRecordedTime > delay){ // Check if we have passed the initial delay
//            if (!honePeriodExhausted) { // Check if the shuriken hone period has already been used
//                // if it has not been used yet, then it's time to use it...
//                hone = true;
//                lastRecordedTime = currentTime;
//                // RESET the delay so that the hone period has a different delay number than the original
//                delay = rand.nextInt(1000, 2000);
//                honePeriodExhausted = true; // then set the hone period used flag to true so that we cannot use it again
//            }
//            else { // If we get here it means it's time to shutoff the honing, because the random hone period has ended
//                hone = false;
//            }
//        }

//        if (atNinja){
//            setPosition(getX(), getY());
//            atNinja = false;
//        }

        if (true){

            int currentX = getX();
            int currentY = getY();

            if (hone){ // Hone or travel towards the target every update when hone is true
                int dx = targetPositon.x - startPosition.x;
                int dy = targetPositon.y - startPosition.y;

                // --- TEMPORARY FIX FOR STRAIGHT MOVEMENT ---
                // vx is set to 'speed' if we need to go right, or '-speed' if we need to go left.
                if (dx > 0) {
                    vx = speed; // Move right by 2 pixels per frame
                } else if (dx < 0) {
                    vx = -speed; // Move left by 2 pixels per frame
                } else {
                    vx = 0;
                }

                // vy is set to 'speed' if we need to go down, or '-speed' if we need to go up.
                if (dy > 0) {
                    vy = speed; // Move down by 2 pixels per frame
                } else if (dy < 0) {
                    vy = -speed; // Move up by 2 pixels per frame
                } else {
                    vy = 0;
                }

                setPosition(getX() + vx, getY() + vy);
            }
            else{ // Regular projectile action (move in a straight line)
                // Apply the changes to the shuriken projectile in an iterative way

                System.out.println("The bullet is traveling");

                setPosition(currentX + vx, currentY + vy);
            }
        }
        else {
            curAnimation = disappear;
        }
    }


    private void initVelocityVectors() {
        int dx = targetPositon.x - startPosition.x;
        int dy = targetPositon.y - startPosition.y;

        // --- TEMPORARY FIX FOR STRAIGHT MOVEMENT ---
        // vx is set to 'speed' if we need to go right, or '-speed' if we need to go left.
        if (dx > 0) {
            vx = speed; // Move right by 2 pixels per frame
        } else if (dx < 0) {
            vx = -speed; // Move left by 2 pixels per frame
        } else {
            vx = 0;
        }

        // vy is set to 'speed' if we need to go down, or '-speed' if we need to go up.
        if (dy > 0) {
            vy = speed; // Move down by 2 pixels per frame
        } else if (dy < 0) {
            vy = -speed; // Move up by 2 pixels per frame
        } else {
            vy = 0;
        }

        System.out.println("Velocity X: " + vx + " Velocity Y: " + vy);
        // Note: The total distance traveled will be slightly faster diagonally (hypotenuse)
        // but this verifies the movement system.
    };

//    private void initVelocityVectors() {
//        // Calculate the direction vector by getting the length to the target in X and length to the target in Y
//        int dx = targetPositon.x - startPosition.x;
//        int dy = targetPositon.y - startPosition.y;
//
//
//        // Use the pythagorean theorem to determine the length of the hypotenuse (the distance between the start and the end point)
//        double len = (sqrt(dx*dx + dy*dy));
//
////        // Normalize each point... Converts the vector into a unit that has a length of exactly one
//          // NORMALIZATION NOT WORKING
////        double nx = dx / len;
////        double ny = dy / len;
//
////        // Multiply a speed and get a projectile that moves in a constant way
////        vx = nx * speed;
////        vy = ny * speed;
//
//        // Temporary Patch
//        vx = dx * speed;
//        vy = dy * speed;
//    };
}
