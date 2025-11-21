package gameweapons;

import gameframework.gamecharacters.GameCharacter;
import gameframework.gameobjects.GameObjects;
import gameframework.weapons.Projectile;
import gameframework.weapons.RangedWeapon;

public class Kunai extends RangedWeapon {
    public Kunai(String name, GameCharacter weaponHolder) {
        super(name, weaponHolder, 1, 75, 75);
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

        return null;
    }

}
