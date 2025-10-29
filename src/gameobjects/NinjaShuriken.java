package gameobjects;

import gameframework.gameobjects.InanimateObject;
import gameframework.gameobjects.GameObjects;

import java.awt.*;

import static java.lang.Math.sqrt;


public class NinjaShuriken extends InanimateObject {
    Point targetPositon;
    Point startPosition;
    private boolean atNinja = true;
    private boolean atTarget = false;
    private boolean hone = true;
    private int speed = 2;

    public NinjaShuriken(String name, int x, int y, int z, int scaleWidth, int scaleHeight, Point targetPositon) {
        super(name, x, y, z, scaleWidth, scaleHeight);
        this.targetPositon = targetPositon;
        this.startPosition = new Point(x, y);
    }

    @Override
    public boolean isUnmovable() {
        return false;
    }

    @Override
    public void update(GameObjects objects)
    {
        super.update(objects);

        if (atNinja){
            setPosition(getX(), getY());
            atNinja = false;
        }

        if (!atTarget){
            if (hone){
                return;
            }
            else{
                // Calculate the direction vector by getting the length to the target in X and length to the target in Y
                int dx = targetPositon.x - startPosition.x;
                int dy = targetPositon.y - startPosition.y;

                // Use the pythagorean theorem to determine the length of the hypotenuse (the distance between the start and the end point)
                int len = (int)(sqrt(dx*dx + dy*dy));

                // Normalize each point... Converts the vector into a unit that has a length of exactly one
                int nx = dx / len;
                int ny = dy / len;

                // Multiply a speed and get a projectile that moves in a constant way
                int vx = nx * speed;
                int vy = ny * speed;

                // Apply the changes to the shuriken projectile in an iterative way
//                x += vx;
//                y += vy;

            }

        }

    }
}
