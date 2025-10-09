import gamecharacters.ElfPlayer;
import gamecharacters.NinjaPlayer;
import gameframework.GameLevel;
import gameframework.GameThread;
import gameframework.animations.Animation;
import gameframework.animations.Spritesheet;
import gameframework.display.GameDisplay;
import gameframework.gameobjects.GameObjectFactory;
import gameobjects.NinjaGameObjectFactory;

import java.awt.*;

public class NinjaGameThread extends GameThread
{
    public static final int DISPLAY_WIDTH = 1920 /*1280*/;
    public static final int DISPLAY_HEIGHT = 1080 /*800*/;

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
                "", new Point(83, 676));
        GameThread.addLevel(level1);

        //create a specific game factory for the game
        NinjaGameObjectFactory ninjaGameObjectFactory =
                new NinjaGameObjectFactory();

        //create the game thread and start the engine
        NinjaGameThread ninjaGameThread = new NinjaGameThread(ninjaGameObjectFactory);
        ninjaGameThread.setGameTitle("My Ninja Game.");

        //create all playable characters for the game
        NinjaPlayer ninjaPlayer = new NinjaPlayer("ninja1", 200, 200,
                300, 300);
        //BufferedImage image = resourceManager.loadImageResource("elf_idle.png");
        ninjaGameThread.addPlayableCharacter(ninjaPlayer, false);

        //guest player in the game :-) (for the time being)
        ElfPlayer elfPlayer = new ElfPlayer("elf1", 200, 200,
                150, 150);
        Spritesheet spritesheet = new Spritesheet("elf_walk_right.png", 3, 2, 5);
        Animation animation = new Animation(spritesheet, 150, 150);
        animation.setSpeed(5);
        elfPlayer.setCurAnimation(animation);
        elfPlayer.setSpeed(3);
        ninjaGameThread.addPlayableCharacter(elfPlayer, true);

        try
        {
            ninjaGameThread.gameRun();
        } catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
