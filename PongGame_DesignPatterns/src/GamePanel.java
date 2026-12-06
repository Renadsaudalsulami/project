
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.swing.*;

public class GamePanel extends JPanel implements Runnable, KeyListener {

    // Singleton: Read game settings
    GameSettings settings = GameSettings.getInstance();

    final int GAME_WIDTH = settings.getGameWidth();
    final int GAME_HEIGHT = settings.getGameHeight();
    final int BALL_DIAMETER = settings.getBallDiameter();
    final int PADDLE_WIDTH = settings.getPaddleWidth();
    final int PADDLE_HEIGHT = settings.getPaddleHeight();

    // Game objects
    Thread gameThread;
    Image image;
    Graphics graphics;

    // Factory
    GameObjectFactory factory = new GameObjectFactory();

    Paddle paddle1;
    Paddle paddle2;
    Ball ball;
    Score score;

    // Adapter: Client uses the adapter through the Target interface (GameObject)
    GameObject scoreChartAdapter;

    // Composite
    GameObjectGroup gameObjects = new GameObjectGroup();

    // State: the current state of the game
    private GameState state;

    // Strategy: how paddle2 is controlled (keyboard by default)
    PaddleStrategy player2Strategy = new KeyboardStrategy();

    // Constructor
    GamePanel() {

        // State: the game starts in the start screen
        setState(new StartState());

        newPaddles();
        newBall();

        score = new Score();

        // Initialize Adapter
        scoreChartAdapter = new ScoreChartAdapter(
            score,
            GAME_WIDTH / 2 - 130,
            GAME_HEIGHT - 160,
            260,
            150
        );

        // Add Adapter to Composite
        gameObjects.add(scoreChartAdapter);

        this.setFocusable(true);
        this.addKeyListener(this);

        this.setPreferredSize(settings.getScreenSize());

        gameThread = new Thread(this);
        gameThread.start();
    }

    // Factory: Create a new ball
    public void newBall() {

        gameObjects.remove(ball);

        ball = (Ball) factory.getGameObject("BALL");

        gameObjects.add(ball);
    }

    // Factory: Create new paddles
    public void newPaddles() {

        gameObjects.remove(paddle1);
        gameObjects.remove(paddle2);

        paddle1 = (Paddle) factory.getGameObject("LEFT_PADDLE");
        paddle2 = (Paddle) factory.getGameObject("RIGHT_PADDLE");

        gameObjects.add(paddle1);
        gameObjects.add(paddle2);

        // Strategy: the new paddle2 gets the chosen strategy
        paddle2.setStrategy(player2Strategy);
    }

    // State: change the current state
    public void setState(GameState state) {
        this.state = state;
    }

    // State: return the current state
    public GameState getState() {
        return state;
    }

    // State: start a new game from zero
    public void resetGame() {
        score.player1 = 0;
        score.player2 = 0;
        newPaddles();
        newBall();
    }

    // Handle keyboard button presses
    @Override
    public void keyPressed(KeyEvent e) {

        // State: send the key to the current state (SPACE, P, 1, 2, 3)
        state.handleKey(this, e.getKeyCode());

        // Player 1: W and S
        if (e.getKeyCode() == KeyEvent.VK_W) {
            paddle1.setYDirection(-paddle1.speed);
        }

        if (e.getKeyCode() == KeyEvent.VK_S) {
            paddle1.setYDirection(paddle1.speed);
        }

        // Player 2: UP and DOWN
        if (e.getKeyCode() == KeyEvent.VK_UP) {
            paddle2.setYDirection(-paddle2.speed);
        }

        if (e.getKeyCode() == KeyEvent.VK_DOWN) {
            paddle2.setYDirection(paddle2.speed);
        }
    }

    // Handle keyboard button releases
    @Override
    public void keyReleased(KeyEvent e) {

        // Stop Player 1
        if (e.getKeyCode() == KeyEvent.VK_W ||
            e.getKeyCode() == KeyEvent.VK_S) {

            paddle1.setYDirection(0);
        }

        // Stop Player 2
        if (e.getKeyCode() == KeyEvent.VK_UP ||
            e.getKeyCode() == KeyEvent.VK_DOWN) {

            paddle2.setYDirection(0);
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    // Draw the game
    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        image = createImage(getWidth(), getHeight());

        if (image == null) {
            return;
        }

        graphics = image.getGraphics();

        // Clear background
        graphics.setColor(Color.black);
        graphics.fillRect(0, 0, getWidth(), getHeight());

        draw(graphics);

        g.drawImage(image, 0, 0, this);

        graphics.dispose();
    }

    // Draw game objects
    public void draw(Graphics g) {

        gameObjects.draw(g);
        score.draw(g);

        // State: draw the message of the current state
        state.draw(g);
    }

    // Move game objects
    public void move() {

        // Strategy: paddle2 asks its strategy how to move
        paddle2.executeStrategy(ball);

        gameObjects.move();
    }

    // Check collisions
    public void checkCollision() {

        // Bounce ball off top and bottom edges
        if (ball.y <= 0) {
            ball.setYDirection(-ball.yVelocity);
        }

        if (ball.y >= GAME_HEIGHT - BALL_DIAMETER) {
            ball.setYDirection(-ball.yVelocity);
        }

        // Bounce ball off paddle1
        if (ball.intersects(paddle1)) {

            ball.xVelocity = Math.abs(ball.xVelocity);
            ball.xVelocity++;

            if (ball.yVelocity > 0)
                ball.yVelocity++;
            else
                ball.yVelocity--;

            ball.setXDirection(ball.xVelocity);
            ball.setYDirection(ball.yVelocity);
        }

        // Bounce ball off paddle2
        if (ball.intersects(paddle2)) {

            ball.xVelocity = Math.abs(ball.xVelocity);
            ball.xVelocity++;

            if (ball.yVelocity > 0)
                ball.yVelocity++;
            else
                ball.yVelocity--;

            ball.setXDirection(-ball.xVelocity);
            ball.setYDirection(ball.yVelocity);
        }

        // Stop paddles at window edges
        if (paddle1.y <= 0)
            paddle1.y = 0;

        if (paddle1.y >= GAME_HEIGHT - PADDLE_HEIGHT)
            paddle1.y = GAME_HEIGHT - PADDLE_HEIGHT;

        if (paddle2.y <= 0)
            paddle2.y = 0;

        if (paddle2.y >= GAME_HEIGHT - PADDLE_HEIGHT)
            paddle2.y = GAME_HEIGHT - PADDLE_HEIGHT;

        // Player 2 scores
        if (ball.x <= 0) {

            score.player2++;

            newPaddles();
            newBall();
        }

        // Player 1 scores
        if (ball.x >= GAME_WIDTH - BALL_DIAMETER) {

            score.player1++;

            newPaddles();
            newBall();
        }
    }

    // Game Loop
    @Override
    public void run() {

        long lastTime = System.nanoTime();

        double amountOfTicks = 60;
        double ns = 1000000000 / amountOfTicks;
        double delta = 0;

        while (true) {

            long now = System.nanoTime();

            delta += (now - lastTime) / ns;
            lastTime = now;

            if (delta >= 1) {

                // State: the current state decides what happens
                state.doAction(this);
                repaint();

                delta--;
            }
        }
    }
}
