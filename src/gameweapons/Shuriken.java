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


}
