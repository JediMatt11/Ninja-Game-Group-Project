package gamecharacters;



import gameframework.GameThread;
import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gamecharacters.GameCharacter;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.GameObjects;
import gameobjects.NinjaGameObjectType;
import gameobjects.PeaProjectile;

import java.awt.image.BufferedImage;
import java.util.LinkedList;

public class PeaShooterBoss extends GameCharacter {
    // timer variables for position switching
    private long lastSwitchTime;
    private static final long SWITCH_DELAY = 3000; // 3 seconds

    // shooting
    private long lastShootTime;
    private static final long SHOOT_DELAY = 1000; // 1 second between shots
    private static final float PROJECTILE_SPEED = 6.0f;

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
        lastShootTime = System.currentTimeMillis();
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
        if (currentTime - lastShootTime >= SHOOT_DELAY) {
            shoot();
            lastShootTime = currentTime;
        }
    }

    private void shoot() {
        // Get the active player
        gameframework.gamecharacters.Player player = gameframework.gamecharacters.Player.getActivePlayer();
        if (player == null) return; // no player to shoot at
        
        // Calculate projectile spawn position (center of boss)
        int px = getX() + (scaleWidth / 2) - 6; // center horizontally (projectile is 12px wide)
        int py = getY() + (scaleHeight / 2) - 6; // center vertically (projectile is 12px tall)
        
        // Calculate direction vector to player (use getBounds to get size)
        int playerCenterX = player.getX() + (player.getBounds().width / 2);
        int playerCenterY = player.getY() + (player.getBounds().height / 2);
        
        float dx = (float)(playerCenterX - (getX() + scaleWidth / 2));
        float dy = (float)(playerCenterY - (getY() + scaleHeight / 2));
        
        // Normalize the direction vector
        float distance = (float) Math.sqrt(dx * dx + dy * dy);
        if (distance == 0) return; // player is at same position
        
        float vx = (dx / distance) * PROJECTILE_SPEED;
        float vy = (dy / distance) * PROJECTILE_SPEED;
        
        // Update animation to face the player
        updateAnimationTowardsPlayer(dx, dy);

        PeaProjectile p = new PeaProjectile("pea", px, py, getZ(), 12, 12, vx, vy);
        // use thread-safe addition to avoid ConcurrentModificationException
        GameThread.data.addObjectWhenSafe(p);
    }
    
    private void updateAnimationTowardsPlayer(float dx, float dy) {
        // Determine which animation to use based on angle to player
        double angle = Math.atan2(dy, dx);
        double degrees = Math.toDegrees(angle);
        
        // Normalize to 0-360
        if (degrees < 0) degrees += 360;
        
        // Choose animation based on angle (8 directions, but we only have 5)
        if (degrees >= 337.5 || degrees < 22.5) {
            curAnimation = attackRight; // Right (0°)
        } else if (degrees >= 22.5 && degrees < 67.5) {
            curAnimation = attackUpRight; // UpRight (45°)
        } else if (degrees >= 67.5 && degrees < 112.5) {
            curAnimation = attackUp; // Up (90°)
        } else if (degrees >= 112.5 && degrees < 157.5) {
            curAnimation = attackUpLeft; // UpLeft (135°)
        } else if (degrees >= 157.5 && degrees < 202.5) {
            curAnimation = attackLeft; // Left (180°)
        } else if (degrees >= 202.5 && degrees < 247.5) {
            curAnimation = attackUpLeft; // DownLeft (225°) - reuse UpLeft
        } else if (degrees >= 247.5 && degrees < 292.5) {
            curAnimation = attackUp; // Down (270°) - reuse Up
        } else {
            curAnimation = attackUpRight; // DownRight (315°) - reuse UpRight
        }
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