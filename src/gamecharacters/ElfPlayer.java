package gamecharacters;

import gameframework.GameThread;
import gameframework.gamecharacters.Player;
import gameframework.animations.Spritesheet;
import gameframework.animations.Animation;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Arrays;
import java.util.List;

public class ElfPlayer extends Player
{
    public ElfPlayer(String name, int x, int y,
                     int scaleWidth, int scaleHeight)
    {
        super(name, x, y, scaleWidth, scaleHeight);
    }

    @Override
    public void initializeStatus()
    {
        //initialize character attributes
        speed = 2;
        setTotalHealth(400);
        setCurHealth(400);
        curAnimation = idle;

    }

    @Override
    public void initializeAnimations()
    {
        //initialize all of this character's animations here
        Spritesheet spritesheet = new Spritesheet("elf_walk_right.png", 3, 2, 5);
        walkRight = new Animation(spritesheet, 150, 150);
        walkRight.setSpeed(5);

        spritesheet = new Spritesheet("elf_walk_left.png", 3, 2, 5, false);
        walkLeft = new Animation(spritesheet, 150, 150);
        walkLeft.setSpeed(5);


    }

}
