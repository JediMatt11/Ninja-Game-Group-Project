package gameweapons;

import gameframework.animations.Spritesheet;
import gameframework.gamecharacters.GameCharacter;
import gameframework.gamecharacters.HitBox;
import gameframework.weapons.Weapon;

public class Shuriken extends Weapon {
    private int x;
    private int y;
    private int width;
    private int height;
    private int damage;
    private int speed;
    private int range;
    private HitBox shurikenHitbox;


    public Shuriken(String name, GameCharacter weaponHolder) {
        super("shuriken", weaponHolder, 10,20,20);
        width = 20;
        height = 20;
        shurikenHitbox = new HitBox(weaponHolder.getX(), weaponHolder.getY(), width,height);

        Spritesheet sp = new Spritesheet("shuriken_animated.png",1,1,1,false);

    }



}
