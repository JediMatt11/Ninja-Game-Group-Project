package inputhandlers;

import gameframework.inputhandlers.KeyboardHandler;
import java.awt.event.KeyEvent;

public class NinjaKeyboardHandler extends KeyboardHandler
{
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
                break;
            case KeyEvent.VK_A:
                keyPressedActionHandler(HANDLER_MOVE_LEFT, ke, keyHeldId);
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
                break;
            case KeyEvent.VK_A:
                keyReleasedActionHandler(HANDLER_MOVE_LEFT);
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
            default:
                super.keyReleased(ke);
        }
    }

}
