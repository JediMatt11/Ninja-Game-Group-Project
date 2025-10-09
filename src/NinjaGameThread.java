import gamecharacters.NinjaPlayer;
import gameframework.GameLevel;
import gameframework.GameThread;
import gameframework.display.GameDisplay;
import gameframework.gameobjects.GameObjectFactory;
import gameobjects.NinjaGameObjectFactory;

import java.awt.*;
import java.awt.image.BufferedImage;

public class NinjaGameThread extends GameThread {
    public static final int DISPLAY_WIDTH = 1920 /*1280*/;
    public static final int DISPLAY_HEIGHT = 1080 /*800*/;

    public NinjaGameThread(GameObjectFactory gameObjectFactory) {
        super(gameObjectFactory);

    }

    public static void main(String[] args) {
        //set game resolution
        GameDisplay.setDisplayResolution(DISPLAY_WIDTH, DISPLAY_HEIGHT);
        //define all game levels
        GameLevel level1 = new GameLevel("level1", 1, "FirstLevel_BG.png",
                "", new Point(83, 676));
        GameThread.addLevel(level1);

        //create a specific game factory for the game
        NinjaGameObjectFactory ninjaGameObjectFactory =
                new NinjaGameObjectFactory();

        //create the game thread and start the engine
        NinjaGameThread ninjaGameThread = new NinjaGameThread(ninjaGameObjectFactory);
        ninjaGameThread.setGameTitle("My Ninja Game.");

        //create all playable characters for the game
        NinjaPlayer ninjaPlayer = new NinjaPlayer("elf1", 200, 200, 1,
                300, 300, 200, 3);
        //BufferedImage image = resourceManager.loadImageResource("elf_idle.png");
        ninjaGameThread.addPlayableCharacter(ninjaPlayer, true);

        try
        {
            ninjaGameThread.gameRun();
        } catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
