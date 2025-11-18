package gameobjects;

import gameframework.GameThread;
import gameframework.animations.Animation;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.InanimateObject;
import gameframework.gameobjects.GameObjects;

import java.awt.*;
import java.awt.image.BufferedImage;

import static java.lang.Math.sqrt;

public class PeaProjectile extends InanimateObject {
    GameObject targetPlayer;
    Point targetPosition;
    Point startPosition;
    private boolean atBoss = true;
    private boolean atTarget = false;
    private int speed = 6;
    private long ttlStartTime = 0;
    private int ttlDelay = 3500; // 3.5 seconds to live
    private double vx;
    private double vy;

    public PeaProjectile(String name, int x, int y, int z, int scaleWidth, int scaleHeight, GameObject player) {
        super(name, x, y, z, scaleWidth, scaleHeight);
        setType(NinjaGameObjectType.PEA_PROJECTILE);

        this.targetPlayer = player;
        this.targetPosition = new Point(player.getX(), player.getY());
        this.startPosition = new Point(x, y);
        requiresUpdating = true;
        this.ttlStartTime = System.currentTimeMillis();

        setGravity(0);

        initVelocityVectors();
    }

    @Override
    protected void initializeBaseAnimation(BufferedImage image) {
        BufferedImage peaImg = GameThread.resourceManager.loadImageResource(
                "pea_projectile.png", "level1"
        );

        if (peaImg != null) {
            Animation projAnim = new Animation(peaImg, "pea_projectile", scaleWidth, scaleHeight);
            projAnim.setSpeed(0);

            // adjust borders for unmovable objects
            if (isUnmovable()) {
                projAnim.adjustFrameBordersPosition(getX(), getY());
            }

            changeActiveAnimation(projAnim, true);
        } else {
            System.err.println("ERROR: Could not load pea image for pea projectile!");
        }
    }

    @Override
    public boolean shouldIgnoreCollisionWith(GameObject other) {
        boolean shouldIgnore = false;

        switch (other.getType()) {
            case NinjaGameObjectType.PEASHOOTER_MINI_BOSS:
                shouldIgnore = true;  // don't collide with the boss
                break;
        }
        return shouldIgnore;
    }

    @Override
    public boolean handleObjectCollision(GameObject object) {
        return false;
    }

    @Override
    public boolean isUnmovable() {
        return false;  // projectile moves
    }

    @Override
    public void update(GameObjects objects) {
        super.update(objects);

        long currentTime = System.currentTimeMillis();

        // if at boss position initially, move to start position
        if (atBoss) {
            setPosition(startPosition.x, startPosition.y);
            atBoss = false;
        }

        // move the projectile if not at target
        if (!atTarget) {
            int currentX = getX();
            int currentY = getY();

            // simple straight-line movement
            setPosition(currentX + (int)vx, currentY + (int)vy);
        }

        // check if the time to live has run out
        if (currentTime > ttlStartTime + ttlDelay) {
            GameThread.data.removeObjectWhenSafe(this);
            return;
        }
    }

    private void initVelocityVectors() {
        // calculate the direction vector
        int dx = targetPosition.x - startPosition.x;
        int dy = targetPosition.y - startPosition.y;

        // calculate distance
        double len = sqrt(dx * dx + dy * dy);

        // normalize and apply speed
        double nx = dx / len;
        double ny = dy / len;

        vx = nx * speed;
        vy = ny * speed;
    }
}