package gamecharacters;

import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gamecharacters.GameCharacter;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.GameObjects;

import gameobjects.NinjaGameObjectType;

import java.util.LinkedList;

public class Skeleton extends GameCharacter {



    private float x;
    private float patrolMin, patrolMax;
    private int idleTimer = 0;
    private int idleDuration = 60;
    private boolean movingRight;
    private int behavior;

    private Enum enemyBehavior(int behavior){

        final int patrol = 1;
        behavior += behavior;
        return null;
    }
    public Skeleton(String name, int x, int y, int z, int scaleWidth, int scaleHeight) {
        super(name, NinjaGameObjectType.SKELETON, x, y, scaleWidth, scaleHeight);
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
    }

    @Override
    public void update(GameObjects objects){

        super.update(objects);
        move(objects);
    }

    public void move(GameObjects objects){

        patrolMovement();


    }

    private void patrolMovement(){

        if (x <= patrolMin){

            movingRight = true;
            idleTimer = 0;
            return;
        }
        else if (x >= patrolMax){

            movingRight = false;
            moveRight(false);
            curAnimation = idle;
            idleTimer = 0;
            return;
        }

        if(movingRight){

            x += speed;
            moveRight(true);
            curAnimation = walkRight;
        }

        else{

            x -= speed;
            moveLeft(true);
            curAnimation = walkLeft;
        }
    }

    @Override
    public boolean handleObjectCollision(GameObject object){return true;}
}
