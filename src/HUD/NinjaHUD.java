package HUD;

import gamecharacters.NinjaPlayer;
import gameframework.display.GameDisplay;
import gameframework.display.HUDPanel;

import java.awt.*;
import java.util.ArrayList;

public class NinjaHUD extends HUDPanel
{
    public final int HEART_VALUE = 100;

    private NinjaPlayer player;
    private ArrayList <Heart> hearts;


    public NinjaPlayer getPlayer() {return player;}
    public void setPlayer(NinjaPlayer player)
    {
        if (player != null)
            this.player = player;

        hearts = new ArrayList<>();
    }

    public NinjaHUD(GameDisplay gameDisplay, NinjaPlayer player)
    {
        super(100,100,200,100,gameDisplay);
        setPlayer(player);

        setTransparentBackground(true);

    }

    public void initializeHearts()
    {
        //will be used to generate the amount of hearts a player has/ initially
        int heartAmount = player.getTotalHealth()/HEART_VALUE;
        Heart emptyHeart = new Heart(true);
        while (heartAmount > 0)
        {
            hearts.add(emptyHeart);
            heartAmount -= 1;
        }

        //will be used to generate the amount of hearts that are full
        int fullHeartAmount = player.getCurHealth()/HEART_VALUE;
        while (fullHeartAmount > 0)
        {
            for (Heart heart: hearts)
            {
                heart.setHeartIsEmpty(false);
                fullHeartAmount --;
            }
        }
    }

    @Override
    public void displayContents(Graphics g)
    {
        if (!isEnabled())
            return;
        //display hearts on screen
        initializeHearts();
        for (Heart heart: hearts)
        {
            int xPos = 10;
            g.drawImage(heart.getSpriteState(), convertToHUDCoords(xPos, 'X'),
                    convertToHUDCoords(20, 'Y'), 16, 16, null);
            xPos+=16;
        }

    }
}
