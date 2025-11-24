package gamecharacters;

import gameframework.GameThread;
import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gameai.navigation.EnemyPathing;
import gameframework.gameai.navigation.GroundPathingEnemy;
import gameframework.gamecharacters.GameCharacter;
import gameframework.gamecharacters.Player;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.GameObjects;
import gameobjects.NinjaGameObjectType;

import java.util.LinkedList;
import java.util.Objects;

public class SamuraiBoss extends GameCharacter implements EnemyPathing
{
    protected Animation jumpLeft;
    protected Animation jumpRight;
    private final int DETECTION_RANGE = 500;
    int i=0;

    public SamuraiBoss(String name, int x, int y, int z, int scaleWidth, int scaleHeight)
    {
        super(name, NinjaGameObjectType.SAMURAI_MINI_BOSS, x, y, scaleWidth, scaleHeight);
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

        spritesheet = new Spritesheet("samurai_walk_right.png",1,4,4);
        walkRight = new Animation(spritesheet, scaleWidth,scaleHeight);
        walkRight.setSpeed(3);

        spritesheet = new Spritesheet("samurai_walk_left.png", 4,1,4);
        walkLeft = new Animation(spritesheet,scaleWidth,scaleHeight);
        walkLeft.setSpeed(3);

        spritesheet = new Spritesheet("samurai_idle.png",3,1,3);
        idle = new Animation(spritesheet,scaleWidth,scaleHeight);
        idle.setSpeed(10);

        spritesheet = new Spritesheet("samurai_jump_right.png",3,1,3);
        jumpRight = new Animation(spritesheet,scaleWidth,scaleHeight);
        jumpRight.setSpeed(3);

        spritesheet = new Spritesheet("samurai_jump_left.png",3,1,3);
        jumpLeft = new Animation(spritesheet,scaleWidth,scaleHeight);
        jumpLeft.setSpeed(3);

        spritesheet = new Spritesheet("samurai_attack_right.png",1,1,1);
        attackRight = new Animation(spritesheet,scaleWidth,scaleHeight);

        spritesheet = new Spritesheet("samurai_attack_left.png",1,1,1);
        attackLeft = new Animation(spritesheet,scaleWidth,scaleHeight);

    }

    public void update(GameObjects objects)
    {
        if(getCurHealth()<=0)
            GameThread.data.removeObjectWhenSafe(this);
        if ()
        moveLeft(false);

    }

    public void attack()
    {
        if(Player.getActivePlayer().getX() > getX())
           curAnimation =  attackRight;
        else curAnimation =  attackLeft;
    }

    public void jumpAtPlayer()
    {
        if(Player.getActivePlayer().getX() > getX())
            curAnimation = jumpRight;
        else curAnimation = jumpLeft;

    }

}
