package gamecharacters;

import gameframework.GameThread;
import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gamecharacters.GameCharacter;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.GameObjects;
import gameobjects.NinjaGameObjectType;

import java.awt.image.BufferedImage;
import java.util.LinkedList;

public class Skeleton extends GameCharacter {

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
    }


    public void update(LinkedList<GameObject> objects){

        super.update((GameObjects) objects);
    }
}
