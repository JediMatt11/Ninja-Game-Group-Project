package gamecharacters;

import gameframework.GameData;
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

public class SamuraiBoss extends GameCharacter
{
    protected Animation jumpLeft;
    protected Animation jumpRight;
    private final int DETECTION_RANGE = 500;
    private boolean canSeePlayer;
    private final int PATROL_WAIT_TIMER = 60;
    private int patrol_timer;
    private boolean patrol_left;
    private int stored_x_position;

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
        canSeePlayer=false;
        patrol_timer=0;
        patrol_left = true;
        stored_x_position = getX();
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
        stored_x_position = getX();
        if(getCurHealth()<=0)
            GameThread.data.removeObjectWhenSafe(this);
        setCanSeePlayer();
        if (!canSeePlayer)
        {
            if (patrol_timer > (PATROL_WAIT_TIMER / 2))
            {
                velX = -speed;
                curAnimation = walkLeft;
            } else
            {
                velX = speed;
                curAnimation = walkRight;
            }
            patrol_timer++;
            if (patrol_timer == PATROL_WAIT_TIMER)
                patrol_timer = 0;

            if(!didXValueUpdate(getX()))
            {
                velX=-velX;
                if (velX>0)
                {
                    curAnimation = walkRight;
                    patrol_timer = 30;
                }
                else
                {
                    curAnimation = walkLeft;
                    patrol_timer = 0;
                }

            }
        }
        else
        {

        }
    }

    public void setCanSeePlayer()
    {
        if (calculateDistanceToObject(Player.getActivePlayer())>DETECTION_RANGE
                && getY() - Player.getActivePlayer().getY() <=0) // so the boss doesn't target the player if they are in the section below it
            canSeePlayer=true;
        else canSeePlayer=false;
    }

    public boolean didXValueUpdate(int new_x)
    {
        if (new_x!=stored_x_position)
            return true;
        else return false;
    }

    public void patrol()
    {
        curAnimation = walkLeft;
        velX = -speed;
        while (PATROL_WAIT_TIMER > patrol_timer)
        {
            patrol_timer++;
        }

        patrol_left=false;
        curAnimation = walkRight;
        velX = speed;
        while (patrol_timer>0)
        {
            patrol_timer--;
        }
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
