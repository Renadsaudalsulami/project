import java.awt.*;
import java.awt.event.KeyEvent;

// STATE: the game is over and the winner is shown
public class GameOverState implements GameState {

    private String winner;

    public GameOverState(String winner) {
        this.winner = winner;
    }

    public void doAction(GamePanel panel) {
        // nothing moves after the game ends
    }

    public void handleKey(GamePanel panel, int keyCode) {
        if (keyCode == KeyEvent.VK_SPACE) {
            panel.resetGame();
            panel.setState(new StartState());
        }
    }

    public void draw(Graphics g) {
        int width = GameSettings.getInstance().getGameWidth();
        g.setColor(new Color(60, 60, 60));
        g.fillRect(width / 2 - 260, 160, 520, 150);
        g.setColor(Color.white);
        g.drawRect(width / 2 - 260, 160, 520, 150);
        g.setFont(new Font("Consolas", Font.BOLD, 44));
        g.drawString(winner + " Wins!", width / 2 - 175, 225);
        g.setFont(new Font("Consolas", Font.PLAIN, 24));
        g.drawString("Press SPACE to play again", width / 2 - 180, 280);
    }
}
