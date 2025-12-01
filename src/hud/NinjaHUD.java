package hud;

import gamecharacters.NinjaPlayer;
import gameframework.GameThread;
import gameframework.display.GameDisplay;
import gameframework.display.HUDPanel;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;

public class NinjaHUD extends HUDPanel
{
    private BufferedImage coinSprite;
    private BufferedImage keySprite;
    private Font pixelifySans;

    public final int HEART_VALUE = 100;
    private final int scale = 80;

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

        coinSprite=GameThread.resourceManager.loadImageResource("hud/Coin.png","");
        keySprite = GameThread.resourceManager.loadImageResource("hud/Key.png","");

        pixelifySans = new Font("Pixelify Sans",Font.PLAIN,60);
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

        //sets properties of the text
        g.setFont(pixelifySans);
        g.setColor(Color.orange);

        //draws amount of coins a player has.
        g.drawImage(coinSprite,convertToHUDCoords(0,'X'),
                convertToHUDCoords(scale+scale/8,'Y'),scale/2,scale/2,null);

        g.drawString(":"+player.getCoins(),convertToHUDCoords(scale/2,'X'),
                convertToHUDCoords(scale+48,'Y'));

        //draws the amount of keys that the player has
        g.drawImage(keySprite,convertToHUDCoords(scale+scale,'X'),
                convertToHUDCoords(scale+scale/8,'Y'),scale,scale/2,null);
        g.drawString(":"+player.getKeys(),convertToHUDCoords(scale*3,'X'),
                convertToHUDCoords(scale+48,'Y'));
    }
}
