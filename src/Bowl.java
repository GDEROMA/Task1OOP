import java.awt.Color;
import java.awt.Graphics2D;

public class Bowl implements SceneObject {
    private static final int WIDTH = 150;
    private static final int HEIGHT = 75;
    private static final int RIM_HEIGHT = 28;
    private static final int RIM_OFFSET = 12;
    private static final int BASE_INSET = 18;

    private final int x;
    private final int y;
    private final Color color;
    private final Color foodColor;

    public Bowl(final int x, final int y, final Color color, final Color foodColor) {
        this.x = x;
        this.y = y;
        this.color = color;
        this.foodColor = foodColor;
    }

    @Override
    public void update() {

    }

    @Override
    public void draw(final Graphics2D g) {
        int[] bodyX = {x, x + WIDTH, x + WIDTH - BASE_INSET, x + BASE_INSET};
        int[] bodyY = {y + RIM_OFFSET, y + RIM_OFFSET, y + HEIGHT, y + HEIGHT};

        g.setColor(color);
        g.fillPolygon(bodyX, bodyY, bodyX.length);
        g.setColor(Color.BLACK);
        g.drawPolygon(bodyX, bodyY, bodyX.length);

        g.setColor(foodColor);
        g.fillOval(x, y, WIDTH, RIM_HEIGHT);
        g.setColor(Color.BLACK);
        g.drawOval(x, y, WIDTH, RIM_HEIGHT);
    }
}
