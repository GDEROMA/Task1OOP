import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DrawPanel extends JPanel implements ActionListener {
    private final Timer timer;
    private final Scene scene;

    public DrawPanel(final int width, final int height, final int timerDelay) {
        setPreferredSize(new Dimension(width, height));
        scene = new Scene();
        timer = new Timer(timerDelay, this);
    }

    @Override
    public void addNotify() {
        super.addNotify();
        timer.start();
    }

    @Override
    public void removeNotify() {
        timer.stop();
        super.removeNotify();
    }

    @Override
    protected void paintComponent(final Graphics gr) {
        super.paintComponent(gr);
        Graphics2D g = (Graphics2D) gr.create();
        try {
            scene.draw(g);
        } finally {
            g.dispose();
        }
    }

    @Override
    public void actionPerformed(final ActionEvent e) {
        if (e.getSource() == timer) {
            scene.update();
            repaint();
        }
    }
}
