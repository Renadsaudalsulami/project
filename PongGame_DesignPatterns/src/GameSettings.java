import java.awt.Dimension;

// SINGLETON PATTERN: one shared object that holds all game sizes
public class GameSettings {

    // the single instance (created only once)
    private static GameSettings instance = null;

    private final int gameWidth;
    private final int gameHeight;
    private final int ballDiameter;
    private final int paddleWidth;
    private final int paddleHeight;

    // private constructor: no other class can call new GameSettings()
    private GameSettings() {
        gameWidth = 1000;
        gameHeight = (int) (gameWidth * 0.5555);
        ballDiameter = 20;
        paddleWidth = 25;
        paddleHeight = 100;
    }

    // global access point (lazy initialization)
    public static GameSettings getInstance() {
        if (instance == null) {
            instance = new GameSettings();
        }
        return instance;
    }

    public int getGameWidth()    { return gameWidth; }
    public int getGameHeight()   { return gameHeight; }
    public int getBallDiameter() { return ballDiameter; }
    public int getPaddleWidth()  { return paddleWidth; }
    public int getPaddleHeight() { return paddleHeight; }
    public Dimension getScreenSize() { return new Dimension(gameWidth, gameHeight); }
}


