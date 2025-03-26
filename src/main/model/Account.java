package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONObject;

import persistence.Writable;

// A class represents an user account with user id and list of shows
// Citation: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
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

        EventLog.getInstance().logEvent(new Event("Added: " + show.getName()));
    }

    public void removeAShow(Show show) {
        if (shows.contains(show)) {
            shows.remove(show);
        }

        EventLog.getInstance().logEvent(new Event("Removed: " + show.getName()));
    }

    // EFFECTS: converts Account object to JSON object
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("id", id);
        json.put("shows", shows);
        return json;
    }
}

