package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.fail;

import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import exceptions.NegativeRatingException;
import exceptions.OverLimitRatingException;
import exceptions.RateUnwatchedShowException;

// Unit tests for Show class
public class ShowTest {
    private static final String NAME = "The Conjuring";
    private static final String GENRE = "Horror";
    private static final int YEAR = 2013;
    private static final String COUNTRY = "United States";
    private Show testShow;
    
    @BeforeEach
    void runBefore() {
        testShow = new Show(NAME, GENRE, YEAR, COUNTRY);
    }

    @Test
    void testConstructor() {
        assertEquals(NAME, testShow.getName());
        assertEquals(GENRE, testShow.getGenre());
        assertEquals(YEAR, testShow.getYear());
        assertEquals(COUNTRY, testShow.getCountry());
        assertEquals("Unwatched", testShow.getWatchStatus());
        assertEquals(0, testShow.getRating(), 0);
    }

    @Test
    void testGetters() {
        assertEquals(NAME, testShow.getName());
        assertEquals(GENRE, testShow.getGenre()); 
        assertEquals(YEAR, testShow.getYear());
        assertEquals(COUNTRY, testShow.getCountry());
    }

    @Test
    void testGetWatchStatus() {
        assertEquals("Unwatched", testShow.getWatchStatus());
        testShow.markAsWatched();
        assertEquals("Watched", testShow.getWatchStatus());
    }

    @Test
    void testEquals() {
        Show nullShow = new Show(null, null, 0, null);
        assertFalse(nullShow.equals(testShow));
        assertFalse(testShow.equals(null));
        assertFalse(testShow.equals(new Account("1")));
    }

    @Test
    void testGetRating() {
        assertEquals(0, testShow.getRating(), 0);
        testShow.markAsWatched();

        try {
            testShow.rate(4);
        } catch (RateUnwatchedShowException | NegativeRatingException | OverLimitRatingException e) {
            fail("Exception caught");
        }
        assertEquals(4, testShow.getRating(), 0);

        try {
            testShow.rate(5.5);
        } catch (RateUnwatchedShowException | NegativeRatingException | OverLimitRatingException e) {
            fail("Exception caught");
        }
        assertEquals(5.5,testShow.getRating(), 0);
    }

    @Test
    void testMarkAsWatched() {
        testShow.markAsUnwatched();
        assertEquals("Unwatched", testShow.getWatchStatus());
        testShow.markAsWatched();
        assertEquals("Watched", testShow.getWatchStatus());
        testShow.markAsWatched();
        assertEquals("Watched", testShow.getWatchStatus());
    }

    @Test
    void testMarkAsUnwatched() {
        testShow.markAsWatched();
        assertEquals("Watched", testShow.getWatchStatus());
        testShow.markAsUnwatched();
        assertEquals("Unwatched", testShow.getWatchStatus());
        testShow.markAsUnwatched();
        assertEquals("Unwatched", testShow.getWatchStatus());
    }

    @Test
    void testRateUnwatchedShow() {
        try {
            testShow.rate(4);
            fail("RateUnwatchedShowException was not thrown");
        } catch (RateUnwatchedShowException e) {
            // RateUnwatchedShowException is caught
        } catch (NegativeRatingException e) {
            fail("NegativeRatingException caught");
        } catch (OverLimitRatingException e) {
            fail("OverLimitRatingException caught");
        }
        assertEquals(0, testShow.getRating(), 0);
    }

    @Test
    void testRateWatchedShowExpectNegativeRatingException() {
        try {
            testShow.markAsWatched();
            testShow.rate(-3.5);
            fail("NegativeRatingException was not thrown");
        } catch (RateUnwatchedShowException e) {
            fail("RateUnwatchedShowException caught");
        } catch (NegativeRatingException e) {
            // NegativeRatingExcetion is caught
        } catch (OverLimitRatingException e) {
            fail("OverLimitRatingException caught");
        }
        assertEquals(0, testShow.getRating(), 0);
    }

    @Test
    void testRateWatchedShowExpectOverLimitRatingException() {
        try {
            testShow.markAsWatched();
            testShow.rate(11);
            fail("OverLimitRatingException was not thrown");
        } catch (RateUnwatchedShowException e) {
            fail("RateUnwatchedShowException caught");
        } catch (NegativeRatingException e) {
            fail("NegativeRatingException caught");
        } catch (OverLimitRatingException e) {
            // OverLimitRatingException is caught
        }
    }

    @Test
    void testRateNoException() {
        try {
            testShow.markAsWatched();
            testShow.rate(4);
        } catch (RateUnwatchedShowException | NegativeRatingException | OverLimitRatingException e) {
            fail("Exception caught");
        }

        assertEquals(4, testShow.getRating(), 0);

        try {
            testShow.rate(7.5);
        } catch (RateUnwatchedShowException | NegativeRatingException | OverLimitRatingException e) {
            fail("Exception caught");
        }

        assertEquals(7.5, testShow.getRating(), 0);
    }

    @Test
    void testToJson() {
        JSONObject json = testShow.toJson();
        assertEquals(NAME, json.get("name"));
        assertEquals(GENRE, json.get("genre"));
        assertEquals(YEAR, json.get("year"));
        assertEquals(COUNTRY, json.get("country"));
        assertEquals("Unwatched", json.get("watchStatus"));
        assertEquals(0.0, json.get("rating"));
    }
}
