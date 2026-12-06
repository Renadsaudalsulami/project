import java.awt.*;
import java.awt.event.KeyEvent;

// STATE: the game is paused (everything stops until P is pressed again)
public class PausedState implements GameState {

    public void doAction(GamePanel panel) {
        // nothing moves while paused
    }

    public void handleKey(GamePanel panel, int keyCode) {
        if (keyCode == KeyEvent.VK_P) {
            panel.setState(new PlayingState());
        }
    }

    public void draw(Graphics g) {
        int width = GameSettings.getInstance().getGameWidth();
        g.setColor(new Color(60, 60, 60));
        g.fillRect(width / 2 - 220, 190, 440, 90);
        g.setColor(Color.white);
        g.drawRect(width / 2 - 220, 190, 440, 90);
        g.setFont(new Font("Consolas", Font.BOLD, 34));
        g.drawString("PAUSED - press P", width / 2 - 165, 248);
    }
}
