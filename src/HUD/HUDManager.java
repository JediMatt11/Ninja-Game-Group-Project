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
}
