package gameobjects;

import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.InanimateObject;

import java.awt.*;
import java.util.LinkedList;

public class NinjaShuriken extends InanimateObject {
    Point ninjaPositon;
    Point targetPositon;
    private boolean atNinja = true;
    private boolean atTarget = false;
    private boolean hone = true;

    public NinjaShuriken(String name, int x, int y, int z, int scaleWidth, int scaleHeight, Point ninjaPositon, Point targetPositon) {
        super(name, x, y, z, scaleWidth, scaleHeight);
        this.ninjaPositon = ninjaPositon;
        this.targetPositon = targetPositon;
    }

    @Override
    public boolean isUnmovable() {
        return false;
    }

    @Override
    public void update(LinkedList<GameObject> objects) {
        super.update(objects);

        if (atNinja){
            setPosition(ninjaPositon.x, ninjaPositon.y);
            atNinja = false;
        }

        if (!atTarget){
            if (hone){

            }
            else{

            }

        }

    }
}
