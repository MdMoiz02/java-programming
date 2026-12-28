import java.applet.Applet;
import java.awt.Button;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Panel;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.ArrayList;
import java.util.List;

public class DrawingBoardApplet extends Applet
        implements MouseListener, MouseMotionListener, ActionListener {
    private final List<List<Point>> strokes = new ArrayList<List<Point>>();
    private List<Point> currentStroke;

    @Override
    public void init() {
        setBackground(Color.WHITE);
        addMouseListener(this);
        addMouseMotionListener(this);

        Button clearButton = new Button("Clear");
        clearButton.addActionListener(this);
        Panel controls = new Panel();
        controls.add(clearButton);
        add(controls);
    }

    @Override
    public void paint(Graphics graphics) {
        graphics.setColor(Color.BLUE);
        for (List<Point> stroke : strokes) {
            for (int index = 1; index < stroke.size(); index++) {
                Point previous = stroke.get(index - 1);
                Point current = stroke.get(index);
                graphics.drawLine(previous.x, previous.y, current.x, current.y);
            }
        }
    }

    @Override
    public void mousePressed(MouseEvent event) {
        currentStroke = new ArrayList<Point>();
        currentStroke.add(event.getPoint());
        strokes.add(currentStroke);
        repaint();
    }

    @Override
    public void mouseDragged(MouseEvent event) {
        if (currentStroke != null) {
            currentStroke.add(event.getPoint());
        }
        repaint();
    }

    @Override
    public void mouseReleased(MouseEvent event) {
        currentStroke = null;
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        strokes.clear();
        currentStroke = null;
        repaint();
    }

    @Override
    public void mouseClicked(MouseEvent event) {}

    @Override
    public void mouseEntered(MouseEvent event) {}

    @Override
    public void mouseExited(MouseEvent event) {}

    @Override
    public void mouseMoved(MouseEvent event) {}
}
