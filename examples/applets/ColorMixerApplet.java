import java.applet.Applet;
import java.awt.Button;
import java.awt.Choice;
import java.awt.Color;
import java.awt.Label;
import java.awt.Panel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ColorMixerApplet extends Applet implements ActionListener {
    private Choice colorChoice;
    private Label status;

    @Override
    public void init() {
        setLayout(new java.awt.BorderLayout(8, 8));

        Panel controls = new Panel();
        colorChoice = new Choice();
        colorChoice.add("Sky blue");
        colorChoice.add("Mint green");
        colorChoice.add("Warm yellow");

        Button applyButton = new Button("Apply color");
        applyButton.addActionListener(this);
        controls.add(colorChoice);
        controls.add(applyButton);
        add(controls, java.awt.BorderLayout.NORTH);

        status = new Label("Choose a color and apply it.");
        add(status, java.awt.BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        String selection = colorChoice.getSelectedItem();
        switch (selection) {
            case "Sky blue":
                setBackground(new Color(135, 206, 235));
                break;
            case "Mint green":
                setBackground(new Color(152, 251, 152));
                break;
            case "Warm yellow":
                setBackground(new Color(255, 239, 150));
                break;
            default:
                throw new IllegalStateException("Unexpected color: " + selection);
        }
        status.setText("Applied: " + selection);
    }
}
