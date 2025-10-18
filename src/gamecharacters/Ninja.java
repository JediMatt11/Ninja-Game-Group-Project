package gamecharacters;

import gameframework.gamecharacters.GameCharacter;
import gameframework.gameobjects.GameObject;
import gameobjects.NinjaGameObjectType;

import java.util.LinkedList;

public class Ninja extends GameCharacter {

    public Ninja(String name,
                   int x, int y, int z,
                   int scaleWidth, int scaleHeight)
    {
        super(name, NinjaGameObjectType.NINJA,
                x, y, scaleWidth, scaleHeight);
    }

    @Override
    public void initializeStatus() {
        speed = 1;
        setTotalHealth(200);
        setCurHealth(200);
        curAnimation = walkLeft;
    }

    @Override
    public void initializeAnimations() {

    }

    @Override
    public void update(LinkedList<GameObject> objects) {
        super.update(objects);
    }
}
