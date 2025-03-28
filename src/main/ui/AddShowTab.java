package ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.util.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import exceptions.RatingException;
import model.Show;

// Tab that takes in new show information and add into current Account
public class AddShowTab extends Tab {
    private static final int SLIDER_MIN = 0;
    private static final int SLIDER_MAX = 20;
    private static final int LABEL_TEXT_SIZE = 20;
    private static final int BOX_HEIGHT = 30;
    private static final int BOX_WIDTH = 600;
    private static final int GAP = 5;
    
    private JTextField titleField;
    private JComboBox<String> genreBox;
    private JComboBox<Integer> yearBox;
    private JComboBox countryBox;
    private JRadioButton watched;
    private JSlider ratingSlider;
    private Show currentShow;
    
    // EFFECTS: construct an add show tab with fields to enter show information
    public AddShowTab(EntertainmentShowGUI controller) {
        super(controller);
        
        placeAddShowMenu();
        
        setVisible(true);
    }
    
    // EFFECTS: place add show categories on the console
    public void placeAddShowMenu() {
        setLayout(new GridLayout(7, 1));
        
        JPanel titlePanel = createTitlePanel();
        JPanel genrePanel = createGenrePanel();
        JPanel yearPanel = createYearPanel();
        JPanel countryPanel = createCountryPanel();
        JPanel statusPanel = createStatusPanel();
        JPanel ratingPanel = createRatingPanel();
        JPanel buttonPanel = createButtonPanel();
        
        List<JPanel> panels = new ArrayList<>();
        Collections.addAll(panels, titlePanel, genrePanel, yearPanel, countryPanel, 
                            statusPanel, ratingPanel, buttonPanel);
        
        for (JPanel p : panels) {
            add(addBorder(p));
        }
    }
    
    // EFFECTS: create and format label 
    public JLabel createLabel(String text) {
        JLabel label = new JLabel(text, CENTRE);
        label.setFont(new Font("Arial", Font.BOLD, LABEL_TEXT_SIZE));;
        return label;
    }
    
    // EFFECTS: create show title panel
    public JPanel createTitlePanel() {
        JLabel label = createLabel("Title:");
        titleField = new JTextField();
        titleField.setPreferredSize(new Dimension(BOX_WIDTH, BOX_HEIGHT));
        
        JPanel titlePanel = new JPanel(new GridBagLayout());
        titlePanel.add(label);
        titlePanel.add(Box.createHorizontalStrut(50));
        titlePanel.add(titleField);
        
        return titlePanel;
    }
    
    // EFFECTS: create show genre panel
    public JPanel createGenrePanel() {
        JLabel label = createLabel("Genre:");
        
        String[] genreList = {"---", "Action", "Adventure", "Animation", "Anime", "Comedy", "Crime",
                "Documentary", "Drama", "Family", "Fantasy", "Game Show", "Horror",
                "Musical", "Mystery", "Noir", "Reality", "Romance", "Sci-fi", "Sport", 
                "Superhero", "Thriller", "Variety show"};
        
        genreBox = new JComboBox<>(genreList);
        genreBox.setPreferredSize(new Dimension(BOX_WIDTH, BOX_HEIGHT));
        genreBox.setFont(new Font("Arial", Font.PLAIN, 15));
        
        JPanel genrePanel = new JPanel();
        genrePanel.add(label);
        genrePanel.add(Box.createHorizontalStrut(20));
        genrePanel.add(genreBox);
        
        return genrePanel;
    }
    
    // EFFECTS: create show year panel
    public JPanel createYearPanel() {
        JLabel label = createLabel("Year:");
        
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        
        Integer[] yearList = new Integer[currentYear + 1];
        for (int i = 0; i <= currentYear; i++) {
            yearList[i] = currentYear - i;
        }
        
        yearBox = new JComboBox<>(yearList);
        yearBox.setPreferredSize(new Dimension(BOX_WIDTH, BOX_HEIGHT));
        yearBox.setFont(new Font("Arial", Font.PLAIN, 15));
        
        JPanel yearPanel = new JPanel();
        yearPanel.add(label);
        yearPanel.add(Box.createHorizontalStrut(35));
        yearPanel.add(yearBox);
        
        return yearPanel;
    }
    
