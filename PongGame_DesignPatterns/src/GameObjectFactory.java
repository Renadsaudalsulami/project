import java.util.Random;

// FACTORY PATTERN: the only class that creates Ball and Paddle objects
public class GameObjectFactory {

    // reads sizes from the Singleton
    private GameSettings settings = GameSettings.getInstance();
    private Random random = new Random();

    // factory method: returns a game object by its name
    public GameObject getGameObject(String type) {
        if (type == null) {
            return null;
        }
        if (type.equalsIgnoreCase("BALL")) {
            return new Ball((settings.getGameWidth() / 2) - (settings.getBallDiameter() / 2),
                    random.nextInt(settings.getGameHeight() - settings.getBallDiameter()),
                    settings.getBallDiameter(), settings.getBallDiameter());
        } else if (type.equalsIgnoreCase("LEFT_PADDLE")) {
            return new Paddle(0,
                    (settings.getGameHeight() / 2) - (settings.getPaddleHeight() / 2),
                    settings.getPaddleWidth(), settings.getPaddleHeight(), 1);
        } else if (type.equalsIgnoreCase("RIGHT_PADDLE")) {
            return new Paddle(settings.getGameWidth() - settings.getPaddleWidth(),
                    (settings.getGameHeight() / 2) - (settings.getPaddleHeight() / 2),
                    settings.getPaddleWidth(), settings.getPaddleHeight(), 2);
        }
        return null;
    }
}

