package persistence;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import model.Account;

public class JsonReaderTest {

    @Test
    void testReaderFileNotExisted() {
        JsonReader reader = new JsonReader("./data/noFile.json");
        try {
            Account acc = reader.read();
            fail("IOException was not thrown");
        } catch (IOException e) {
            // IOException caught 
        }
    }

    @Test
    void testReaderEmptyAccount() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyAccount.json");
        try {
            Account acc = reader.read();
            assertEquals("ID1", acc.getId());
            assertEquals(0, acc.numShows());
        } catch (IOException e) {
            fail("IOException should not be caught");
        }
    }

    @Test
    void testReaderGeneralAccount() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralAccount.json");
        try {
            Account acc = reader.read();
            assertEquals("ID2", acc.getId());
        } catch (IOException e) {
            fail("IOException should not be caught");
        }
    }

}
