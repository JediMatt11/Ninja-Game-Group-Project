package gameobjects;

import gameframework.gamecharacters.Player;
import gameframework.gameobjects.Collectible;

public class Coin extends Collectible
{
    public Coin(String name, int x, int y, int z, int scaleWidth, int scaleHeight)
    {
        super(name, x, y, z, scaleWidth, scaleHeight);
    }

    @Override
    public void collect()
    {
        super.collect();
        Player.collectCoin();
    }


    //Changed coin to extend collectible, previous implementation wasn't scalable Nate F.
}

