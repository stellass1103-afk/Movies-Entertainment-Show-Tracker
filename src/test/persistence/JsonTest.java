package persistence;

import static org.junit.Assert.assertEquals;

import model.Show;

public class JsonTest {
    protected void checkShow(String name, String genre, int year, String country, Show show) {
        assertEquals(name, show.getName());
        assertEquals(genre, show.getGenre());
        assertEquals(year, show.getYear());
        assertEquals(country, show.getCountry());
    }

}
