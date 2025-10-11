package inputhandlers;

import gameframework.gamecharacters.Player;
import gameframework.inputhandlers.KeyboardHandler;

import java.awt.event.KeyEvent;

public class NinjaKeyboardHandler extends KeyboardHandler
{
    @Override
    public void keyPressed(KeyEvent ke)
    {
        int keyCode = ke.getKeyCode();
        Player player = Player.getActivePlayer();
        int keyHeldId = -1;

        switch (keyCode)
        {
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
            case KeyEvent.VK_F2:
                keyPressedActionHandler(HANDLER_DISPLAY_FRAMERATE, ke, keyHeldId);
                break;
            default:
        }
    }

    @Override
    public void keyReleased(KeyEvent e)
    {
        int keyCode = e.getKeyCode();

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
        }
    }

}
