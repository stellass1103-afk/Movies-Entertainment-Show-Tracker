package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Test;

import exceptions.EmptyCollectionException;
import persistence.Writable;

// A class represents an user account with user id and list of shows
public class Account implements Writable {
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

    // EFFECTS: return the size of shows list in the account
    public int numShows() {
        return this.shows.size();
    }

    // MODIFIES: this
    // EFFECTS: adds a given show to user's show collection
    //          if the show is not in the collection
    public void addAShow(Show show) {
        if (!shows.contains(show)) {
            shows.add(show);
        }
    }

    // EFFECTS: returns a list of shows that match the given genre
    public List<Show> filterShowByGenre(String genre) throws EmptyCollectionException{
        List<Show> filtered = new ArrayList<>();

        if (shows.size() <= 0) {
            throw new EmptyCollectionException();
        }

        for (Show s : shows) {
            if (s.getGenre().equals(genre)) {
                filtered.add(s);
            }
        }

        return filtered;
    }

    // EFFECTS: returns a list of shows that match the given country
    public List<Show> filterShowByCountry(String country) throws EmptyCollectionException {
        List<Show> filtered = new ArrayList<>();

        if (shows.size() <= 0) {
            throw new EmptyCollectionException();
        }

        for (Show s : shows) {
            if (s.getCountry().equals(country)) {
                filtered.add(s);
            }
        }

        return filtered;
    }

    // EFFECTS: returns a list of shows that match the given year
    public List<Show> filterShowByYear(int year) throws EmptyCollectionException {
        List<Show> filtered = new ArrayList<>();

        if (shows.size() <= 0) {
            throw new EmptyCollectionException();
        }

        for (Show s : shows) {
            if (s.getYear() == year) {
                filtered.add(s);
            }
        }

        return filtered;
    }

    // EFFECTS: returns a list of shows that match the given watchStatus
    public List<Show> filterShowByWatchStatus(boolean watchStatus) throws EmptyCollectionException {
        List<Show> filtered = new ArrayList<>();

        if (shows.size() <= 0) {
            throw new EmptyCollectionException();
        }
        
        for (Show s : shows) {
            if (s.getWatchStatus() == watchStatus) {
                filtered.add(s);
            }
        }

        return filtered;
    }

    // EFFECTS: converts Account object to JSON object
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("id", id);
        json.put("shows", shows);
        return json;
    }

    // EFFECTS: converts shows to JSONArray and returns it
    private JSONArray showsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Show s : shows) {
            jsonArray.put(s.toJson());
        }

        return jsonArray;
    }
}

