package model;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONObject;

import exceptions.RatingException;
import persistence.JsonReader;
import persistence.JsonWriter;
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

    // MODIFES: this
    // EFFECTS: removes the given show if show is in collecton
    //          else do nothing
    public void removeAShow(Show show) {
        if (shows.contains(show)) {
            shows.remove(show);
        }

        EventLog.getInstance().logEvent(new Event("Removed: " + show.getName()));
    }

    // EFFECTS: returns a list of show that matches the given genre, year, country and status
    public List<Show> filterShow(String genre, String year, String country, String status) {
        List<Show> filteredShow = new ArrayList<>();
        
        for (Show s : shows) {
            boolean matchedGenre = genre.equals("All") || genre.equals(s.getGenre());
            boolean matchedYear = year.equals("All") || year.equals(String.valueOf(s.getYear()));
            boolean matchedCountry = country.equals("All") || country.equals(s.getCountry());
            boolean matchedStatus = status.equals("All") || status.equals(s.getWatchStatus());
            
            if (matchedGenre && matchedCountry && matchedYear && matchedStatus) {
                filteredShow.add(s);
            }
        }

        EventLog.getInstance().logEvent(new Event("Filter applied"));

        return filteredShow;
    }

    // EFFECTS: converts Account object to JSON object
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("id", id);
        json.put("shows", shows);
        return json;
    }

    // EFFECTS: save account data to file
    public void saveAccount() {
        JsonWriter writer;

        try { 
            File file = new File("./data/" + getId() + ".json");
            writer = new JsonWriter(file);
            writer.open();
            writer.write(this);
            writer.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error occured. Unable to save account data.");
        }

        EventLog.getInstance().logEvent(new Event("Data saved"));
    }

    // EFFECTS: load account data from file
    public Account loadAccount() {
        JsonReader reader;
        Account loaded = null;
        try {
            reader = new JsonReader("./data/" + getId() + ".json");
            try {
                loaded = reader.read();
            } catch (RatingException e) {
                System.out.println("Invalid rating. Please try again.");
            } 
        } catch (IOException e) {
            System.out.println("Unable to read from file: ./data/" + getId() + ".json");
        }

        EventLog.getInstance().logEvent(new Event("Data loaded"));

        return loaded;
    }
}

