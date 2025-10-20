package gamecharacters;


import gameframework.GameThread;
import gameframework.animations.Animation;
import gameframework.gamecharacters.GameCharacter;
import gameobjects.NinjaGameObjectType;

import java.awt.image.BufferedImage;

public class FireSpirit extends GameCharacter
{
    public FireSpirit(String name,
                      int x, int y, int z,
                      int scaleWidth, int scaleHeight)
    {
        super(name, NinjaGameObjectType.FIRE_SPIRIT,
                x, y, scaleWidth, scaleHeight);
    }

    @Override
    public void initializeStatus()
    {
        speed = 2;
        setTotalHealth(100);
        setCurHealth(100);
        curAnimation = idle;

    }

    @Override
    public void initializeAnimations()
    {
        BufferedImage image = GameThread.resourceManager.loadImageResource("spritesheets/fire_idle.png", "");
        idle = new Animation(image, "fire_idle", scaleWidth, scaleHeight);

    }
}
