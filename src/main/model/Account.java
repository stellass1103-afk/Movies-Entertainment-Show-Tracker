package model;

import java.util.ArrayList;
import java.util.List;

// A class represents an user account with user id and list of shows
public class Account {
    private String id;
    private List<Show> shows;

    // EFFECTS: instantiates a show collection with no shows
    //          and given user id
    public Account(String id) {
        this.id = id;
        shows = new ArrayList<>();
    }

    // EFFECTS: returns the user id of the show collection
    public String getId() {
        return this.id;
    }

    // EFFECTS: returns the list of shows in show collection
    public List<Show> getShows() {
        return this.shows;
    }

    // MODIFIES: this
    // EFFECTS: adds a given show to user's show collection
    //          if the show is not in the collection
    public void addAShow(Show show) {
        if (!shows.contains(show)) {
            shows.add(show);
        }
    }

    // REQUIRES: shows.size() > 0 
    // EFFECTS: returns a list of shows that match the given genre
    public List<Show> filterShowByGenre(String genre) {
        List<Show> filtered = new ArrayList<>();
        
        for (Show s : shows) {
            if (s.getGenre().equals(genre)) {
                filtered.add(s);
            }
        }

        return filtered;
    }

    // REQUIRES: shows.size() > 0 
    // EFFECTS: returns a list of shows that match the given country
    public List<Show> filterShowByCountry(String country) {
        List<Show> filtered = new ArrayList<>();
        
        for (Show s : shows) {
            if (s.getCountry().equals(country)) {
                filtered.add(s);
            }
        }

        return filtered;
    }

    // REQUIRES: shows.size() > 0
    // EFFECTS: returns a list of shows that match the given year
    public List<Show> filterShowByYear(int year) {
        List<Show> filtered = new ArrayList<>();
        
        for (Show s : shows) {
            if (s.getYear() == year) {
                filtered.add(s);
            }
        }

        return filtered;
    }

    // REQUIRES: shows.size() > 0
    // EFFECTS: returns a list of shows that match the given watchStatus
    public List<Show> filterShowByWatchStatus(boolean watchStatus) {
        List<Show> filtered = new ArrayList<>();
        
        for (Show s : shows) {
            if (s.getWatchStatus() == watchStatus) {
                filtered.add(s);
            }
        }

        return filtered;
    }
}

