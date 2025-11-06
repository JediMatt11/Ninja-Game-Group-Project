package gameweapons;

import gameframework.gamecharacters.GameCharacter;
import gameframework.gamecharacters.HitBox;
import gameframework.gameobjects.GameObjects;
import gameframework.weapons.Weapon;

public class Shuriken extends Weapon {

    private int x;
    private int y;
    private int width;
    private int height;


    public Shuriken(String name, GameCharacter weaponHolder) {
        super(name, weaponHolder, 10,100,100);

        this.setX(weaponHolder.getX());
        this.setY(weaponHolder.getY());
        this.setWidth(100);
        this.setHeight(100);

    }


    @Override
    public void update(GameObjects objects)
    {
        super.update(objects);

    }



    public int getX() {
        return x;
    }

    @Override
    public void setX(int x) {
        this.x = x;
    }

    @Override
    public int getY() {
        return y;
    }

    @Override
    public void setY(int y) {
        this.y = y;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }
}
