package ui;

import javax.swing.*;

import model.Account;

import java.awt.*;
import java.util.*;
import java.util.List;

// Tab that displays application's function options
public class MainTab extends Tab {
    private static final int PANEL_WIDTH = 400;
    private static final int PANEL_HEIGHT = 300;

    // EFFECTS: constructs a main tab with options buttons
    public MainTab(EntertainmentShowGUI controller) {
        super(controller);

        placeButtonPanel();

        setVisible(true);
    }

    // EFFECTS: place the button panel in the middle of the console
    public void placeButtonPanel() {
        setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;

        add(createButtonPanel(), gbc);
    }

    // EFFECTS: create buttons with given name
    public JButton createButton(String name) {
        JButton button = new JButton(name);
        button.setMaximumSize(new Dimension(300, 50));      
        button.setAlignmentX(CENTER_ALIGNMENT);
        button.setFont(new Font("Arial", Font.BOLD, 17));
        return button;
    }

    // EFFECTS: create button panel with buttons line up vertically
    public JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBackground(Color.decode("#FFFFFF"));
        buttonPanel.setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));

        JButton b1 = createAddShowButton();
        JButton b2 = createRemoveShowButton();
        JButton b3 = createViewShowsButton();
        JButton b4 = createSaveButton();
        JButton b5 = createLoadButton();
        JButton b6 = createLogOutButton();

        List<JButton> buttons = new ArrayList<>();
        Collections.addAll(buttons, b1, b2, b3, b4, b5, b6);

        for (JButton b : buttons) {
            buttonPanel.add(b);
            buttonPanel.add(Box.createVerticalStrut(5));
        }

        return buttonPanel;
    }

    // EFFECTS: creates button that loads new add show tab
    public JButton createAddShowButton() {
        JButton button = createButton("Add a new show");
        button.addActionListener(e -> {
            new AddShowTab(controller);
            setVisible(false);
        });
        return button;
    }

    // EFFECTS: creates button that loads new remove show tab
    public JButton createRemoveShowButton() {
        JButton button = createButton("Remove a show");
        button.addActionListener(e -> {
            new RemoveShowTab(controller);
            setVisible(false);
        });
        return button;
    }

    // EFFECTS: creates button that loads new view shows tab
    public JButton createViewShowsButton() {
        JButton button = createButton("View your show collection");
        button.addActionListener(e -> {
            new ViewShowsTab(controller);
            setVisible(false);
        });
        return button;
    }

    // EFFECTS: creates button that save account data
    public JButton createSaveButton() {
        JButton button = createButton("Save account data");
        button.addActionListener(e -> {
            getController().getCurrentAccount().saveAccount();
        });
        return button;
    }

    // EFFECTS: creates button that load account data
    public JButton createLoadButton() {
        JButton button = createButton("Load account data");
        button.addActionListener(e -> {
            Account loaded = getController().getCurrentAccount().loadAccount();
            getController().setCurrentAccount(loaded);
        });
        return button;
    }
    
    // EFFECTS: creates button that loads new EntertainmentShowGUI 
    public JButton createLogOutButton() {
        JButton button = createButton("Log out");
        button.addActionListener(e -> {
            new EntertainmentShowGUI();
            setVisible(false);
        });
        return button;
    }
}
