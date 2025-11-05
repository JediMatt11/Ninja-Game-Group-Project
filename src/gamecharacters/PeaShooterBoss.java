package gamecharacters;

import gameframework.GameThread;
import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gamecharacters.GameCharacter;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.GameObjects;
import gameobjects.NinjaGameObjectType;

import java.awt.image.BufferedImage;
import java.util.LinkedList;

public class PeaShooterBoss extends GameCharacter {
    // timer variables for position switching
    private long lastSwitchTime;
    private static final long SWITCH_DELAY = 3000; // 3 seconds

    // position tracking
    private int currentPosition = 0; // 0=right, 1=upright, 2=up, 3=upleft, 4=left
    private static final int NUM_POSITIONS = 5;

    // diagonal animations
    private Animation attackUpRight;
    private Animation attackUpLeft;

    public PeaShooterBoss(String name, int x, int y, int z, int scaleWidth, int scaleHeight) {
        super(name, NinjaGameObjectType.PEASHOOTER_MINI_BOSS, x, y, scaleWidth, scaleHeight);
        System.out.println("PeaShooterBoss created at position: " + x + ", " + y);
        lastSwitchTime = System.currentTimeMillis();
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
        Spritesheet spritesheet;

        // idle
        BufferedImage idleImg = GameThread.resourceManager.loadImageResource("levels/level1/MiniBoss_2.png", "");
        idle = new Animation(idleImg, "peashooter_idle", scaleWidth, scaleHeight);

        // right
        spritesheet = new Spritesheet("peashooter_attack/peashooter_right.png", 1, 1, 1);
        attackRight = new Animation(spritesheet, scaleWidth, scaleHeight);

        // upright (diagonal)
        spritesheet = new Spritesheet("peashooter_attack/peashooter_upright.png", 1, 1, 1);
        attackUpRight = new Animation(spritesheet, scaleWidth, scaleHeight);

        // up
        spritesheet = new Spritesheet("peashooter_attack/peashooter_up.png", 1, 1, 1);
        attackUp = new Animation(spritesheet, scaleWidth, scaleHeight);

        // upleft (diagonal)
        spritesheet = new Spritesheet("peashooter_attack/peashooter_upleft.png", 1, 1, 1);
        attackUpLeft = new Animation(spritesheet, scaleWidth, scaleHeight);

        // left
        spritesheet = new Spritesheet("peashooter_attack/peashooter_left.png", 1, 1, 1);
        attackLeft = new Animation(spritesheet, scaleWidth, scaleHeight);

        curAnimation = idle;
    }

    public void update(GameObjects objects) {
        super.update(objects);

        // boss is stationary - no movement
        velX = 0;
        velY = 0;

        // check if time to switch positions
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastSwitchTime >= SWITCH_DELAY) {
            switchPositions();
            lastSwitchTime = currentTime;
        }

        // projectile shooting
    }

    private void switchPositions() {
        // cycle through positions
        currentPosition++;
        if (currentPosition >= NUM_POSITIONS) {
            currentPosition = 0;
        }

        // update animation based on the current position
        switch (currentPosition) {
            case 0: // Right
                curAnimation = attackRight;
                //System.out.println("PeaShooterBoss is facing RIGHT");
                break;
            case 1: // UpRight
                curAnimation = attackUpRight;
                //System.out.println("PeaShooterBoss is facing UPRIGHT");
                break;
            case 2: // Up
                curAnimation = attackUp;
                //System.out.println("PeaShooterBoss is facing UP");
                break;
            case 3: // UpLeft
                curAnimation = attackUpLeft;
                //System.out.println("PeaShooterBoss is facing UPLEFT");
                break;
            case 4: // Left
                curAnimation = attackLeft;
                //System.out.println("PeaShooterBoss is facing LEFT");
                break;
        }
    }
}