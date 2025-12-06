package gamecharacters;

import gameframework.GameThread;
import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gamecharacters.GameCharacter;
import gameframework.gamecharacters.Player;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.GameObjects;
import gameobjects.NinjaGameObjectType;



public class SamuraiBoss extends GameCharacter
{
    protected Animation jumpLeft;
    protected Animation jumpRight;
    private final int DETECTION_RANGE = 500;
    private boolean canSeePlayer;
    private final int PATROL_WAIT_TIMER = 500;
    private int patrol_timer;
    private int stored_x_position;
    private int frame_count;
    private final int JUMP_COOLDOWN = 10000;
    private final int JUMP_RANGE = 250;
    private long last_jump_used;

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
        stored_x_position = getX();
        frame_count = 0;
        last_jump_used = 0;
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

        super.update(objects);

        if(getCurHealth()<=0)
            GameThread.data.removeObjectWhenSafe(this);
        setCanSeePlayer();
        if (!canSeePlayer)
        {
            if (patrol_timer < (PATROL_WAIT_TIMER / 2))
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

            if(!didXValueUpdate(getX()) && frame_count>10)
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
                frame_count = 0;
            }
        }
        else
        {
            if (getDistanceFromPlayer()>JUMP_RANGE && (System.currentTimeMillis()-last_jump_used) > JUMP_COOLDOWN)
            {
                System.out.println("Jump");
                System.out.println(System.currentTimeMillis()-last_jump_used);
                last_jump_used = System.currentTimeMillis();
                jumpAtPlayer();
            }
            System.out.println(velY);
        }
        stored_x_position = getX();

    }

    public void setCanSeePlayer()
    {
        if (getDistanceFromPlayer()<DETECTION_RANGE)
            canSeePlayer=true;
        else canSeePlayer=false;
    }

    public boolean didXValueUpdate(int new_x)
    {
        if (new_x!=stored_x_position)
            return true;
        else return false;
    }


    public void attack()
    {
        //if(Player.getActivePlayer().getX() > getX())
           // curAnimation =  attackRight;
       // else curAnimation =  attackLeft;
    }

    public void jumpAtPlayer()
    {
        velY=jumpImpulse;
        setInMidAir(true);
        if(Player.getActivePlayer().getX() > getX())
        {
            changeActiveAnimation(jumpRight,false);
            System.out.println("\n"+velY+"\n");
            velX = speed;
        }
        else
        {
            changeActiveAnimation(jumpLeft,false);
            System.out.println("\n"+velY+"\n");
            velX = -speed;
        }

    }

    public double getDistanceFromPlayer()
    {
        return calculateDistanceToObject(Player.getActivePlayer());
    }

    public boolean latch(GameObject platformObject)
    {
        System.out.println("samurai latched to floor.");
        return super.latch(platformObject);

    }


}
