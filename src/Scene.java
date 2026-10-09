import java.awt.Color;
import java.awt.Graphics2D;
import java.util.Arrays;
import java.util.List;

public class Scene {
    private final List<SceneObject> objects;

    public Scene() {
        objects = Arrays.asList(
                new Cat(200, 200, 200, 260, Color.ORANGE),
                new Bowl(475, 365, new Color(210, 80, 55), new Color(120, 72, 35))
        );
    }

    public void update() {
        for (SceneObject object : objects) {
            object.update();
        }
    }

    public void draw(final Graphics2D g) {
        for (SceneObject object : objects) {
            Graphics2D objectGraphics = (Graphics2D) g.create();
            try {
                object.draw(objectGraphics);
            } finally {
                objectGraphics.dispose();
            }
        }
    }
}
