package gamecharacters;

import gameframework.GameThread;
import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gamecharacters.GameCharacter;
import gameobjects.NinjaObjectType;

import java.awt.image.BufferedImage;

public class SamuraiBoss extends GameCharacter
{
    protected Animation jumpLeft;
    protected Animation jumpRight;


    public SamuraiBoss(String name, int type, int x, int y, int scaleWidth, int scaleHeight)
    {
        super(name, NinjaObjectType.SAMURAI_MINI_BOSS, x, y, scaleWidth, scaleHeight);
    }

    @Override
    public void initializeStatus()
    {
        speed = 3;
        setTotalHealth(200);
        setCurHealth(200);
        curAnimation = idle;
    }

    @Override
    public void initializeAnimations()
    {
        Spritesheet spritesheet;



        spritesheet = new Spritesheet("samurai_walk_right.jpg",4,1,3);
        walkRight = new Animation(spritesheet, scaleWidth,scaleHeight);
        walkRight.setSpeed(3);
        runRight = walkRight;
        runRight.setSpeed(6);

        spritesheet = new Spritesheet("samurai_walk_left.jpg", 4,1,1);
        walkLeft = new Animation(spritesheet,scaleWidth,scaleHeight);
        walkLeft.setSpeed(3);
        runLeft = walkLeft;
        runLeft.setSpeed(6);

        spritesheet = new Spritesheet("samurai_idle.jpg",3,1,1);
        idle = new Animation(spritesheet,scaleWidth,scaleHeight);

        spritesheet = new Spritesheet("samurai_jump_right.jpg",3,1,1);
        jumpRight = new Animation(spritesheet,scaleWidth,scaleHeight);

        spritesheet = new Spritesheet("samurai_jump_left.jpg",3,1,1);
        jumpLeft = new Animation(spritesheet,scaleWidth,scaleHeight);

        spritesheet = new Spritesheet("samurai_attack_right.jpg",1,1,1);
        attackRight = new Animation(spritesheet,scaleWidth,scaleHeight);

        spritesheet = new Spritesheet("samurai_attack_left.jpg",1,1,1);
        attackLeft = new Animation(spritesheet,scaleWidth,scaleHeight);

    }
}
