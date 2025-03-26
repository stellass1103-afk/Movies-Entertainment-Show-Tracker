package model;

import org.json.JSONObject;

import exceptions.NegativeRatingException;
import exceptions.OverLimitRatingException;
import exceptions.RateUnwatchedShowException;
import persistence.Writable;

// A class representing a show with name, genre, year realeased, 
// country of origin, watch status and rating
// Citation: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
public class Show implements Writable {
    private String name;
    private String genre;
    private int year;
    private String country;
    private String watchStatus;
    private double rating;
    
    // REQUIRES: year has to be a valid year
    // EFFECTS: instantiates a show with given name, genre, 
    //          year released, country, unwatched
    //          and no ratings
    public Show(String name, String genre, int year, String country) {
        this.name = name;
        this.genre = genre;
        this.year = year;
        this.country = country;
        this.watchStatus = "Unwatched";
        this.rating = 0;
    }
    
    // EFFECTS: returns the show's name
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
    public String getWatchStatus() {
        return watchStatus;
    }
    
    // EFFECTS: returns the user rating of the show
    public double getRating() {
        return this.rating;
    }
    
    // MODIFIES: this
    // EFFECTS: sets the show watch status to be true
    public void markAsWatched() {
        this.watchStatus = "Watched";
    }
    
    // MODIFIES: this
    // EFFECTS: sets the show watch status to be false
    public void markAsUnwatched() {
        this.watchStatus = "Unwatched";
    }

    // MODIFIES: this
    // EFFECTS: rate the show that has been watched
    public void rate(double rating) throws RateUnwatchedShowException, NegativeRatingException, 
                                           OverLimitRatingException {
        if (getWatchStatus().equals("Watched")) {
            if (rating < 0) {
                throw new NegativeRatingException();
            }
            
            if (rating > 10) {
                throw new OverLimitRatingException();
            }
            
            this.rating = rating;
        }
        
        if (getWatchStatus().equals("Unwatched")) {
            throw new RateUnwatchedShowException();
        }
    }

    // EFFECTS: converts Show object to JSON object
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("genre", genre);
        json.put("year", year);
        json.put("country", country);
        json.put("watchStatus", watchStatus);
        json.put("rating", rating);
        return json;
    }
    //

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + ((genre == null) ? 0 : genre.hashCode());
        result = prime * result + year;
        result = prime * result + ((country == null) ? 0 : country.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Show other = (Show) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (genre == null) {
            if (other.genre != null)
                return false;
        } else if (!genre.equals(other.genre))
            return false;
        if (year != other.year)
            return false;
        if (country == null) {
            if (other.country != null)
                return false;
        } else if (!country.equals(other.country))
            return false;
        return true;
    }
}
