package gamecharacters;

import gameframework.GameThread;
import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.gamecharacters.GameCharacter;
import gameframework.gamecharacters.Player;
import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.GameObjects;
import gameobjects.NinjaGameObjectType;

// Updated as of 12/03/2025

public class FireSpirit extends GameCharacter {

    private final int MAX_CHARACTER_VISION = 500;
    private double distanceToPlayer;
    private Player currentPlayer;

    private boolean isDead = false;

    int i = 0;

    public FireSpirit(String name,
                      int x, int y, int z,
                      int scaleWidth, int scaleHeight) {
        super(name, NinjaGameObjectType.FIRE_SPIRIT,
                x, y, scaleWidth, scaleHeight);
    }

    @Override
    public void initializeStatus() {
        speed = 5;
        setTotalHealth(100);
        setCurHealth(100);
        curAnimation = idle;
    }

    @Override
    public void initializeAnimations() {
        Spritesheet spritesheet = new Spritesheet("fire_idle.png", 1, 2, 2, false);
        idle = new Animation(spritesheet, scaleWidth, scaleHeight);
        idle.setSpeed(8);

        Spritesheet spritesheet1 = new Spritesheet("fire_right.png", 2, 1, 2,false);
        walkRight = new Animation(spritesheet1, scaleWidth, scaleHeight);
        walkRight.setSpeed(10);
        runRight = walkRight;

        Spritesheet spritesheet2 = new Spritesheet("fire_left.png", 2, 1, 2,false);
        walkLeft = new Animation(spritesheet2, scaleWidth, scaleHeight);
        walkLeft.setSpeed(10);
        runLeft = walkLeft;

        Spritesheet spritesheet3 = new Spritesheet("fire_explode.png", 2, 3, 5,false);
        dieDown = new Animation(spritesheet3, scaleWidth, scaleHeight);
    }


    @Override
    public void update(GameObjects objects) {
        if (isDead) return;

        super.update(objects);

        // Safety check to find the player if not set
        if (currentPlayer == null) {
            currentPlayer = Player.getActivePlayer();
            if (currentPlayer == null) {
                for (GameObject obj : objects) {
                    if (obj instanceof Player) {
                        currentPlayer = (Player) obj;
                        break;
                    }
                }
            }
        }

        if (currentPlayer != null && isPlayerClose()) {
            chasePlayer(objects);
        } else {
            // Patrol Logic
            setVelY(0);
            i++;
            if (i < 60) {
                setVelX(3);
                curAnimation = walkRight;
                if (objects.size() > 13 && collidesWith(objects.get(13))) {
                    i = 61;
                }
            } else if (i < 120) {
                setVelX(-3);
                curAnimation = walkLeft;
                if (objects.size() > 13 && collidesWith(objects.get(13))) {
                    i = 0;
                }
            } else {
                i = 0;
            }
        }
    }

    public void chasePlayer(GameObjects objects) {
        double diffX = currentPlayer.getX() - getX();
        double diffY = currentPlayer.getY() - getY();
        double distance = Math.sqrt(diffX * diffX + diffY * diffY);

        if (distance > 0) {
            setVelX((int) Math.round((diffX / distance) * speed));
            setVelY((int) Math.round((diffY / distance) * speed));
        }

        if (getVelX() > 0) curAnimation = runRight;
        else if (getVelX() < 0) curAnimation = runLeft;

        if (distance <= 100) {
            explode();
        }
    }

    private void explode() {
        if (isDead) return;
        curAnimation = dieDown;

        isDead = true;
        System.out.println("FireSpirit exploded!");

        setCurHealth(0);

        //setX(-10000);
        //setY(-10000);

        GameThread.data.removeObjectWhenSafe(this);
    }

    private boolean isPlayerClose() {
        distanceToPlayer = calculateDistanceToObject(currentPlayer);
        return distanceToPlayer <= MAX_CHARACTER_VISION;
    }

}