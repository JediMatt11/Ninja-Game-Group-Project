package gamecharacters;

import gameframework.GameThread;
import gameframework.animations.Animation;
import gameframework.gamecharacters.GameCharacter;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.GameObjects;
import gameobjects.NinjaGameObjectType;

import java.awt.image.BufferedImage;
import java.util.LinkedList;

public class PeaShooterBoss extends GameCharacter {
    public PeaShooterBoss(String name, int x, int y, int z, int scaleWidth, int scaleHeight) {
        super(name, NinjaGameObjectType.PEASHOOTER_MINI_BOSS, x, y, scaleWidth, scaleHeight);
        System.out.println("PeaShooterBoss created at position: " + x + ", " + y);
    }

    @Override
    public void initializeStatus() {
        speed = 0;
        setTotalHealth(400);
        setCurHealth(400);
        curAnimation = idle;
    }

    @Override
    public void initializeAnimations() {
        // loading idle sprite
        BufferedImage idleImg = GameThread.resourceManager.loadImageResource("levels/level1/MiniBoss_2.png", "");
        idle = new Animation(idleImg, "peashooter_idle", scaleWidth, scaleHeight);

        curAnimation = idle;
    }

    public void update(LinkedList<GameObject> objects) {
        super.update((GameObjects) objects);

        // boss is stationary - no movement
        // velocity stays at zero
        velX = 0;
        velY = 0;

        // keep idle animation active
        curAnimation = idle;

        // projectile shooting
    }
}