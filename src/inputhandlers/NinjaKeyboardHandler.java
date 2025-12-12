package inputhandlers;

import gameframework.GameThread;
import gameframework.gamecharacters.Player;
import gameframework.gameobjects.GameObject;
import gameframework.inputhandlers.KeyboardHandler;
import java.awt.event.KeyEvent;

public class NinjaKeyboardHandler extends KeyboardHandler
{
    private static int direction = 0;
    @Override
    public void keyPressed(KeyEvent ke)
    {
        int keyCode = ke.getKeyCode();
        int keyHeldId = -1;

        switch (keyCode)
        {
            /* Allow character to be moved with the 'D','A','S' and 'W' in addition to
             * the arrow keys, that are the default trigger for those actions in the engine,
             * if you want to disable or change the functionality of the arrow keys, you need
             * to add entries here for them.
             */
            case KeyEvent.VK_D:
                keyPressedActionHandler(HANDLER_MOVE_RIGHT, ke, keyHeldId);
                direction = 2;
                break;
            case KeyEvent.VK_A:
                keyPressedActionHandler(HANDLER_MOVE_LEFT, ke, keyHeldId);
                direction = 1;
                break;
            case KeyEvent.VK_S:
                keyPressedActionHandler(HANDLER_MOVE_DOWN, ke, keyHeldId);
                break;
            case KeyEvent.VK_W:
                keyPressedActionHandler(HANDLER_MOVE_UP, ke, keyHeldId);
                break;
            case KeyEvent.VK_E:
                keyPressedActionHandler(HANDLER_RANGED_ATTACK_RIGHT, ke, keyHeldId);
                break;
            case KeyEvent.VK_SPACE:
                keyPressedActionHandler(HANDLER_JUMP, ke, keyHeldId);
                break;
            /*******/
            default:
                //any non overriden keys use the engine default
                super.keyPressed(ke);
        }
    }

    @Override
    public void keyReleased(KeyEvent ke)
    {
        int keyCode = ke.getKeyCode();

        switch (keyCode)
        {
            case KeyEvent.VK_D:
                keyReleasedActionHandler(HANDLER_MOVE_RIGHT);
                direction = 0;
                break;
            case KeyEvent.VK_A:
                keyReleasedActionHandler(HANDLER_MOVE_LEFT);
                direction = 0;
                break;
            case KeyEvent.VK_S:
                keyReleasedActionHandler(HANDLER_MOVE_DOWN);
                break;
            case KeyEvent.VK_W:
                keyReleasedActionHandler(HANDLER_MOVE_UP);
                break;
            case KeyEvent.VK_E:
                keyReleasedActionHandler(HANDLER_RANGED_ATTACK_RIGHT);
                break;
            case KeyEvent.VK_SPACE:
                keyReleasedActionHandler(HANDLER_JUMP);
                break;
            default:
                super.keyReleased(ke);
        }
    }

   /* @Override
    protected void keyPressedActionHandler(int action, KeyEvent ke, int keyHeldId)
    {
        //Handle corresponding input command
        Player player = Player.getActivePlayer();
        keysHeld.add(action);

        switch (action)
        {
            case HANDLER_MOVE_DOWN:
                player.moveDown(ke.isControlDown());
                player.setGravity(20);
                break;
            default:
                super.keyPressedActionHandler(action, ke, keyHeldId);
        }
    }

    @Override
    protected void keyReleasedActionHandler(int action)
    {
        Player player = Player.getActivePlayer();
        keysHeld.remove(action);

        switch (action)
        {
            case HANDLER_MOVE_DOWN:
                if (!keysHeld.contains(HANDLER_MOVE_UP)) //Make sure player isn't trying to move in the opposite direction
                    player.stopY();
                player.setGravity(0.3);
                break;
            default:
                super.keyReleasedActionHandler(action);
        }
    }*/

    @Override
    protected void keyPressedActionHandler(int action, KeyEvent ke, int keyHeldId)
    {
        //Handle corresponding input command
        Player player = Player.getActivePlayer();
        keysHeld.add(action);

        switch (action)
        {
            case HANDLER_MOVE_DOWN:
                player.moveDown(ke.isControlDown());
                player.setGravity(20);
                break;
            default:
                super.keyPressedActionHandler(action, ke, keyHeldId);
        }
    }

    @Override
    protected void keyReleasedActionHandler(int action)
    {
        Player player = Player.getActivePlayer();
        keysHeld.remove(action);

        switch (action)
        {
            case HANDLER_MOVE_DOWN:
                if (!keysHeld.contains(HANDLER_MOVE_UP)) //Make sure player isn't trying to move in the opposite direction
                    player.stopY();
                player.setGravity(0.3);
                break;
            default:
                super.keyReleasedActionHandler(action);
        }
    }

    public static int getDirection(){
        // 0 = no direction, 1 = left, 2 = right
        return direction;
    }

}
