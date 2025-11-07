package gameobjects;

import gamecharacters.ElfPlayer;
import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.GameObjects;
import gameframework.gameobjects.InanimateObject;

import java.awt.image.BufferedImage;

public class SkeletonBone extends InanimateObject {

    private int MAX_CHARACTER_VISION = 1000;
    private int distanceToPlayer;
    private ElfPlayer elfPlayer;

    private String resource = "skeleton_bone_throw.png";
    private Spritesheet spritesheet = new Spritesheet(resource, 1, 4, 4, false);
    private Animation boneThrow = new Animation(spritesheet, scaleWidth, scaleHeight);
    private BufferedImage image;
    public SkeletonBone(String name,
                        int x, int y, int z,
                        int scaleWidth, int scaleHeight){

        super(name, x, y, z, scaleWidth, scaleHeight);
        curAnimation = boneThrow;

    }

    @Override
    public Animation getActiveAnimation(){

        return curAnimation;
    }

    @Override
    protected void initializeBaseAnimation(BufferedImage image) {
        super.initializeBaseAnimation(image);
    }

    @Override
    public boolean handleObjectCollision(GameObject object){ return false;}

    @Override
    public boolean isUnmovable(){ return false;}

    @Override
    public void update(GameObjects objects) {
        super.update(objects);

        Spritesheet spritesheet = new Spritesheet(resource, 1, 4, 4, false);
        boneThrow = new Animation(spritesheet, scaleWidth, scaleHeight);

        // Causes Compile Error
        //changeActiveAnimation(boneThrow);

        if(elfPlayer == null){

            for(Object obj : objects){
                if(obj instanceof ElfPlayer)
                    elfPlayer = (ElfPlayer) obj;
            }

            if(elfPlayer == null)
                return;
        }
// This Causes Null Pointer When Running
//        if(isPlayerNearby()){
//
//            curAnimation = boneThrow;
//            setPosition(elfPlayer.getX(), elfPlayer.getY());
//        }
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
