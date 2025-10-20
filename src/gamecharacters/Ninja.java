package gamecharacters;

import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gamecharacters.GameCharacter;
import gameframework.gameobjects.GameObject;
import gameobjects.NinjaGameObjectType;

import javax.swing.*;
import java.util.LinkedList;
import java.util.Random;

public class Ninja extends GameCharacter {

    public Ninja(String name,
                   int x, int y, int z,
                   int scaleWidth, int scaleHeight)
    {
        super(name, NinjaGameObjectType.NINJA,
                x, y, scaleWidth, scaleHeight);
    }

    @Override
    public void initializeStatus() {

        speed = 1;
        setTotalHealth(200);
        setCurHealth(200);
        curAnimation = idle;
        long lastMoveTime = 0;
        int moveDelay = 1000; // milliseconds between random decisions
    }

    @Override
    public void initializeAnimations() {
        Spritesheet spritesheetLeft = new Spritesheet("ninja_enemy_walk_left.png",
                2, 1,2, false);
        walkLeft = new Animation(spritesheetLeft, scaleWidth, scaleHeight);
        Spritesheet spritesheetRight = new Spritesheet("ninja_enemy_walk_right.png",
                2, 1,2, false);
        walkRight = new Animation(spritesheetRight, scaleWidth, scaleHeight);
        Spritesheet spritesheetIdle = new Spritesheet("ninja_idle.png",
                1, 1,1, false);
        idle = new Animation(spritesheetIdle, scaleWidth, scaleHeight);
    }

    @Override
    public void update(LinkedList<GameObject> objects) {
        super.update(objects);

        int randomNumber = (int)(Math.random() * 50);

        moveChar(randomNumber);
    }

    public void moveChar(int randomNumber){
        if (randomNumber <= 20) {
            moveRight(false);
            curAnimation = walkLeft;
        }
        else if (randomNumber > 20 && randomNumber < 30) {
            stop();
            curAnimation = idle;
        }
        else {
            moveLeft(false);
            curAnimation = walkRight;
        }
    }
}
