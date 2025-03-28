package ui;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.*;
import model.Event;
import model.EventLog;

// Abstract tab class that has common features for all tabs
public abstract class Tab extends JFrame {
    protected static final int WIDTH = 800;
    protected static final int HEIGHT = 500;
    
    protected static int CENTRE = SwingConstants.CENTER;
    
    protected EntertainmentShowGUI controller;
    protected JDesktopPane desktop;
    
    // REQUIRES: EntertainmentShowGUI controller that holds the tab
    // EFFECTS: set up tab frame
    public Tab(EntertainmentShowGUI controller) {
        super();
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        
        setBackground();
        
        this.controller = controller;
        
        closeApplication();
    }
   
    // EFFECTS: set up background image
    public void setBackground() {
        ImageIcon backgroundIcon = new ImageIcon("./data/background.jpg");
        Image backgroundImage = backgroundIcon.getImage();
        
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        };
        
        panel.setLayout(new BorderLayout());
        
        setContentPane(panel);
    }
    
    // EFFECTS: returns tab controller
    public EntertainmentShowGUI getController() {
        return this.controller;
    }
    
    // EFFECTS: print EventLog when the window is closed
    public void closeApplication() {
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                printEventLog();
                System.exit(0);
            }
        });
    }

    // EFFECTS: prints all event in the EventLog
    private void printEventLog() {
        for (Event event : EventLog.getInstance()) {
            System.out.println(event);
        }
    }
}
