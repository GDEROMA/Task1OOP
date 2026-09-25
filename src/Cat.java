import java.awt.*;

public class Cat {

    private int x;
    private int y;
    private int width;
    private int height;
    private Color color;

    public Cat(final int x, final int y, final int width, final int height, final Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public void drawHead(final Graphics gr) {
        Graphics2D g = (Graphics2D) gr;

        g.setColor(this.color);
        g.fillOval(this.x, this.y, this.width, (int) (0.8 * this.height));
        g.setColor(Color.BLACK);
        g.drawOval(this.x, this.y, this.width, (int) (0.8 * this.height));
    }

    public void drawEyes(final Graphics gr) {
        Graphics2D g = (Graphics2D) gr;

        g.setColor(Color.WHITE);
        g.fillOval((int) (this.x + 0.18 * this.width), (int) (this.y + 0.18 * this.height), (int) (0.13 * this.width), (int) (0.11 * this.height));
        g.fillOval((int) (this.x + 0.68 * this.width), (int) (this.y + 0.18 * this.height), (int) (0.13 * this.width), (int) (0.11 * this.height));

        g.setColor(Color.BLACK);
        g.fillOval((int) (this.x + 0.2 * this.width), (int) (this.y + 0.2 * this.height), (int) (0.1 * this.width), (int) (0.08 * this.height));
        g.fillOval((int) (this.x + 0.7 * this.width), (int) (this.y + 0.2 * this.height), (int) (0.1 * this.width), (int) (0.08 * this.height));
    }

    public void drawMouth(final Graphics gr, final boolean mouthOpen) {
        Graphics2D g = (Graphics2D) gr;
        int centerX = (int) (this.x + 0.5 * this.width);

        g.setColor(Color.BLACK);
        g.drawLine(centerX, (int) (this.y + 0.49 * this.height), centerX, (int) (this.y + 0.56 * this.height));

        if (mouthOpen) {
            int mouthX = (int) (this.x + 0.35 * this.width);
            int mouthY = (int) (this.y + 0.55 * this.height);
            int mouthWidth = (int) (0.3 * this.width);
            int mouthHeight = (int) (0.15 * this.height);

            g.setColor(Color.PINK);
            g.fillOval(mouthX, mouthY, mouthWidth, mouthHeight);
            g.setColor(Color.BLACK);
            g.drawOval(mouthX, mouthY, mouthWidth, mouthHeight);
        } else {
            int mouthY = (int) (this.y + 0.58 * this.height);
            g.drawLine(centerX, mouthY, (int) (this.x + 0.4 * this.width), (int) (this.y + 0.62 * this.height));
            g.drawLine(centerX, mouthY, (int) (this.x + 0.6 * this.width), (int) (this.y + 0.62 * this.height));
        }
    }

    public void drawNose(final Graphics gr) {
        Graphics2D g = (Graphics2D) gr;

        g.setColor(Color.PINK);
        g.fillOval((int) (this.x + 0.45 * this.width), (int) (this.y + 0.4 * this.height), (int) (0.1 * this.width), (int) (0.1 * this.height));
        g.setColor(Color.BLACK);
        g.drawOval((int) (this.x + 0.45 * this.width), (int) (this.y + 0.4 * this.height), (int) (0.1 * this.width), (int) (0.1 * this.height));
    }

    public void drawWhiskers(final Graphics gr) {
        Graphics2D g = (Graphics2D) gr;
        g.setColor(Color.BLACK);

        g.drawLine((int) (this.x + 0.45 * this.width), (int) (this.y + 0.45 * this.height), (int) (this.x - 0.15 * this.width), (int) (this.y + 0.33 * this.height));
        g.drawLine((int) (this.x + 0.45 * this.width), (int) (this.y + 0.45 * this.height), (int) (this.x - 0.15 * this.width), (int) (this.y + 0.45 * this.height));
        g.drawLine((int) (this.x + 0.45 * this.width), (int) (this.y + 0.45 * this.height), (int) (this.x - 0.15 * this.width), (int) (this.y + 0.57 * this.height));

        g.drawLine((int) (this.x + 0.55 * this.width), (int) (this.y + 0.45 * this.height), (int) (this.x + 1.15 * this.width), (int) (this.y + 0.33 * this.height));
        g.drawLine((int) (this.x + 0.55 * this.width), (int) (this.y + 0.45 * this.height), (int) (this.x + 1.15 * this.width), (int) (this.y + 0.45 * this.height));
        g.drawLine((int) (this.x + 0.55 * this.width), (int) (this.y + 0.45 * this.height), (int) (this.x + 1.15 * this.width), (int) (this.y + 0.57 * this.height));
    }

    public void drawEars(final Graphics gr) {
        Graphics2D g = (Graphics2D) gr;

        int[] leftEarX = {
                (int) (this.x + 0.08 * this.width),
                (int) (this.x + 0.20 * this.width),
                (int) (this.x + 0.38 * this.width)
        };
        int[] leftEarY = {
                (int) (this.y + 0.20 * this.height),
                (int) (this.y - 0.25 * this.height),
                (int) (this.y + 0.10 * this.height)
        };
        int[] rightEarX = {
                (int) (this.x + 0.62 * this.width),
                (int) (this.x + 0.80 * this.width),
                (int) (this.x + 0.92 * this.width)
        };
        int[] rightEarY = {
                (int) (this.y + 0.10 * this.height),
                (int) (this.y - 0.25 * this.height),
                (int) (this.y + 0.20 * this.height)
        };

        g.setColor(this.color);
        g.fillPolygon(leftEarX, leftEarY, 3);
        g.fillPolygon(rightEarX, rightEarY, 3);

        g.setColor(Color.BLACK);
        g.drawPolygon(leftEarX, leftEarY, 3);
        g.drawPolygon(rightEarX, rightEarY, 3);
    }

    public void drawBowl(final Graphics gr) {
        Graphics2D g = (Graphics2D) gr;

        g.setColor(new Color(210, 80, 55));
        g.fillPolygon(
                new int[]{475, 625, 607, 493},
                new int[]{377, 377, 440, 440},
                4
        );
        g.setColor(Color.BLACK);
        g.drawPolygon(
                new int[]{475, 625, 607, 493},
                new int[]{377, 377, 440, 440},
                4
        );

        g.setColor(new Color(120, 72, 35));
        g.fillOval(475, 365, 150, 28);
        g.setColor(Color.BLACK);
        g.drawOval(475, 365, 150, 28);
    }

    public void drawMeow(final Graphics gr) {
        Graphics2D g = (Graphics2D) gr;
        g.setColor(Color.BLACK);
        g.drawString("Meow!", 420, 190);
    }
}
