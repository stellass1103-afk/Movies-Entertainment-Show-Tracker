package model;

public class Show {
    private String name;
    private String genre;
    private int year;
    private String country;
    private boolean watchStatus;

    // REQUIRES: year has to be a valid year
    // EFFECTS: instantiates a show with given name, given genre, year released = 0, given country and unwatched
    public Show(String name, String genre, String country) {
        this.name = name;
        this.genre = genre;
        this.year = 0;
        this.country = country;
        this.watchStatus = false;
    }

    // EFFECTS: returns the show;s name
    public String getName() {
        return this.name;
    }

    // EFFECTS: returns the show's genre  
    public String getGenre() {
        return this.genre;
    }

    // EFFECTS: returns the show's year released
    public int getYear() {
        return this.year;
    }

    // EFFECTS: returns the show's country of origin
    public String getCountry() {
        return this.country;
    }

    // EFFECTS: returns the show's watch status
    public boolean getWatchStatus() {
        return this.watchStatus;
    }

    // MODIFIES: this
    // EFFECTS: sets the name of the show
    public void setName(String name) {
        this.name = name;
    }

    // MODIFES: this
    // EFFECTS: sets the genre of the show
    public void setGenre(String genre) {
        this.genre = genre;
    }

    // MODIFIES: this
    // EFFECTS: sets the year of the show
    public void setYear(int year) {
        this.year = year;
    }

    // MODIFIES: this
    // EFFECTS: sets the country of origin of the show
    public void setCountry(String country) {
        this.country = country;
    }

    // MODIFIES: this
    // EFFECTS: sets the show watch status to be true
    public void markAsWatched() {
        this.watchStatus = true;
    }

    // MODIFIES: this
    // EFFECTS: sets the show watch status to be false
    public void markAsUnwatched() {
        this.watchStatus = false;
    }
}
