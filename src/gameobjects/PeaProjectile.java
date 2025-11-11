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
        super(name, NinjaGameObjectType.PEA_PROJECTILE, x, y, z, width, height);
        this.velX = (int) velX;
        this.velY = (int) velY;
        initializeAnimation();
    }

    private void initializeAnimation() {
        BufferedImage peaImg = GameThread.resourceManager.loadImageResource("spritesheets/peashooter_attack/pea_projectile.png", "");
        Animation projectileAnimation = new Animation(peaImg, "pea_projectile", scaleWidth, scaleHeight);
        curAnimation = projectileAnimation;
    }

    @Override
    public void update(GameObjects objects) {
        setPosition(getX() + velX, getY() + velY);

        boolean hasCollided = false;

        for (GameObject other : objects) {
            if (other == this) continue;

            if (other instanceof Ninja) {
                if (getBounds().intersects(other.getBounds())) {
                    GameCharacter player = (GameCharacter) other;
                    int currentHealth = player.getCurHealth();
                    player.setCurHealth(currentHealth - damage);
                    GameThread.data.removeObjectWhenSafe(this);
                    return;
                }
            }

            // check collision with walls/solid objects (inanimate objects)
            if (other.isInanimate() && getBounds().intersects(other.getBounds())) {
                Rectangle myBounds = getBounds();
                Rectangle otherBounds = other.getBounds();
                
                int overlapX = Math.min(myBounds.x + myBounds.width, otherBounds.x + otherBounds.width) 
                             - Math.max(myBounds.x, otherBounds.x);
                int overlapY = Math.min(myBounds.y + myBounds.height, otherBounds.y + otherBounds.height) 
                             - Math.max(myBounds.y, otherBounds.y);

                if (overlapX < overlapY) {
                    velX = -velX; 
                    setPosition(getX() + velX * 2, getY()); 
                } else {
                    velY = -velY; 
                    setPosition(getX(), getY() + velY * 2); 
                }
                
                hasCollided = true;
                break; 
            }
        }

        // reduce bounces and check if should be removed
        if (hasCollided) {
            bouncesLeft--;
            if (bouncesLeft <= 0) {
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
        return true;
    }
}