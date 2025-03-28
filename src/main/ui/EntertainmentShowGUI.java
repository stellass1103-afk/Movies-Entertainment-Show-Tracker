package ui;

import javax.swing.*;

import org.w3c.dom.events.MouseEvent;

import exceptions.LogException;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import model.Account;
import model.Event;
import model.EventLog;

// Entertainment show application console with log in menu
public class EntertainmentShowGUI extends JFrame {
    private static final String GREETINGS = "Please enter your user ID:";
    
    private static final int WIDTH = 800;
    private static final int HEIGHT = 500;
    
    private static int CENTRE = SwingConstants.CENTER;
    private static int BOTTOM = SwingConstants.BOTTOM;
    
    private Account currentAccount;
    
    // MODIFIES: this
    // EFFECTS: creates EntertainmentShowGUI with logo and text field for user id
    //          creates a new account using the given user id
    public EntertainmentShowGUI() {
        super();
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        
        setBackgroundColour();
        placeLogIn();
        closeApplication();
        
        setVisible(true);
    }
    
    // EFFECTS: set up background colour
    public void setBackgroundColour() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.decode("#FFEDF7"));
        setContentPane(panel);
    }
    
    // EFFECTS: place logo, greetings text, text field and button on the console
    private void placeLogIn() {
        setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setPreferredSize(new Dimension(300, 300));
        panel.setBackground(Color.decode("#FFEDF7"));
        panel.add(new JLabel(new ImageIcon("./data/logo.png")));
        panel.add(createGreetingLabel());
        panel.add(createLogInPanel());
        
        add(panel, gbc);
    }
    
    // EFFECTS: create greeting text
    public JLabel createGreetingLabel() {
        JLabel greeting = new JLabel(GREETINGS, CENTRE);
        greeting.setFont(new Font("Arial", Font.BOLD, 15));
        greeting.setVerticalAlignment(BOTTOM);
        
        return greeting;
    }
    
    // EFFECTS: create log in panel with text field and enter button
    public JPanel createLogInPanel() {
        JTextField textField = new JTextField();
        textField.setPreferredSize(new Dimension(200, 30));
        
        JButton button = new JButton("Enter");
        button.setPreferredSize(new Dimension(80, 30));
        button.setFont(new Font("Arial", Font.BOLD, 15));
        
        button.addActionListener(e -> {
            String id = textField.getText();
            currentAccount = new Account(id);
            setVisible(false);
            new MainTab(this);
        });
        
        JPanel panel = new JPanel();
        panel.setBackground(Color.decode("#FFEDF7"));
        panel.add(textField);
        panel.add(button);
        
        return panel;
    }
    
    // EFFECTS: returns the current account of the program
    public Account getCurrentAccount() {
        return this.currentAccount;
    }
    
    // MODIFIES: this
    // EFFECTS: set the given account to be current account
    public void setCurrentAccount(Account acc) {
        this.currentAccount = acc;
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
