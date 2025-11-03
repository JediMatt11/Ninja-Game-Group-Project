package gameweapons;

import gameframework.gamecharacters.HitBox;
import gameframework.weapons.Weapon;

public class Axe extends Weapon {
    private int x;
    private int y;
    private int width;
    private int height;
    private int damage;
    private int speed;
    private int range;
    private HitBox axeHitbox;


    public Axe(String name, int damage, int range, int speed, int x, int y, int z, int width, int height) {
        super("Axe", damage, range, speed,x,y,z,width,height);
        axeHitbox = new HitBox(x,y,width,height);
    }


}
