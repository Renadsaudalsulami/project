import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;

// COMPOSITE PATTERN: a group of game objects that is itself a GameObject
public class GameObjectGroup implements GameObject {

    private List<GameObject> children = new ArrayList<GameObject>();

    public void add(GameObject obj) {
        children.add(obj);
    }

    public void remove(GameObject obj) {
        children.remove(obj);
    }

    public GameObject getChild(int i) {
        return children.get(i);
    }

    // moving the group = moving every child
    @Override
    public void move() {
        for (GameObject obj : children) {
            obj.move();
        }
    }

    // drawing the group = drawing every child
    @Override
    public void draw(Graphics g) {
        for (GameObject obj : children) {
            obj.draw(g);
        }
    }
}

