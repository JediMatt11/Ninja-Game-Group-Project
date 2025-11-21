package hud;

import gamecharacters.NinjaPlayer;
import gameframework.display.GameDisplay;
import gameframework.display.HUDPanel;

import java.awt.*;
import java.util.ArrayList;

public class NinjaHUD extends HUDPanel
{
    public final int HEART_VALUE = 100;
    public final int scale = 80;

    private NinjaPlayer player;

    private int lastHealth;

    private ArrayList <Heart> hearts;


    public NinjaPlayer getPlayer() {return player;}
    public void setPlayer(NinjaPlayer player)
    {
        if (player != null)
            this.player = player;
    }

    public NinjaHUD(int posX, int posY, int width, int height,
                    GameDisplay gameDisplay, NinjaPlayer player)
    {
        super(posX,posY,width,height,gameDisplay);
        setPlayer(player);
        enable(true);

        setTransparentBackground(true);

        hearts = new ArrayList<>();
        initializeHearts();

        lastHealth = 0;
    }

    private void initializeHearts()
    {
        //will be used to generate the amount of hearts a player has initially
        int heartAmount = player.getTotalHealth()/HEART_VALUE;
        while (heartAmount > 0)
        {
            Heart emptyHeart = new Heart(true);
            hearts.add(emptyHeart);
            heartAmount --;
        }

        //will be used to generate the amount of hearts that are full
        //this is where the issue is
        int fullHeartAmount = player.getCurHealth()/HEART_VALUE;
        for (Heart heart: hearts)
        {
            //this is somehow setting all the hearts at the same time??
            if (fullHeartAmount > 0)
                heart.setHeartIsEmpty(false);

            fullHeartAmount --;
        }
    }

    @Override
    public void displayContents(Graphics g)
    {
        if (!isEnabled()) return;

        //display item box on screen
        ItemBox box = new ItemBox();
        g.drawImage(box.initializeCurrentItem(),convertToHUDCoords(0,'X'),
                convertToHUDCoords(0, 'Y'),scale,scale,null);

        //checks to update the status of hearts and clears the hearts
        if (player.getCurHealth() != lastHealth)
        {
            hearts.clear();
            initializeHearts();
            lastHealth = player.getCurHealth();

        }

        //draws the hearts
        int xPos = scale;
        for (Heart heart : hearts)
        {
            g.drawImage(heart.getSpriteState(), convertToHUDCoords(xPos, 'X'),
                    convertToHUDCoords(0, 'Y'), scale, scale, null);
            xPos += scale;
        }
    }
}
