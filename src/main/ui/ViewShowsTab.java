package ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.util.*;

import javax.swing.*;
import javax.swing.table.*;

import model.Show;

public class ViewShowsTab extends Tab {
    private JTable table;
    private DefaultTableModel model;
    private JComboBox genreFilter;
    private JComboBox countryFilter;
    private JComboBox yearFilter;
    private JComboBox statusFilter;
    private List<Show> currentList;
    
    // EFFECTS: construct a view show tab with a table display show collection and filter options
    public ViewShowsTab(EntertainmentShowGUI controller) {
        super(controller);
        
        currentList = getController().getCurrentAccount().getShows();
    
        placeFilterPanel();
        placeTable();
        placeBackButton();
        
        setVisible(true);
    }
    
    // EFFECTS: place filter panel on top of the console
    public void placeFilterPanel() {
        JPanel filterPanel = new JPanel();
        
        genreFilter = createGenreFilter();
        countryFilter = createCountryFilter();
        yearFilter = createYearFilter();
        statusFilter = createStatusFilter();
        
        filterPanel.add(genreFilter);
        filterPanel.add(yearFilter);
        filterPanel.add(countryFilter);
        filterPanel.add(statusFilter);
        filterPanel.add(createApplyButton());
        
        add(filterPanel, BorderLayout.NORTH);
    }
    
    // EFFECTS: display table for show collection
    public void placeTable() {
        String[] columns = {"Title", "Genre", "Year", "Country", "Status", "Rating"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setRowSorter(new TableRowSorter<>(model));
        
        displayShows(currentList);
        
        add(new JScrollPane(table), BorderLayout.CENTER);
    }
    
    // EFFECTS: create apply filter button to sort show collection
    public JButton createApplyButton() {
        JButton button = new JButton("Apply");
        button.addActionListener(e -> {
            displayShows(filterShow());
        });
        
        return button;
    }

    // EFFECTS: place back button that goes back to main tab
    public void placeBackButton() {
        JButton button = new JButton("Back");
        button.setFont(new Font("Arial", Font.BOLD, 20));
        button.addActionListener(e -> {
            new MainTab(controller);
            setVisible(false);
        });

        add(button, BorderLayout.SOUTH);
    }
    
    // EFFECTS: returns a list of shows filtered by selected options
    public List<Show> filterShow() {
        String selectedGenre = genreFilter.getSelectedItem().toString();
        String selectedYear = yearFilter.getSelectedItem().toString();
        String selectedCountry = countryFilter.getSelectedItem().toString();
        String selectedStatus = statusFilter.getSelectedItem().toString();
        
        List<Show> filteredShow = new ArrayList<>();
        
        for (Show s : currentList) {
            boolean matchedGenre = selectedGenre.equals("All") || selectedGenre.equals(s.getGenre());
            boolean matchedCountry = selectedCountry.equals("All") || selectedCountry.equals(s.getCountry());
            boolean matchedYear = selectedYear.equals("All") || selectedYear.equals(String.valueOf(s.getYear()));
            boolean matchedStatus = selectedStatus.equals("All") || selectedStatus.equals(s.getWatchStatus());
            
            if (matchedGenre && matchedCountry && matchedYear && matchedStatus) {
                filteredShow.add(s);
            }
        }
        
        return filteredShow;
    }
    
    // EFFECTS: display shows in show collection on table
    public void displayShows(List<Show> shows) {
        model.setRowCount(0);
        
        for (Show show : shows) {
            model.addRow(new Object[]{
                    show.getName(),
                    show.getGenre(),
                    show.getYear(),
                    show.getCountry(),
                    show.getWatchStatus(),
                    show.getRating()
            });
        }
    }
    
    // EFFECTS: create genre filter box
    public JComboBox createGenreFilter() {
        List<String> genres = new ArrayList<>();
        genres.add("All");
        
        for (Show s : currentList) {
            if (!genres.contains(s.getGenre())) {
                genres.add(s.getGenre());
            }
        }
        
        JComboBox filter = new JComboBox<>(genres.toArray());
        filter.setPreferredSize(new Dimension(100, 20));
        
        return filter;
    }
    
    // EFFECTS: create country filter box
    public JComboBox createCountryFilter() {
        List<String> countries = new ArrayList<>();
        countries.add("All");
        
        for (Show s : currentList) {
            if (!countries.contains(s.getCountry())) {
                countries.add(s.getCountry());
            }
        }
        
        JComboBox filter = new JComboBox<>(countries.toArray());
        filter.setPreferredSize(new Dimension(100, 20));
        
        return filter;
    }
    
    // EFFECTS: create year filter box
    public JComboBox createYearFilter() {
        List<String> years = new ArrayList<>();
        years.add("All");
        
        for (Show s : currentList) {
            if (!years.contains(String.valueOf(s.getYear()))) {
                years.add(String.valueOf(s.getYear()));
            }
        }
        
        JComboBox filter = new JComboBox<>(years.toArray());
        filter.setPreferredSize(new Dimension(100, 20));
        
        return filter;
    }
    
    // EFFECTS: create status filter box
    public JComboBox createStatusFilter() {
        String[] status = {"All", "Watched", "Unwatched"};
        JComboBox filter = new JComboBox<>(status);
        filter.setPreferredSize(new Dimension(100, 20));
        
        return filter;
    }
    
}
