package hud;

import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;

public class Heart
{
    private Animation fullHeart;
    private Animation emptyHeart;

    private boolean heartIsEmpty;

    public boolean getHeartIsEmpty() {return heartIsEmpty;}
    public void setHeartIsEmpty(boolean heartIsEmpty)
    {
        this.heartIsEmpty = heartIsEmpty;
    }

    public Heart(boolean isEmpty)
    {
        this.heartIsEmpty = isEmpty;
    }

    public void initializeSprite()
    {
        if (heartIsEmpty)
        {
            Spritesheet fullHeartSprite = new Spritesheet("HUD/emptyHeart.png", 1, 1, 1);
            fullHeart = new Animation(fullHeartSprite, 16, 16);
        }
        else
        {
            Spritesheet emptyHeartSprite = new Spritesheet("HUD/emptyHeart.png", 1, 1, 1);
            emptyHeart = new Animation(emptyHeartSprite, 16, 16);
        }
    }
}