    // EFFECTS: create show country panel
    public JPanel createCountryPanel() {
        JLabel label = createLabel("Country:");
        
        String[] countryCodes = Locale.getISOCountries();
        List<String> countries = new ArrayList<>();
        countries.add("---");
        
        for (String code : countryCodes) {
            Locale locale = new Locale("", code);
            countries.add(locale.getDisplayCountry());
        }
        
        Collections.sort(countries);
        
        countryBox = new JComboBox<>(countries.toArray());
        countryBox.setPreferredSize(new Dimension(BOX_WIDTH, BOX_HEIGHT));
        countryBox.setFont(new Font("Arial", Font.PLAIN, 15));
        
        JPanel countryPanel = new JPanel();
        countryPanel.add(label);
        countryPanel.add(Box.createHorizontalStrut(3));
        countryPanel.add(countryBox);
        
        return countryPanel;
    }
    
    // EFFECTS: create show status panel
    public JPanel createStatusPanel() {
        JLabel label = createLabel("Status:");
        
        watched = new JRadioButton("Watched", false);
        watched.setFont(new Font("Arial", Font.PLAIN, 17));
        watched.addActionListener(e -> {
            ratingSlider.setEnabled(true);
        });
        
        JRadioButton unwatched = new JRadioButton("Unwatched", true);
        unwatched.setFont(new Font("Arial", Font.PLAIN, 17));
        unwatched.addActionListener(e -> {
            ratingSlider.setEnabled(false);
        });
        
        ButtonGroup statusButtons = new ButtonGroup();
        JPanel statusPanel = new JPanel();
        statusButtons.add(watched);
        statusButtons.add(unwatched);

        statusPanel.add(label);
        statusPanel.add(Box.createHorizontalStrut(10));
        statusPanel.add(watched);
        statusPanel.add(unwatched);
        statusPanel.add(Box.createHorizontalStrut(400));
        
        return statusPanel;
    }
    
    // EFFECTS: create show rating panel and allows user to rate only if the show is watched
    public JPanel createRatingPanel() {
        JLabel label = createLabel("Rating:");
        ratingSlider = new JSlider(SLIDER_MIN, SLIDER_MAX, 10);

        ratingSlider.setPreferredSize(new Dimension(BOX_WIDTH, 50));
        ratingSlider.setPaintLabels(true);
        ratingSlider.setPaintTicks(true);
        ratingSlider.setMajorTickSpacing(2);
        ratingSlider.setMinorTickSpacing(1);
        ratingSlider.setEnabled(false);
        
        Hashtable<Integer, JLabel> labels = new Hashtable<>();
        
        for (int i = 0; i <= 10; i++) {
            labels.put(i * 2, new JLabel(String.valueOf(i)));
        }
        
        ratingSlider.setLabelTable(labels);
        JPanel ratingPanel = new JPanel();
        ratingPanel.add(label);
        ratingPanel.add(Box.createHorizontalStrut(20));
        ratingPanel.add(ratingSlider);

        return ratingPanel;
    }

    // EFFECTS: create button panel that has add show button and back to main tab button
    public JPanel createButtonPanel() {
        JPanel panel = new JPanel();
    
        panel.add(createAddButton());
        panel.add(createBackButton());

        return panel;
    } 
    
    // EFFECTS: create add show button and add show to user's account
    public JButton createAddButton() {
        JButton button = new JButton("Add");
        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.addActionListener(e -> {
            String name = titleField.getText().toString();
            String genre = genreBox.getSelectedItem().toString();
            int year = Integer.parseInt(yearBox.getSelectedItem().toString());
            String country = countryBox.getSelectedItem().toString();
            double rating = ratingSlider.getValue() / 2.0;
            currentShow = new Show(name, genre, year, country);
            
            if (watched.isSelected()) {
                currentShow.markAsWatched();
                
                try {
                    currentShow.rate(rating);
                } catch (RatingException re) {
                    System.out.println("Invalid rating");
                }
            }
            
            getController().getCurrentAccount().addAShow(currentShow);
            
            new MainTab(controller);
            setVisible(false);
        });
        
        return button;
    }

    // EFFECTS: create back button that goes back to main tab
    public JButton createBackButton() {
        JButton button = new JButton("Back");
        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.addActionListener(e -> {
            new MainTab(controller);
            setVisible(false);
        });

        return button;
    }
    
    // EFFECTS: add border to given panel
    public JPanel addBorder(JPanel inner) {
        EmptyBorder emptyBorder = new EmptyBorder(GAP, GAP, GAP, GAP);
        
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(emptyBorder);
        panel.add(inner, BorderLayout.CENTER);
        
        return panel;
    }
}