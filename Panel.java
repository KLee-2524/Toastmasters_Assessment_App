package assessment_app;

import java.awt.Component;

import javax.swing.JLabel;
import javax.swing.JPanel;

public class Panel extends JPanel{
    
    // Define fields
    private JLabel title;

    // Constructors
    public Panel() {
        this.title = new JLabel("DEFAULT TITLE");
        this.add(title);
    }

    //public Panel(String title) {
    //    this.title = new JLabel(title);     // Create a custom JLable from specified text
    //    this.add(this.title);               // Add the custom JLabel to the panel
    //}

    public Panel(String title) {
        this.title = new JLabel(title);                         // Create a custom JLable from specified text
        //this.title.setFont(new Font("Arial", Font.BOLD, 32));   // 
        this.title.setAlignmentX(Component.CENTER_ALIGNMENT);   // Center align the title
        this.add(this.title);                                   // Add the custom JLabel to the panel
    }

    // Methods
    //Placeholder
}
