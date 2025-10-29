package HUD;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class Heart
{
    private File fullHeartSprite = new File("HUD/fullHeart.png");
    private File emptyHeartSprite = new File("HUD/emptyHeart.png");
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
        try
        {
            fullHeart = ImageIO.read(emptyHeartSprite);
            emptyHeart = ImageIO.read(emptyHeartSprite);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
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
