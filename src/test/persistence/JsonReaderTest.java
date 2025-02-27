package persistence;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;

import exceptions.NegativeRatingException;
import exceptions.OverLimitRatingException;
import exceptions.RateUnwatchedShowException;
import exceptions.RatingException;
import model.Account;
import model.Show;

// Citation: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
public class JsonReaderTest extends JsonTest {

    @Test
    void testReaderFileNotExisted()  {
        JsonReader reader = new JsonReader("./data/noFile.json");
        try {
            Account acc = reader.read();
            fail("IOException was not thrown");
        } catch (IOException e) {
            // IOException caught 
        } catch (RatingException e) {
            fail("RatingException should not be caught");
        }
    }

    @Test
    void testReaderEmptyAccount()  {
        JsonReader reader = new JsonReader("./data/testReaderEmptyAccount.json");
        try {
            Account acc = reader.read();
            assertEquals("ID1", acc.getId());
            assertEquals(0, acc.numShows());
        } catch (IOException e) {
            fail("IOException should not be caught");
        } catch (RatingException e) {
            fail("RatingException should not be caught");
        }
    }

    @Test
    void testReaderGeneralAccount()  {
        JsonReader reader = new JsonReader("./data/testReaderGeneralAccount.json");
        try {
            Account acc = reader.read();
            assertEquals("ID2", acc.getId());
            List<Show> shows = acc.getShows();
            assertEquals(2, shows.size());
            checkShow("The Conjuring", "Horror", 2013, "United States", false, 0, shows.get(0));
            checkShow("The First Frost", "Romance", 2025, "China", true, 10, shows.get(1));
        } catch (IOException e) {
            fail("IOException should not be caught");
        } catch (RatingException e) {
            fail("RatingException should not be caught");
        }
    }

}
