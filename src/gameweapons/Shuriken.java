package gameweapons;

import gameframework.GameThread;
import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gamecharacters.GameCharacter;
import gameframework.gamecharacters.HitBox;
import gameframework.gameobjects.GameObjects;
import gameframework.weapons.Weapon;

import java.awt.image.BufferedImage;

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
        super(name, weaponHolder, 10,20,20);
        width = 20;
        height = 20;
        shurikenHitbox = new HitBox(weaponHolder.getX(), weaponHolder.getY(), width,height);

        initializeWeaponAnimation();


    }



    @Override
    public void update(GameObjects objects)
    {
        super.update(objects);

    }


    //create weapon animation
    @Override
    public void initializeWeaponAnimation() {


      /*  Spritesheet spritesheet = new Spritesheet("shuriken_static.png", 1, 1, 1, false);
        weaponIdle = new Animation(spritesheet, width, height);*/
    }


}
