package gameobjects;
import gamecharacters.ElfPlayer;
import gameframework.GameThread;
import gameframework.gameobjects.GameObject;
public class Coin extends GameObject {

    public Coin(int x, int y, int z, int width, int height) {
        super("Coin", NinjaGameObjectType.COIN, x, y, z, width, height);
        requiresUpdating = false;   // coin doesn’t move
    }

    @Override
    public boolean isUnmovable() {
        return true; // coin never moves, so we skip platforming + physics
    }

    @Override
    public boolean handleObjectCollision(GameObject go)
    {
        int t = go.getType();

        // Only react if PLAYER or ELF_PLAYER touches it
        if (t == NinjaGameObjectType.PLAYER || t == NinjaGameObjectType.ELF_PLAYER)
        {
            // Add coin to the player
            if (go instanceof ElfPlayer) {
                ((ElfPlayer) go).addCoins(1);
            }

            // Remove the coin from the game
            // Remove the coin from the game
            GameThread.data.removeObjectWhenSafe(this);

            System.out.println("Coin collected!");

            return true; // collision handled
        }

        return false; // let engine ignore other collisions
    }
}
