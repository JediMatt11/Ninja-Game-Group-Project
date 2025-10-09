package gameobjects;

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
            }
        }
        return gameObject;
    }
}
