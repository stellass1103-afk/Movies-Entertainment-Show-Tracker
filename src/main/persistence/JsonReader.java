package persistence;

import model.Account;

// A reader that reads account from JSON data stored in file
// Citation: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
public class JsonReader {

    // EFFECTS: instantiates a reader to read JSON data from file
    public JsonReader() {

    }

    // EFFECTS: reads and returns account from file
    //          throws IOException if an error occurs while reading
    public Account read() {
        return null;
    }


    // EFFECTS: reads and returns source file as string
    public String readFile() {
        return null;
    }

    // EFFECTS: parse Account from JSON and returns it
    public Account parseAccount() {
        return null;
    }
    
    // MODIFIES: acc
    // EFFECTS: parses shows from JSON object and add them to account
    public void addShows() {

    }

    // MODIFIES: acc
    // EFFECTS: parses show from JSON object and add it to account 
    public void addShow() {

    }
}
