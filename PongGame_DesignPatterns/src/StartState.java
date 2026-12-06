import java.awt.*;
import java.awt.event.KeyEvent;

// STATE: the start screen (the player chooses the opponent)
public class StartState implements GameState {

    public void doAction(GamePanel panel) {
        // nothing moves in the start screen
    }

    public void handleKey(GamePanel panel, int keyCode) {
        if (keyCode == KeyEvent.VK_1) {
            panel.player2Strategy = new KeyboardStrategy();
            panel.newPaddles();
            panel.setState(new PlayingState());
        }
        if (keyCode == KeyEvent.VK_2) {
            panel.player2Strategy = new EasyComputerStrategy();
            panel.newPaddles();
            panel.setState(new PlayingState());
        }
        if (keyCode == KeyEvent.VK_3) {
            panel.player2Strategy = new HardComputerStrategy();
            panel.newPaddles();
            panel.setState(new PlayingState());
        }
    }

    public void draw(Graphics g) {
        int width = GameSettings.getInstance().getGameWidth();
        g.setColor(new Color(60, 60, 60));
        g.fillRect(width / 2 - 260, 130, 520, 230);
        g.setColor(Color.white);
        g.drawRect(width / 2 - 260, 130, 520, 230);
        g.setFont(new Font("Consolas", Font.BOLD, 34));
        g.drawString("PING PONG", width / 2 - 90, 180);
        g.setFont(new Font("Consolas", Font.PLAIN, 24));
        g.drawString("Press 1 : Two Players", width / 2 - 200, 240);
        g.drawString("Press 2 : vs Computer (Easy)", width / 2 - 200, 285);
        g.drawString("Press 3 : vs Computer (Hard)", width / 2 - 200, 330);
    }
}
