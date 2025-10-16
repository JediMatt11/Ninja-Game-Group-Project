package gameobjects;

import gamecharacters.DarkElf;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.GameObjectFactory;

public class NinjaGameObjectFactory extends GameObjectFactory
{
    public GameObject createGameObject(String objectStr)
    {
        GameObject gameObject = super.createGameObject(objectStr);

        if (gameObject == null)
        {
            switch (type)
            {
                case NinjaGameObjectType.DARK_ELF:
                    gameObject = new DarkElf(subtype, posX, posY, 2, scaleWidth, scaleHeight);
                    break;
            }
        }
        return gameObject;

    }
}
