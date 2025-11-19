package hud;

import gameframework.GameThread;
import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;

import java.awt.image.BufferedImage;

public class ItemBox
{
    private BufferedImage emptyBox;
    private BufferedImage shuriken;
    private Animation cooldown;

    public ItemBox()
    {
        emptyBox = GameThread.resourceManager.loadImageResource("hud/itemBox.png","");
        shuriken = GameThread.resourceManager.loadImageResource("hud/shuriken.png","");

    }

    public BufferedImage initializeCurrentItem()
    {
        BufferedImage currentItem;
        return currentItem = emptyBox;
    }
}
