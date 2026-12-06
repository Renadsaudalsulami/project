import java.awt.Graphics;

// STATE PATTERN: every state of the game implements this interface
public interface GameState {
    void doAction(GamePanel panel);                 // runs every frame
    void handleKey(GamePanel panel, int keyCode);   // runs when a key is pressed
    void draw(Graphics g);                          // draws the message of the state
}
