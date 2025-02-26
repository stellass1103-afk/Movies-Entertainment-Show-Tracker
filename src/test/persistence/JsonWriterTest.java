package persistence;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import java.io.IOException;
import java.util.List;

import org.json.JSONWriter;
import org.junit.Test;

import model.Account;
import model.Show;

public class JsonWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() {
        try {
            Account acc = new Account("testID");
            JSONWriter writer = new JSONWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was not thrown");
        } catch (IOException e) {
            // IOException caught
        }
    }

    @Test 
    void testWriterEmptyAccount() {
        try {
            Account acc = new Account("ID1");
            JSONWriter writer = new JSONWriter("./data/testWriterEmptyAccount.json");
            writer.open();
            writer.write(acc);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyAccount.json");
            acc = reader.read();
            assertEquals("ID1", acc.getId());
            assertEquals(0, acc.numShows());
        } catch (IOException e) {
            fail("IOException should not be caught");
        }
    }

    @Test
    void testWriterGeneralAccount() {
        try {
            Account acc = new Account("ID2");
            JSONWriter writer = new JSONWriter("./data/testWriterGeneralAccount.json");
            writer.open();
            writer.write(acc);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralAccount.json");
            acc = reader.read();
            assertEquals("ID2", acc.getId());
            List<Show> shows = acc.getShows();
            assertEquals(2, shows.size());
            checkShow("The Conjuring", "Horror", 2013, "United States", shows.get(0));
            checkShow("The First Frost", "Romance", 2025, "China", shows.get(1));

        } catch (IOException e) {
            fail("IOException should not be caught");
        }
    }
}
