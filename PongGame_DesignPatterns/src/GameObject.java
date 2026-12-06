import java.awt.Graphics;

// FACTORY PATTERN: common type (product) for Ball and Paddle
public interface GameObject {
    void move();
    void draw(Graphics g);
}

