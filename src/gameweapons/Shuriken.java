package gameweapons;

import gameframework.gamecharacters.GameCharacter;
import gameframework.gameobjects.GameObjects;
import gameframework.weapons.MeleeHitBoxStrategy;
import gameframework.weapons.Projectile;
import gameframework.weapons.RangedWeapon;

public class Shuriken extends RangedWeapon {


    public Shuriken(String name, GameCharacter weaponHolder) {
        super(name, weaponHolder, 10,100,100);
        requiresUpdating = true;
        setStrategy(new MeleeHitBoxStrategy());
    }


    @Override
    public void update(GameObjects objects)
    {
        super.update((GameObjects) objects);

    }


    //create shuriken projectile
    @Override
    protected Projectile createProjectile() {
        int startX = getWeaponHolder().getX();
        int startY = getWeaponHolder().getY() + 70;

        int vx;

        if (getWeaponHolder().isMovingRight()) {
            vx = 10;
        } else {
            vx = -10;
        }

        Projectile shuriken = new Projectile("shuriken_static.png",startX, startY,vx,vx,100,100,true,getWeaponHolder());
        return shuriken;
    }
}
