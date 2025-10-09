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

    }

    @Override
    public void initializeAnimations()
    {
        //initialize all of this character's animations here

    }

}
