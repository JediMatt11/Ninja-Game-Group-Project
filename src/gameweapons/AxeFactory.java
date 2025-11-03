package gameweapons;

import gameframework.gamecharacters.HitBox;
import gameframework.gamecharacters.Player;
import gameframework.weapons.WeaponFactory;

import java.awt.event.KeyEvent;

public class AxeFactory implements WeaponFactory {
    @Override
    public void createWeapon() {
        Axe axe = new Axe("axe",10,10,10, Player.getActivePlayer().getX(),Player.getActivePlayer().getY(),Player.getActivePlayer().getZ(), 20,20);

    }


}
