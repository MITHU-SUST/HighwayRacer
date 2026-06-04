import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class InputHandler implements KeyListener {
    private boolean leftPressed = false;
    private boolean rightPressed = false;
    private boolean upPressed = false;
    private boolean downPressed = false;
    private boolean spacePressed = false;
    private boolean enterPressed = false;
    private boolean exitPressed = false;

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_NUMPAD4) {
            leftPressed = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_NUMPAD6) {
            rightPressed = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_NUMPAD8) {
            upPressed = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_NUMPAD2) {
            downPressed = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            enterPressed = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            spacePressed = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            exitPressed = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_NUMPAD4) {
            leftPressed = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_NUMPAD6) {
            rightPressed = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_NUMPAD8) {
            upPressed = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_NUMPAD2) {
            downPressed = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            enterPressed = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            spacePressed = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            exitPressed = false;
        }
    }

    public void stopAllMovement() {
        leftPressed = false;
        rightPressed = false;
    }

    public void stopAllSpeedChanges() {
        upPressed = false;
        downPressed = false;
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    public boolean isLeftPressed() {
        return leftPressed;
    }

    public boolean isRightPressed() {
        return rightPressed;
    }

    public boolean isUpPressed() {
        return upPressed;
    }

    public boolean isDownPressed() {
        return downPressed;
    }

    public boolean isEnterPressed() {
        return enterPressed;
    }

    public boolean isExitPressed() {
        return exitPressed;
    }

    public boolean isSpacePressed() {
        return spacePressed;
    }
}
