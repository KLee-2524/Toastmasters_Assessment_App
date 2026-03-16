package assessment_app;
import java.awt.Dimension;

import javax.swing.JButton;
import javax.swing.JPanel;

public class Button extends JButton {
    // Define fields
    private static final Dimension DEFAULT_BUTTON_SIZE = new Dimension(150, 50);
    
    // Define constructors
    public Button(String text) {
        super(text);
        this.setPreferredSize(DEFAULT_BUTTON_SIZE);
    }

    public Button(String text, AppWindow window, Panel originPanel, Panel targetPanel) {        // Panel > Panel
        super(text);                                                                            // Set the text that is displayed on the button
        this.setPreferredSize(DEFAULT_BUTTON_SIZE);                                             // Set the default button size

        this.addActionListener(ae -> switchTo(window, targetPanel));                            // When clicked, display the targetPanel
        originPanel.add(this);                                                                  // Add the button onto the originPanel
    }

    public Button(String text, AppWindow window, Panel originPanel, JPanel targetJPanel) {        // Panel > JPanel
        super(text);                                                                            // Set the text that is displayed on the button
        this.setPreferredSize(DEFAULT_BUTTON_SIZE);                                             // Set the default button size

        this.addActionListener(ae -> switchTo(window, targetJPanel));                            // When clicked, display the targetPanel
        originPanel.add(this);                                                                  // Add the button onto the originPanel
    }

    public Button(String text, AppWindow window, JPanel originJPanel, Panel targetPanel) {      // JPanel > Panel
        super(text);                                                                            // Set the text that is displayed on the button
        this.setPreferredSize(DEFAULT_BUTTON_SIZE);                                             // Set the default button size

        this.addActionListener(ae -> switchTo(window, targetPanel));                            // When clicked, display the targetPanel
        originJPanel.add(this);                                                                 // Add the button onto the originPanel
    }

    public Button(String text, AppWindow window, JPanel originJPanel, JPanel targetJPanel) {    // JPanel > JPanel TEST I THINK THIS IS ONLY METHOD I NEED BECAUSE OF INHERITANCE
        super(text);                                                                            // Set the text that is displayed on the button
        this.setPreferredSize(DEFAULT_BUTTON_SIZE);                                             // Set the default button size

        this.addActionListener(ae -> switchTo(window, targetJPanel));                           // When clicked, display the targetPanel
        originJPanel.add(this);                                                                 // Add the button onto the originPanel
    }

    // Define Methods
    private void switchTo(AppWindow window, Panel panel) { // TEST I THINK I CAN REMOVE THIS SINCE PANEL INHERITS JPANEL
        window.setContentPane(panel);
        window.revalidate();
        window.repaint();
    }

    private void switchTo(AppWindow window, JPanel jpanel) {
        window.setContentPane(jpanel);
        window.revalidate();
        window.repaint();
    }
}
