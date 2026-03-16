package assessment_app;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer;

public class AppWindow extends JFrame {
    private JPanel root;
    private Panel mainMenu;
    private JPanel mainMenuButtons;
    private JPanel preparedRoot;
    private Panel preparedMenu;
    private JPanel preparedTimer;
    private JPanel preparedButtons;
    private JPanel tableTopicRoot;
    private Panel tableTopicMenu;
    private JPanel tableTopicTimer;
    private JPanel tableTopicButtons;
    private JPanel evalRoot;
    private Panel evalMenu;
    private JPanel evalTimer;
    private JPanel evalButtons;
    
    public AppWindow() {
        setTitle("Toastmaster's Assessment Assistant");
        setSize(800,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        buildMenus();
        setContentPane(root);

        setVisible(true);
    }

    private void buildMenus() {
        
        //################################################################################
        // Define Panels
        // Root
        root = new JPanel();
        mainMenu = new Panel("MAIN MENU");
        mainMenuButtons = new JPanel();

        // prepared
        preparedRoot = new JPanel();
        preparedMenu = new Panel("PREPARED MENU");
        preparedTimer = new JPanel();
        preparedButtons = new JPanel();

        // tableTopic
        tableTopicRoot = new JPanel();
        tableTopicMenu = new Panel("TABLE TOPICS MENU");
        tableTopicTimer = new JPanel();
        tableTopicButtons = new JPanel();

        // eval
        evalRoot = new JPanel();
        evalMenu = new Panel("EVALUATOR MENU");
        evalTimer = new JPanel();
        evalButtons = new JPanel();

        //################################################################################
        // mainMenu Buttons
        Button btn_Prepared = new Button("Prepared Speech", this, mainMenuButtons, preparedRoot);
        Button btn_TableTopic = new Button("Table Topic", this, mainMenuButtons, tableTopicRoot);
        Button btn_Eval = new Button("Evaluation", this, mainMenuButtons, evalRoot);
        
        //################################################################################
        // Format the menu panels
        formatMenu(root, mainMenu, mainMenuButtons);
        formatSpeechMenu(preparedRoot, preparedMenu, preparedTimer, 8, preparedButtons);
        formatSpeechMenu(tableTopicRoot, tableTopicMenu, tableTopicTimer, 2, tableTopicButtons);
        formatSpeechMenu(evalRoot, evalMenu, evalTimer, 2, evalButtons);

        //################################################################################
        // Create Main Menu buttons for each sub menu
        createMainMenuButton(preparedButtons);
        createMainMenuButton(tableTopicButtons);
        createMainMenuButton(evalButtons);
    }

    public Button createMainMenuButton(JPanel panel) {
        Button btn_MainMenu = new Button("Main Menu", this, panel, root);
        return btn_MainMenu;
    }

    public static void formatMenu(JPanel root, JPanel menu, JPanel buttons) {           // Arrange the text and buttons 
        root.setLayout(new BoxLayout(root, BoxLayout.Y_AXIS));
        buttons.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 0));
        
        root.add(Box.createVerticalStrut(100));
        root.add(menu);
        root.add(Box.createVerticalStrut(75));
        root.add(buttons);
    }

    public static void formatSpeechMenu(JPanel root, JPanel menu, JPanel timer, int minutes, JPanel buttons) {   // Arrange the text and buttons and create a timer
        root.setLayout(new BoxLayout(root, BoxLayout.Y_AXIS));
        buttons.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 0));
        
        createSpeechTimer(timer, minutes, buttons);

        // Create sections on the screen and add the panels
        root.add(Box.createVerticalStrut(75));
        root.add(menu);
        root.add(Box.createVerticalStrut(50));
        root.add(timer);
        root.add(Box.createVerticalStrut(50));
        root.add(buttons);
    }

    /*
    public static void createSpeechTimer(JPanel timerPanel, int minutes, JPanel buttonsPanel) {
        // Create timer and start/stop buttons
        SpeechTimer speechTimer = new SpeechTimer(minutes); // The maximum number of minutes the timer should run for
        Button btn_Start = new Button("Start");
        Button btn_Stop = new Button("Stop");
        //String remainingTime = speechTimer.getRemainingFormatted();
        JLabel display = new JLabel(speechTimer.getRemainingFormatted());

        // Link the buttons to their start and stop methods on speechTimer
        btn_Start.addActionListener(ae -> speechTimer.start());
        btn_Stop.addActionListener(ae -> speechTimer.stop());

        // Add the buttons to the buttonsPanel
        buttonsPanel.add(btn_Start);
        buttonsPanel.add(btn_Stop);

        // Display remaining time on the timePanel
        timerPanel.add(display);
    } 
    */

    //################
    public static void createSpeechTimer(JPanel timerPanel, int minutes, JPanel buttonsPanel) {

        // Create the logical timer
        SpeechTimer speechTimer = new SpeechTimer(minutes);

        // UI label that shows remaining time
        JLabel display = new JLabel(speechTimer.getRemainingFormatted());
        display.setFont(display.getFont().deriveFont(32f));
        timerPanel.add(display);

        // Color card panel
        JPanel cardPanel = new JPanel();
        cardPanel.setPreferredSize(new Dimension(200, 100));
        cardPanel.setBackground(Color.GRAY);
        timerPanel.add(cardPanel);

        // Swing timer (updates UI every second)
        Timer swingTimer = new Timer(1000, e -> {
            long now = System.currentTimeMillis();
            long elapsed = now - speechTimer.getStartTimeForUI();
            speechTimer.updateElapsedFromUI(elapsed);

            display.setText(speechTimer.getRemainingFormatted());
            speechTimer.checkThresholds();

            switch (speechTimer.getThresholdStatus()) {
                case "GREEN": cardPanel.setBackground(Color.GREEN); break;
                case "YELLOW": cardPanel.setBackground(Color.YELLOW); break;
                case "RED": cardPanel.setBackground(Color.RED); break;
                default: cardPanel.setBackground(Color.GRAY);
            }
        });

        // Start button
        Button btn_Start = new Button("Start");
        btn_Start.addActionListener(ae -> {
            speechTimer.start();
            swingTimer.start();
        });

        // Stop button
        Button btn_Stop = new Button("Stop");
        btn_Stop.addActionListener(ae -> {
            swingTimer.stop();
            speechTimer.stop();
            display.setText(speechTimer.getRemainingFormatted());
        });

        // Report button
        Button btn_Report = new Button("Report");
        btn_Report.addActionListener(ae -> {
            String speakerName = JOptionPane.showInputDialog("Enter speaker name:");
            String elapsed = speechTimer.getElapsedFormatted();

            Report report = new Report(speakerName, elapsed);

            // Future: report.setFillerWordCount(...);
            // Future: report.setNotes(...);

            ReportWriter.saveReport(report);

            JOptionPane.showMessageDialog(null, "Report saved!");
        });


        // Add buttons to the panel
        buttonsPanel.add(btn_Start);
        buttonsPanel.add(btn_Stop);
        buttonsPanel.add(btn_Report);
    }
}
