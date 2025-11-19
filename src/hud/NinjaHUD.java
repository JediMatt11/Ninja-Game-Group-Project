package hud;

import gamecharacters.ElfPlayer;
import gamecharacters.NinjaPlayer;
import gameframework.display.GameDisplay;
import gameframework.display.HUDPanel;

import java.awt.*;
import java.util.ArrayList;

public class NinjaHUD extends HUDPanel {
    public final int HEART_VALUE = 100;
    public final int scale = 80;

    private NinjaPlayer player;
    private ElfPlayer elfPlayer;
    private ArrayList<Heart> hearts;



    public NinjaPlayer getPlayer() {
        return player;
    }

    public void setPlayer(NinjaPlayer player) {
        if (player != null)
            this.player = player;
        System.out.println(player);

        hearts = new ArrayList<>();
        initializeHearts();

    }

    public NinjaHUD(int posX, int posY, int width, int height,
                    GameDisplay gameDisplay, NinjaPlayer player) {
        super(posX, posY, width, height, gameDisplay);
        setPlayer(player);
        enable(true);

        setTransparentBackground(true);


    }

    public void initializeHearts() {
        //will be used to generate the amount of hearts a player has/ initially
        int heartAmount = player.getTotalHealth() / HEART_VALUE;
        Heart emptyHeart = new Heart(true);
        while (heartAmount > 0) {
            hearts.add(emptyHeart);
            heartAmount -= 1;
        }

        //will be used to generate the amount of hearts that are full
        int fullHeartAmount = player.getCurHealth() / HEART_VALUE;
        while (fullHeartAmount > 0) {
            for (Heart heart : hearts) {
                heart.setHeartIsEmpty(false);
                fullHeartAmount--;
            }
        }
    }

    @Override
    public void displayContents(Graphics g) {
        if (!isEnabled())
            return;
        //display item box on screen
        ItemBox box = new ItemBox();
        g.drawImage(box.emptyBox, convertToHUDCoords(0, 'X'),
                convertToHUDCoords(0, 'Y'), scale, scale, null);

        //display hearts on screen
        int xPos = scale;
        for (Heart heart : hearts) {
            g.drawImage(heart.getSpriteState(), convertToHUDCoords(xPos, 'X'),
                    convertToHUDCoords(0, 'Y'), scale, scale, null);
            xPos += scale;
        }

        int lastHealth = player.getCurHealth();
        if(player.getCurHealth() != lastHealth)
            initializeHearts();

        // === Draw coin icon and text ===
        // Optional: if you have a coin sprite image, load it here
        Image coinIcon = Toolkit.getDefaultToolkit().getImage("assets/hud/coin.png");
        int coinX = xPos + 20;
        int coinY = convertToHUDCoords(10, 'Y');
        int coinSize = 50;

        g.drawImage(coinIcon, coinX, coinY, coinSize, coinSize, null);

        // Draw coin count text
        g.setColor(Color.YELLOW);
        g.setFont(new Font("Arial", Font.BOLD, 28));

        // Show the player's current coin count (or 0 if null)
        int coinCount = (elfPlayer != null) ? elfPlayer.getCoins() : 0;
        g.drawString("Coins: " + coinCount, convertToHUDCoords(scale + 10, 'X'), convertToHUDCoords(40, 'Y'));
    }
}
