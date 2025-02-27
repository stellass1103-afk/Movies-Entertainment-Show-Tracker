package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.JSONArray;
import org.json.JSONObject;

import exceptions.NegativeRatingException;
import exceptions.OverLimitRatingException;
import exceptions.RateUnwatchedShowException;
import exceptions.RatingException;
import model.Account;
import model.Show;

// A reader that reads account from JSON data stored in file
// Citation: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
public class JsonReader {
    private String source;

    // EFFECTS: instantiates a reader to read JSON data from file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads and returns account from file
    //          throws IOException if an error occurs while reading
    public Account read() throws IOException, RatingException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseAccount(jsonObject);
    }


    // EFFECTS: reads and returns source file as string
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parse Account from JSON and returns it
    private Account parseAccount(JSONObject jsonObject) throws RatingException {
        String id = jsonObject.getString("id");
        Account acc = new Account(id);
        addShows(acc, jsonObject);
        return acc;
    }
    
    // MODIFIES: acc
    // EFFECTS: parses shows from JSON object and add them to account
    private void addShows(Account acc, JSONObject jsonObject) throws RatingException {
        JSONArray jsonArray = jsonObject.getJSONArray("shows");
        for (Object json : jsonArray) {
            JSONObject nextShow = (JSONObject) json;
            addShow(acc, nextShow);
        }
    }

    // MODIFIES: acc
    // EFFECTS: parses show from JSON object and add it to account 
    private void addShow(Account acc, JSONObject jsonObject) throws RatingException {
        String name = jsonObject.getString("name");
        String genre = jsonObject.getString("genre");
        int year = jsonObject.getInt("year");
        String country = jsonObject.getString("country");
        Show show = new Show(name, genre, year, country);

        boolean watchStatus = jsonObject.getBoolean("watchStatus");
        if (watchStatus == true) {
            show.markAsWatched();
            double rating = jsonObject.getDouble("rating");
            show.rate(rating);
        }
        acc.addAShow(show);
    }
}
