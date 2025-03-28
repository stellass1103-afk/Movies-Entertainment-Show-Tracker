package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;

import model.Show;

// Check save and loaded show
// Citation: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
public class JsonTest {
    protected void checkShow(String name, String genre, int year, String country, 
                              String watchStatus, double rating, Show show) {
        assertEquals(name, show.getName());
        assertEquals(genre, show.getGenre());
        assertEquals(year, show.getYear());
        assertEquals(country, show.getCountry());
        assertEquals(watchStatus, show.getWatchStatus());
        assertEquals(rating, show.getRating(), 0);
    }
}
