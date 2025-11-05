package gameobjects;

import gameframework.gameobjects.GameObject;
import gameframework.gameobjects.GameObjects;
import gameframework.GameThread;
import gameframework.animations.Animation;
import gameframework.gamecharacters.GameCharacter;
import gamecharacters.Ninja;

import java.awt.image.BufferedImage;
import java.awt.Rectangle;

public class PeaProjectile extends GameObject {
    private int bouncesLeft = 4; // bounces 4 times then disappears
    private int damage = 20;

    public PeaProjectile(String name, int x, int y, int z, int width, int height, float velX, float velY) {
        super(name, NinjaGameObjectType.PROJECTILE, x, y, z, width, height);
        this.velX = (int) velX;
        this.velY = (int) velY;
        initializeAnimation();
    }

    private void initializeAnimation() {
        // Load the green pea sprite
        BufferedImage peaImg = GameThread.resourceManager.loadImageResource("spritesheets/peashooter_attack/pea_projectile.png", "");
        Animation projectileAnimation = new Animation(peaImg, "pea_projectile", scaleWidth, scaleHeight);
        curAnimation = projectileAnimation;
    }

    @Override
    public void update(GameObjects objects) {
        // move projectile using setPosition
        setPosition(getX() + velX, getY() + velY);

        boolean hasCollided = false;

        // iterate through all game objects
        for (GameObject other : objects) {
            if (other == this) continue;

            // check if hit player
            if (other instanceof Ninja) {
                if (getBounds().intersects(other.getBounds())) {
                    // damage player using GameCharacter's setCurHealth method
                    GameCharacter player = (GameCharacter) other;
                    int currentHealth = player.getCurHealth();
                    player.setCurHealth(currentHealth - damage);
                    // remove projectile on player hit - use thread-safe removal
                    GameThread.data.removeObjectWhenSafe(this);
                    return;
                }
            }

            // check collision with walls/solid objects (inanimate objects)
            if (other.isInanimate() && getBounds().intersects(other.getBounds())) {
                // determine bounce direction based on overlap
                Rectangle myBounds = getBounds();
                Rectangle otherBounds = other.getBounds();
                
                int overlapX = Math.min(myBounds.x + myBounds.width, otherBounds.x + otherBounds.width) 
                             - Math.max(myBounds.x, otherBounds.x);
                int overlapY = Math.min(myBounds.y + myBounds.height, otherBounds.y + otherBounds.height) 
                             - Math.max(myBounds.y, otherBounds.y);

                // bounce off the surface with smaller overlap
                if (overlapX < overlapY) {
                    velX = -velX; // horizontal bounce
                    setPosition(getX() + velX * 2, getY()); // push out of collision
                } else {
                    velY = -velY; // vertical bounce
                    setPosition(getX(), getY() + velY * 2); // push out of collision
                }
                
                hasCollided = true;
                break; // only handle one collision per frame
            }
        }

        // reduce bounces and check if should be removed
        if (hasCollided) {
            bouncesLeft--;
            if (bouncesLeft <= 0) {
                // use thread-safe removal
                GameThread.data.removeObjectWhenSafe(this);
                return;
            }
        }

        // update animation
        if (curAnimation != null) {
            curAnimation.nextFrame();
        }
    }

    @Override
    public boolean handleObjectCollision(GameObject other) {
        // Collision handling is done in the update method
        // Return true to indicate collision was handled
        return true;
    }
}