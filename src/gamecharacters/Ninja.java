package gamecharacters;

import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gamecharacters.GameCharacter;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.GameObjects;
import gameobjects.NinjaGameObjectType;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedList;
import java.util.Random;

public class Ninja extends GameCharacter {

    private long lastMoveTime = 0; // store when the last movement happened
    private long moveDelay = 2000; // 2 seconds
    private ElfPlayer elfPlayer;
    private Point spawnPoint;
    private Point leftPatrolBounds;
    private Point rightPatrolBounds;
    private boolean movingRight = true;
    private boolean atPatrolBound = false;
    private Random rand = new Random();

    public Ninja(String name,
                   int x, int y, int z,
                   int scaleWidth, int scaleHeight)
    {
        super(name, NinjaGameObjectType.NINJA,
                x, y, scaleWidth, scaleHeight);
    }

//    public void establishCharacterPatrolBounds(Point spawnPoint){
//        leftPatrolBounds.x = spawnPoint.x - 50;
//        leftPatrolBounds.y = spawnPoint.y;
//        rightPatrolBounds.x = spawnPoint.x + 50;
//        rightPatrolBounds.y = spawnPoint.y;
//    }

    @Override
    public void initializeStatus() {

        speed = 1;
        setTotalHealth(200);
        setCurHealth(200);
        curAnimation = idle;
    }

    @Override
    public void initializeAnimations() {
        Spritesheet spritesheetLeft = new Spritesheet("ninja_enemy_walk_left.png",
                2, 1,2, false);
        walkLeft = new Animation(spritesheetLeft, scaleWidth, scaleHeight);
        walkLeft.setSpeed(5);
        Spritesheet spritesheetRight = new Spritesheet("ninja_enemy_walk_right.png",
                2, 1,2, false);
        walkRight = new Animation(spritesheetRight, scaleWidth, scaleHeight);
        walkRight.setSpeed(5);
        Spritesheet spritesheetIdle = new Spritesheet("ninja_idle.png",
                1, 1,1, false);
        idle = new Animation(spritesheetIdle, scaleWidth, scaleHeight);
        idle.setSpeed(5);
    }


    public void update(LinkedList<GameObject> objects) {
        super.update((GameObjects) objects);

        // LAZY Instace creator, check if the spawnPoint is null and if yes, set the spawn point to the current x and y (spawn point)
        if (spawnPoint == null) {
            spawnPoint = new Point(getX(), getY());
            // Create the left and right patrol bound points, a deviation of the spawn point
            leftPatrolBounds = new Point(spawnPoint.x - 50, spawnPoint.y);
            rightPatrolBounds = new Point(spawnPoint.x + 50, spawnPoint.y);
            // For the very first time this happens, skip the rest of the update
            return;
        }

        // while the ninja is not at a patrolBound, execute the following
        if (!atPatrolBound) {
            // If the ninja movingRight boolean is true (true by default) then set the movement to right
            // and set the current animation to walking right animation
            if (movingRight) {
                moveRight(false);
                curAnimation = walkRight;

                // If we are at the patrol bounds heading right, then it's time to turn around...
                // set the movingRight to false and the atPatrolBounds to true to break the loop
                if (getX() >= rightPatrolBounds.x) {
                    movingRight = false;
                    atPatrolBound = true;
                }
            // If moving right is false, then we must be moving left...
            // set movement to moveLeft and current animation to walkLeft animation
            } else {
                moveLeft(false);
                curAnimation = walkLeft;

                // If we are at the patrol bounds heading left, then it's time to turn around...
                // set the movingRight to true and the atPatrolBounds to true to break the loop
                if (getX() <= leftPatrolBounds.x) {
                    movingRight = true;
                    atPatrolBound = true;
                }
            }
        }
        // If we get to the else block that means that we are at a patrol bounds
        else { // atPatrolBound == true
            // get the current system time
            long currentTime = System.currentTimeMillis();

            // For the very first frame we need to create a random amount of time to wait before we go forward
            // We also stop the ninja and set the current animation to idle
            if (lastMoveTime == 0) {
                moveDelay = rand.nextInt(2000);
                lastMoveTime = currentTime;
                stop();
                curAnimation = idle;
            }

            // If the random time delay (set above) has passed then it's time to get back to patroling
            // Set the atPatrolBound to false to break this loop and set the last move time to 0 for the next time we reach a bound
            if (currentTime - lastMoveTime >= moveDelay) {
                // Done idling, resume patrol
                atPatrolBound = false;
                lastMoveTime = 0; // reset timer for next bound
            }

//        int randomTime = (int) (Math.random() * 2000);
//        moveDelay = randomTime;
//
//        long currentTime = System.currentTimeMillis();
//
//        // Only move again after 2 seconds have passed
//        if (currentTime - lastMoveTime >= moveDelay) {
//            int randomNumber = (int) (Math.random() * 50);
//            moveChar(randomNumber);
//            lastMoveTime = currentTime; // reset timer
        }
    }



//    public void moveChar(int randomNumber){
//        if (randomNumber <= 20) {
//            moveRight(false);
//            curAnimation = walkRight;
//        }
//        else if (randomNumber > 20 && randomNumber < 30) {
//            stop();
//            curAnimation = idle;
//        }
//        else {
//            moveLeft(false);
//            curAnimation = walkLeft;
//        }
//    }
}
