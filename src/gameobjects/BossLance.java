package gameobjects;

import gameframework.GameThread;
import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.InanimateObject;
import gameframework.gameobjects.GameObjects;

import java.awt.*;
import java.util.Random;

import static java.lang.Math.sqrt;


public class BossLance extends InanimateObject {
    private final int TARGET_Y_BUFFER = 75;
    private final int TARGET_X_BUFFER = 100;
    private final int SPAWN_X_BUFFER = 50;
    private final int SPAWN_Y_BUFFER = 25;
    Point targetPositon;
    Point startPosition;
    private boolean atBoss = true;
    private boolean atTarget = false;
    private boolean hone = false;
    private boolean honePeriodExhausted = false;
    private int speed = 8;
    private long lastRecordedTime = 0;
    private long honeDelay = 2000;
    private long ttlStartTime = 0;
    private int ttlDelay;
    private double vx;
    private double vy;
    private Animation disappear;
    private Animation staticView;
    private Random rand = new Random();

    public BossLance(String name, int x, int y, int z, int scaleWidth, int scaleHeight, Point targetPosition, int TTL) {
        super(name, x, y, z, scaleWidth, scaleHeight);
        this.targetPositon = targetPosition;
        this.startPosition = new Point(x, y + SPAWN_Y_BUFFER); // Adds a buffer amount so that it can more accurately advance the target
        setType(NinjaGameObjectType.BossLance);
        setGravity(0);
        requiresUpdating = true;
        this.ttlDelay = TTL;
        this.ttlStartTime = System.currentTimeMillis();

        // Make buffer adjustments to the target and spawn points
//        this.targetPositon.x =- TARGET_X_BUFFER;
        this.targetPositon.y = this.targetPositon.y + TARGET_Y_BUFFER;
        initVelocityVectors();
        initializeAnimations();
    }

    public void initializeAnimations(){
        Spritesheet lanceSheet = new Spritesheet("lance.png", 1, 1,1, false);
        Animation lance = new Animation(lanceSheet, scaleWidth, scaleHeight);

        lance.setSpeed(0);
        lance.pause();
        lance.setRunTimes(1);

        staticView = lance;
        disappear = lance;
        curAnimation = lance;
    };

    @Override
    public boolean shouldIgnoreCollisionWith(GameObject other)
    {
        return other != null && other.getType() == NinjaGameObjectType.LEVEL_BOSS;
    }

    @Override
    public boolean handleObjectCollision(GameObject object) {
        return false;
    }

    @Override
    public boolean isUnmovable() {
        return false;
    }

    @Override
    public void update(GameObjects objects)
    {
        super.update(objects);

        long currentTime = System.currentTimeMillis();

        if(atBoss){
            setPosition(startPosition.x, startPosition.y);
            atBoss = false;
        }

        if(!atTarget){
            int currentX= getX();
            int currentY= getY();

            setPosition(currentX + (int) vx, currentY + (int) vy);
        }

        if(currentTime > ttlStartTime + ttlDelay){
            GameThread.data.removeObjectWhenSafe(this);
        }
    }

    private void initVelocityVectors() {
        // Calculate the direction vector by getting the length to the target in X and length to the target in Y
        int dx = targetPositon.x - startPosition.x;
        int dy = targetPositon.y - startPosition.y;


        // Use the pythagorean theorem to determine the length of the hypotenuse (the distance between the start and the end point)
        double len = (sqrt(dx*dx + dy*dy));

//        // Normalize each point... Converts the vector into a unit that has a length of exactly one
        // NORMALIZATION NOT WORKING
        double nx = dx / len;
        double ny = dy / len;

        // Multiply a speed and get a projectile that moves in a constant way
        vx = nx * speed;
        vy = ny * speed;
    };
}