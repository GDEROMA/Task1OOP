import javax.swing.JFrame;

public class MainWindow extends JFrame {
    private final DrawPanel panel;

    public MainWindow() {
        panel = new DrawPanel(Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT,
                Constants.TIMER_DELAY_MS);
        add(panel);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT);
    }
}
