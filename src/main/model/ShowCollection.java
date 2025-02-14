package model;

import java.util.ArrayList;
import java.util.List;

// A class represents a collection of shows
public class ShowCollection {
    private String id;
    private List<Show> shows;

    // EFFECTS: instantiates a show collection with no shows
    //          and given user id
    public ShowCollection(String id) {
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
    public void addAShow(String id, Show show) {
        if (getId() == id && !shows.contains(show)) {
            shows.add(show);
        }
    }

    // REQUIRES: shows.size() > 0
    // MODIFIES: this
    // EFFECTS: removes a given show from user's show collection
    //          if the show is in the collection
    public void removeAShow(String id, Show show) {
        if (getId() == id && shows.contains(show)) {
            shows.remove(show);
        }
    }

    // EFFECTS: returns a list of shows that match category
    public List<Show> filterShowByGenre(String genre) {
        List<Show> filtered = new ArrayList<>();
        
        for (Show s : shows) {
            if (s.getGenre() == genre) {
                filtered.add(s);
            }
        }

        return filtered;
    }

    public List<Show> filterShowByCountry(String country) {
        List<Show> filtered = new ArrayList<>();
        
        for (Show s : shows) {
            if (s.getCountry() == country) {
                filtered.add(s);
            }
        }

        return filtered;
    }

    // EFFECTS: returns a list of shows that match category
    public List<Show> filterShowByYear(int year) {
        List<Show> filtered = new ArrayList<>();
        
        for (Show s : shows) {
            if (s.getYear() == year) {
                filtered.add(s);
            }
        }

        return filtered;
    }

    // EFFECTS: returns a list of shows that match category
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

