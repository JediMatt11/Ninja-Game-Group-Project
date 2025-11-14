package gameobjects;

import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.GameObjects;
import gameframework.gameobjects.InanimateObject;
import gameframework.inputhandlers.MouseHandler;

import java.awt.*;
import java.util.Random;

import static java.lang.Math.sqrt;

public class NinjaPlayerKunai extends ThrownWeapon {
    Point targetPositon;
    Point startPosition;
    private int speed = 8;
    private long lastRecordedTime = 0;
    private long delay = 2000;
    private double vx;
    private double vy;
    private Animation disappear;
    private Animation staticView;
    private Random rand = new Random();
    private boolean thrownByPlayer;

    public NinjaPlayerKunai(String name, int x, int y, int z, int scaleWidth, int scaleHeight,
                            boolean thrownByPlayer, GameObject owner, Point startPosition) {
        super(name, x, y, z, scaleWidth, scaleHeight, thrownByPlayer, owner);
        setType(NinjaGameObjectType.NINJA_PLAYER_KUNAI);
        this.startPosition = startPosition;
        this.thrownByPlayer = thrownByPlayer;
        this.targetPositon = new Point(MouseHandler.targetX, MouseHandler.targetY);
        requiresUpdating = true;
        initVelocityVectors();
    }


    @Override
    public boolean handleObjectCollision(GameObject object) {
        return false;
    }

    public void initializeAnimations(){
//        Spritesheet emptySpritesheet = new Spritesheet("kunai.png",
//                1, 1, 1, false);
//        Animation empty = new Animation(emptySpritesheet, scaleWidth, scaleHeight); // ISSUE IS HOW IMAGE IS HANDLED WITHIN SPRITESHEET
//        empty.setSpeed(0);
//        disappear = empty;
//
//        Spritesheet staticSpritesheet = new Spritesheet("kunai.png",
//                1, 1, 1, false);
//        Animation staticImage = new Animation(staticSpritesheet, scaleWidth, scaleHeight);
//        empty.setSpeed(0);
//        staticView = staticImage;
//        curAnimation = staticImage;
    };

    @Override
    public boolean isUnmovable() {
        return false;
    }

    @Override
    public void update(GameObjects objects)
    {
        super.update(objects);

        setPosition((int)(getX() + vx), (int)(getY() + vy));
    }

    private void initVelocityVectors() {
        // Calculate the direction vector by getting the length to the target in X and length to the target in Y
        double dx = targetPositon.x - startPosition.x;
        double dy = targetPositon.y - startPosition.y;

        // Use the pythagorean theorem to determine the length of the hypotenuse (the distance between the start and the end point)
        double len = (sqrt(dx*dx + dy*dy));

        // Normalize each point... Converts the vector into a unit that has a length of exactly one
        double nx = dx / len;
        double ny = dy / len;

        // Multiply a speed and get a projectile that moves in a constant way
        vx = nx * speed;
        vy = ny * speed;
    };
}
