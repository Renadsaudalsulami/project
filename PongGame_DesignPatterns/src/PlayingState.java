import java.awt.*;
import java.awt.event.KeyEvent;

// STATE: the game is running
public class PlayingState implements GameState {

    private final int WIN_SCORE = 5;

    public void doAction(GamePanel panel) {
        panel.move();
        panel.checkCollision();
        if (panel.score.player1 == WIN_SCORE) {
            panel.setState(new GameOverState("Player 1"));
        }
        if (panel.score.player2 == WIN_SCORE) {
            panel.setState(new GameOverState("Player 2"));
        }
    }

    public void handleKey(GamePanel panel, int keyCode) {
        if (keyCode == KeyEvent.VK_P) {
            panel.setState(new PausedState());
        }
    }

    public void draw(Graphics g) {
        // no message while playing
    }
}
