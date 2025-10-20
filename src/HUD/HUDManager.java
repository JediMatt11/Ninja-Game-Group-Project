package HUD;

import gamecharacters.NinjaPlayer;

import java.util.ArrayList;

public class HUDManager
{
    private NinjaPlayer player;

    private int hearts;
    private int arrowAmount;
    private int kunaiAmount;
    private int shurikenAmount;


    public NinjaPlayer getPlayer() {return player;}
    public void setPlayer(NinjaPlayer player)
    {
        if (player != null)
            this.player = player;
    }

    public HUDManager(NinjaPlayer player)
    {
        setPlayer(player);
    }

    public void displayInteraction()
    {
        //This method will be used to display any dialog between players and npc
    }

    public void initializeHearts()
    {
        //will be used to generate the amount of hearts a player has
    }
}
