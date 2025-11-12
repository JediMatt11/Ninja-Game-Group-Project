package gameweapons;

import gameframework.gamecharacters.GameCharacter;
import gameframework.gamecharacters.HitBox;
import gameframework.gameobjects.GameObjects;
import gameframework.weapons.RangedWeapon;
import gameframework.weapons.Weapon;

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


}
