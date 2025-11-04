package gameweapons;

import gameframework.gamecharacters.GameCharacter;
import gameframework.gamecharacters.Player;
import gameframework.weapons.Weapon;
import gameframework.weapons.WeaponFactory;

public class ShurikenFactory implements WeaponFactory {
    @Override
    public Weapon createWeapon(GameCharacter weaponHolder) {

        Shuriken shuriken = new Shuriken("shuriken", weaponHolder);

        return shuriken;
    }


}
