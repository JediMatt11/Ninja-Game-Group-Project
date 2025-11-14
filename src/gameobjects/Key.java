package gameobjects;

import gameframework.gamecharacters.Player;
import gameframework.gameobjects.Collectible;

public class Key extends Collectible
{
    public Key(String name, int x, int y, int z, int scaleWidth, int scaleHeight)
    {
        super(name, x, y, z, scaleWidth, scaleHeight);
    }

    @Override
    public void collect()
    {
        super.collect();
        Player.collectKey(this);
    }
}
