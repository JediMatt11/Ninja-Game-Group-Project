package gamecharacters;

import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gamecharacters.GameCharacter;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.GameObjects;

import gameobjects.AwarenessIndicator;
import gameobjects.NinjaGameObjectType;
import gameobjects.SkeletonBone;

public class Skeleton extends GameCharacter {


    private float x;
    private float patrolMin, patrolMax;
    private int idleTimer = 0;
    private int idleDuration = 60;
    private boolean movingRight;
    private int behavior;
    private GameObjects gameObjects;
    private NinjaPlayer ninjaPlayer;
    private ElfPlayer elfPlayer;
    private AwarenessIndicator awarenessIndicator;
    private int i = 0;

    private int distanceToPlayer;
    private int MAX_CHARACTER_VISION = 300;

    private Enum enemyBehavior(int behavior) {

        final int patrol = 1;
        behavior += behavior;
        return null;
    }

    public Skeleton(String name, int x, int y, int z, int scaleWidth, int scaleHeight) {
        super(name, NinjaGameObjectType.SKELETON, x, y, scaleWidth, scaleHeight);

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

        if(elfPlayer == null){

            for(GameObject objs : objects){

                if(objs instanceof ElfPlayer){

                    elfPlayer = (ElfPlayer) objs;
                    break;
                }
            }

            if(elfPlayer == null);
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
            curAnimation = jump;
            velX = 0;
            //spawnBone(); // CAUSES NULL POINTER
        }

        i++;
        if (i == 120)
            i = 0;



    }

    public void attack(){

    }

    private GameObject spawnBone() {

        return new SkeletonBone("bone", getX(), getY(), getZ(), scaleWidth, scaleHeight);
    }

    private boolean isPlayerNearby() {
        distanceToPlayer = (int) calculateDistanceToObject(elfPlayer);
        if (distanceToPlayer <= MAX_CHARACTER_VISION) {
            return true;
        } else {
            return false;
        }
    };
}
