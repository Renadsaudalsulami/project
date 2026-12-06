
 import java.awt.*;

// CHANGED (Factory): Paddle now implements GameObject
public class Paddle extends Rectangle implements GameObject {

    int id;
    int yVelocity;
    int speed = 10; // Initial paddle speed

    Paddle(int x, int y, int PADDLE_WIDTH, int PADDLE_HEIGHT, int id) {

        super(x, y, PADDLE_WIDTH, PADDLE_HEIGHT);

        this.id = id;
    }

    // Strategy: how this paddle is controlled
    private PaddleStrategy strategy = new KeyboardStrategy();

    // Strategy: change the way the paddle is controlled
    public void setStrategy(PaddleStrategy strategy) {
        this.strategy = strategy;
    }

    // Strategy: let the strategy move the paddle
    public void executeStrategy(Ball ball) {
        strategy.movePaddle(this, ball);
    }

    // Sets the direction of the paddle
    public void setYDirection(int yDirection) {
        yVelocity = yDirection;
    }

    // Moves the paddle up and down
    @Override
    public void move() {
        y = y + yVelocity;
    }

    // Draws the paddles for both players
    @Override
    public void draw(Graphics g) {

        if (id == 1)
            g.setColor(Color.blue);
        else
            g.setColor(Color.red);

        g.fillRect(x, y, width, height);
    }
}

