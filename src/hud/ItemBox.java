package hud;

import gameframework.GameThread;
import gameframework.animations.Animation;

import java.awt.image.BufferedImage;

public class ItemBox
{
    public BufferedImage emptyBox;
    private BufferedImage Shuriken;
    private Animation cooldown;

    public ItemBox()
    {
        emptyBox = GameThread.resourceManager.loadImageResource("hud/itemBox.png","");
    }
}
