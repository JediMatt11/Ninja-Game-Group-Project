import gamecharacters.ElfPlayer;
import gamecharacters.LevelBoss;
import gamecharacters.Ninja;
import gamecharacters.NinjaPlayer;
import gamecharacters.SamuraiBoss;
import gameframework.GameLevel;
import gameframework.GameThread;
import gameframework.collision.CollisionLayers;
import gameframework.display.GameDisplay;
import gameframework.gamecharacters.Player;
import gameframework.gameobjects.GameObjectFactory;
import gameobjects.NinjaGameObjectFactory;
import inputhandlers.NinjaKeyboardHandler;

import java.awt.*;

public class NinjaGameThread extends GameThread
{
    public static final int DISPLAY_WIDTH = 1920 /*1280*/;
    public static final int DISPLAY_HEIGHT = 1080 /*800*/;
    private static Player LevelBoss;

    public NinjaGameThread(GameObjectFactory gameObjectFactory)
    {
        super(gameObjectFactory);
    }

    public static void main(String[] args)
    {
        //set game resolution
        GameDisplay.setDisplayResolution(DISPLAY_WIDTH, DISPLAY_HEIGHT);
        //define all game levels
        GameLevel level1 = new GameLevel("level1", 1, "FirstLevel_BG.png",
                "", new Point(83, 655));
        GameThread.addLevel(level1);

        //create a specific game factory for the game
        NinjaGameObjectFactory ninjaGameObjectFactory =
                new NinjaGameObjectFactory();

        //create the game thread and start the engine
        NinjaGameThread ninjaGameThread = new NinjaGameThread(ninjaGameObjectFactory);
        ninjaGameThread.setGameTitle("My Ninja Game.");
        GameThread.changeKeyboardHandler(new NinjaKeyboardHandler());

        //create all playable characters for the game
        NinjaPlayer ninjaPlayer = new NinjaPlayer("ninja1", 200, 200,
                130, 130);
        GameThread.addPlayableCharacter(ninjaPlayer, false);

        //guest player in the game :-) (for the time being)
        ElfPlayer elfPlayer = new ElfPlayer("elf1", 200, 200,
                150, 150);
        GameThread.addPlayableCharacter(elfPlayer, true);

        //Test adding ElfPlayer to Character collision layer
        //Add characters to the character collision layer
        CollisionLayers.characterLayer.add(elfPlayer);

        //Have characters scan the ground layer
        elfPlayer.addCollisionScanLayer(CollisionLayers.groundLayer);



        try
        {
            ninjaGameThread.gameRun();
        } catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}   

// This is a test commit message from team Enemy AI