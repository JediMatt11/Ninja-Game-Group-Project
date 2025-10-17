package gamecharacters;

import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gamecharacters.GameCharacter;
import gameframework.gameobjects.GameObject;
import gameobjects.NinjaObjectType;

import java.util.LinkedList;

public class DarkElf extends GameCharacter
{
    public DarkElf(String name,
                   int x, int y, int z,
                   int scaleWidth, int scaleHeight)
    {
        super(name, NinjaObjectType.DARK_ELF,
                x, y, scaleWidth, scaleHeight);
    }

    @Override
    public void initializeStatus()
    {
        speed = 3;
        setTotalHealth(200);
        setCurHealth(200);
        curAnimation = walkLeft;
    }

    @Override
    public void initializeAnimations()
    {
        Spritesheet spritesheet = new Spritesheet("elf2_walk_left.png",
                3, 2,5, false);
        walkLeft = new Animation(spritesheet, scaleWidth, scaleHeight);
    }

    public void update(LinkedList<GameObject> objects)
    {
        super.update(objects);

        int randomNumber = (int)(Math.random() * 50);

        if (randomNumber < 12)
            velX = getSpeed();
        else if (randomNumber < 25)
            velX = - getSpeed();
        /*else if (randomNumber < 45)
            velY = getSpeed();
        else
            velY = -getSpeed();*/

    }
}
