package hud;

import java.awt.image.BufferedImage;

import gameframework.GameThread;

public class Heart
{
    private BufferedImage fullHeart;
    private BufferedImage emptyHeart;

    private boolean heartIsEmpty;

    public boolean getHeartIsEmpty() {return heartIsEmpty;}
    public void setHeartIsEmpty(boolean heartIsEmpty)
    {
        this.heartIsEmpty = heartIsEmpty;
    }

    public Heart(boolean isEmpty)
    {
        fullHeart = GameThread.resourceManager.loadImageResource("hud/fullHeart.png","");
        emptyHeart = GameThread.resourceManager.loadImageResource("hud/emptyHeart.png","");

        this.heartIsEmpty = isEmpty;
    }

    public BufferedImage getSpriteState()
    {
        if (!heartIsEmpty)
        {
            return fullHeart;
        }
        else
        {
            return emptyHeart;
        }
    }
}
