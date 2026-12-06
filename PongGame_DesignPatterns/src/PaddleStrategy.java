// STRATEGY PATTERN: every way of controlling a paddle implements this interface
public interface PaddleStrategy {
    void movePaddle(Paddle paddle, Ball ball);
}
