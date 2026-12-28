import java.applet.Applet;
import java.awt.Graphics;

public class WelcomeApplet extends Applet {
    private String message;
    private String lifecycleState;

    @Override
    public void init() {
        message = "Welcome to Java Applets!";
        lifecycleState = "Initialized";
    }

    @Override
    public void start() {
        lifecycleState = "Running";
        repaint();
    }

    @Override
    public void stop() {
        lifecycleState = "Stopped";
        repaint();
    }

    @Override
    public void destroy() {
        lifecycleState = "Destroyed";
    }

    @Override
    public void paint(Graphics graphics) {
        graphics.drawString(message, 20, 30);
        graphics.drawString("This message is drawn by the applet.", 20, 55);
        graphics.drawString("Lifecycle state: " + lifecycleState, 20, 80);
    }
}
