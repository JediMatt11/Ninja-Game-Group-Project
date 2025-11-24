package gameweapons;

import gameframework.gamecharacters.GameCharacter;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.GameObjects;
import gameframework.weapons.Projectile;
import gameframework.weapons.RangedWeapon;

public class Shuriken extends RangedWeapon {


    public Shuriken(String name, GameCharacter weaponHolder) {
        super(name, weaponHolder, 10,100,100);
        requiresUpdating = true;
    }


    @Override
    public void update(GameObjects objects)
    {
        super.update((GameObjects) objects);

    }

    @Override
    protected Projectile createProjectile() {

        int startX = getWeaponHolder().getX();
        int startY = getWeaponHolder().getY();

        int vx;

        if (getWeaponHolder().isMovingRight()) {
            vx = 10;
        } else {
            vx = -10;
        }

        //need to initialize projectile

        return new ShurikenProjectile("shuriken_static.png",startX,startY,vx,0,100,100,true,getWeaponHolder());

    }




}
