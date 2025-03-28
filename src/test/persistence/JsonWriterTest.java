package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;

import exceptions.NegativeRatingException;
import exceptions.OverLimitRatingException;
import exceptions.RateUnwatchedShowException;
import exceptions.RatingException;
import model.Account;
import model.Show;

// Unit tests for JsonWriter class
// Citation: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
public class JsonWriterTest extends JsonTest{
    
    @Test
    public void testWriterInvalidFile() {
        try {
            Account acc = new Account("testID");
            File file = new File("./data/my\0illegal:fileName.json");
            JsonWriter writer = new JsonWriter(file);
            writer.open();
            fail("IOException was not thrown");
        } catch (IOException e) {
            // IOException caught
        }
    }

    @Test
    public void testWriterEmptyAccount() {
        try {
            Account acc = new Account("ID1");
            File file = new File("./data/testWriterEmptyAccount.json");
            JsonWriter writer = new JsonWriter(file);
            writer.open();
            writer.write(acc);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyAccount.json");
            acc = reader.read();
            assertEquals("ID1", acc.getId());
            assertEquals(0, acc.numShows());
        } catch (IOException e) {
            fail("IOException caught");
        } catch (RatingException e) {
            fail("RatingException should not be caught");
        }
    }

    @Test
    public void testWriterGeneralAccount() {
        try {
            Account acc = new Account("ID2");
            Show s1 = new Show("The Conjuring", "Horror", 2013, "United States");
            Show s2 = new Show("The First Frost", "Romance", 2025, "China");
            s2.markAsWatched();
            try {
                s2.rate(10);
            } catch (RateUnwatchedShowException | NegativeRatingException | OverLimitRatingException e) {
                fail("No exceptions should be caught");
            }
            acc.addAShow(s1);
            acc.addAShow(s2);
            File file = new File("./data/testWriterGeneralAccount.json");
            JsonWriter writer = new JsonWriter(file);
            writer.open();
            writer.write(acc);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralAccount.json");
            acc = reader.read();
            assertEquals("ID2", acc.getId());
            List<Show> shows = acc.getShows(); 
            assertEquals(2, shows.size());
            checkShow("The Conjuring", "Horror", 2013, "United States", "Unwatched", 0, shows.get(0));
            checkShow("The First Frost", "Romance", 2025, "China", "Watched", 10, shows.get(1));    
        } catch (IOException e) {
            fail("IOException caught");
        } catch (RatingException e) {
            fail("RatingException should not be caught");
        }
    }
}
