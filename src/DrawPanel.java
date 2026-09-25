import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DrawPanel extends JPanel implements ActionListener {

    private final int PANEL_WIDTH;
    private final int PANEL_HEIGHT;
    private final int TIMER_DELAY;
    private final Timer timer;
    private final Cat cat;

    private boolean mouthOpen = false;

    public DrawPanel(final int width, final int height, final int timerDelay) {
        this.PANEL_WIDTH = width;
        this.PANEL_HEIGHT = height;
        this.TIMER_DELAY = timerDelay;
        timer = new Timer(TIMER_DELAY, this);
        timer.start();

        this.cat = new Cat(200, 200, 200, 260, Color.ORANGE);
    }

    @Override
    public void paint(final Graphics gr) {
        super.paint(gr);

        cat.drawEars(gr);
        cat.drawHead(gr);
        cat.drawEyes(gr);
        cat.drawMouth(gr, mouthOpen);
        cat.drawNose(gr);
        cat.drawWhiskers(gr);
        cat.drawBowl(gr);

        if (mouthOpen) {
            cat.drawMeow(gr);
        }
    }

    @Override
    public void actionPerformed(final ActionEvent e) {
        if (e.getSource() == timer) {
            mouthOpen = !mouthOpen;
            repaint();
        }
    }
}
