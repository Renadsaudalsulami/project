// STRATEGY: fast computer, it follows the ball very well
public class HardComputerStrategy implements PaddleStrategy {

    private final int SPEED = 10;

    public void movePaddle(Paddle paddle, Ball ball) {
        if (ball.y < paddle.y) {
            paddle.setYDirection(-SPEED);                   // ball is above: go up
        } else if (ball.y > paddle.y + paddle.height) {
            paddle.setYDirection(SPEED);                    // ball is below: go down
        } else {
            paddle.setYDirection(0);                        // ball is in front: stop
        }
    }
}
