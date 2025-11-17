package gamecharacters;

import gameframework.GameThread;
import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gamecharacters.GameCharacter;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.GameObjects;

import gameobjects.AwarenessIndicator;
import gameobjects.NinjaGameObjectType;
import gameobjects.SkeletonBone;

public class Skeleton extends GameCharacter {



    private ElfPlayer elfPlayer;
    private NinjaPlayer ninja;
    private SkeletonBone bone;
    private long lastAttackTime = 0;
    private long assualtTime = 2500;
    private boolean assualtExhausted = false;
    private long currentTime;
    private long attackDelay = 1200;
    private int i = 0;

    private int distanceToPlayer;
    private int distanceToNinja;
    private int MAX_CHARACTER_VISION = 1000;

    public Skeleton(String name, int x, int y, int z, int scaleWidth, int scaleHeight) {
        super(name, NinjaGameObjectType.SKELETON, x, y, scaleWidth, scaleHeight);
        setType(NinjaGameObjectType.SKELETON);

        // awarenessIndicator = new AwarenessIndicator(name, x, y, z, scaleWidth, scaleHeight, objects, x, y);
    }

    @Override
    public void initializeStatus() {

        speed = 3;
        setCurHealth(150);
        setTotalHealth(150);
        curAnimation = idle;
    }

    @Override
    public void initializeAnimations() {

        Spritesheet spritesheet = new Spritesheet("Skeleton_Enemy.png", 1, 1, 1, false);
        idle = new Animation(spritesheet, scaleWidth, scaleHeight);
        Spritesheet spritesheet1 = new Spritesheet("skeleton_walk_left.png", 4, 1, 4, false);
        walkLeft = new Animation(spritesheet1, scaleWidth, scaleHeight);
        Spritesheet spritesheet2 = new Spritesheet("skeleton_walk_right.png", 4, 1, 4, false);
        walkRight = new Animation(spritesheet2, scaleWidth, scaleHeight);
        Spritesheet spritesheet3 = new Spritesheet("skeleton_dab.png", 2, 1, 2, false);
        jump = new Animation(spritesheet3, scaleWidth, scaleHeight);
        idle.setSpeed(2);
    }

    @Override
    public void update(GameObjects objects) {

        super.update(objects);
        currentTime = System.currentTimeMillis();

        if(ninja == null){

            for(GameObject objs : objects){

                if(objs instanceof NinjaPlayer){

                    ninja = (NinjaPlayer) objs;
                    break;
                }
            }

            if(ninja == null);
            return;
        }


        if (i < 60) {

            velX = 3;
            curAnimation = walkRight;

            if(collidesWith(objects.get(13)))
                i = 61;

        } else if (i < 120) {

            velX = -3;
            curAnimation = walkLeft;

            if(collidesWith(objects.get(13)))
                i = 0;
        }
        if(isPlayerNearby()) {
                // Stop the ninja from patrolling, set speed higher so it can catch the player
                stop();
                setSpeed(2);

                // Check the players directional x position by determining the horizontal difference
                int dx = ninja.getX() - getX();

                // Check if the attack timer is properly set (it equals 0)
                if (lastAttackTime == 0) {
                    lastAttackTime = currentTime;
                }

                // If that difference is positive, then the player must be on the right side
                if (dx > 0) {
                    // if we are in the starting assualt period (moving right) && the ninjas assualt period is not exhausted, then rush towards the player
                    if ((currentTime - lastAttackTime <= assualtTime) && (!assualtExhausted)) {
                        moveRight(true);
                        curAnimation = walkRight;
                        //curAnimation = attackRight;
                    }
                    // if we are not in the assualt period then it's time to attack the player
                    else {
                        stop();
                        assualtExhausted = true; // If we get to this step we should exhaust the assualt charge ability
                        curAnimation = jump;
                        if (currentTime - lastAttackTime >= attackDelay) {
                            GameObject newBone = spawnBone();
                            GameThread.data.addObjectWhenSafe(newBone);
                            lastAttackTime = currentTime;
                        }
                    }
                }
                // If it's not on the right side (positive) then it must be on the left (negative)
                else {
                    // if we are in the starting assualt period (moving left) && the ninjas assualt period is not exhausted, then rush towards the player
                    if ((currentTime - lastAttackTime <= assualtTime) && (!assualtExhausted)) {
                        moveLeft(true);
                        curAnimation = walkLeft;
                        //curAnimation = attackLeft;
                    }
                    // if we are not in the assualt period then it's time to attack the player
                    else {
                        stop();
                        assualtExhausted = true; // If we get to this step we should exhaust the assualt charge ability
                        curAnimation = jump;
                        if (currentTime - lastAttackTime >= attackDelay) {
                            GameObject newBone = spawnBone();
                            GameThread.data.addObjectWhenSafe(newBone);

                            lastAttackTime = currentTime;
                        }
                    }
                }


        }

        i++;
        if (i == 120)
            i = 0;



    }

    private GameObject spawnBone(){
        return new SkeletonBone("bone_static.png", getX(), getY(), 20, 150, 150, ninja.getPosition(), 3500);
    }


    private boolean isPlayerNearby() {

        distanceToNinja = (int) calculateDistanceToObject(ninja);
        if (distanceToNinja <= MAX_CHARACTER_VISION) {
            return true;
        } else {
            return false;
        }
    };

    /* Steve: Temporary, used for debugging*/
    public void setPosition(int x, int y)
    {
        super.setPosition(x,y);
    }
    public boolean latch(GameObject platformObject)
    {
        return super.latch(platformObject);
    }
    /******/
}
