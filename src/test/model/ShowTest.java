package model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
        assertFalse(testShow.getWatchStatus());
        assertEquals(0, testShow.getRating(), 0);
    }

    @Test
    void testGetters() {
        assertEquals(NAME, testShow.getName());
        assertEquals("Horror", testShow.getGenre()); 
        assertEquals(2020, testShow.getYear());
        assertEquals("Japan", testShow.getCountry());
    }

    @Test
    void testGetWatchStatus() {
        assertFalse(testShow.getWatchStatus());
        testShow.markAsWatched();
        assertTrue(testShow.getWatchStatus());
    }

    @Test
    void testGetRating() {
        assertEquals(0, testShow.getRating(), 0);
        testShow.markAsWatched();
        testShow.rate(4);
        assertEquals(4, testShow.getRating(), 0);
        testShow.rate(5.5);
        assertEquals(5.5,testShow.getRating(), 0);
    }

    @Test
    void testMarkAsWatched() {
        testShow.markAsUnwatched();
        assertFalse(testShow.getWatchStatus());
        testShow.markAsWatched();
        assertTrue(testShow.getWatchStatus());
        testShow.markAsWatched();
        assertTrue(testShow.getWatchStatus());
    }

    @Test
    void testMarkAsUnwatched() {
        testShow.markAsWatched();
        assertTrue(testShow.getWatchStatus());
        testShow.markAsUnwatched();
        assertFalse(testShow.getWatchStatus());
        testShow.markAsUnwatched();
        assertFalse(testShow.getWatchStatus());
    }

    @Test
    void testRateUnwatchedShow() {
        testShow.rate(4);
        assertEquals(0, testShow.getRating(), 0);
    }

    @Test
    void testRate() {
        testShow.markAsWatched();
        assertEquals(0, testShow.getRating(), 0);
        assertTrue(testShow.getWatchStatus());
        testShow.rate(9);
        assertEquals(9, testShow.getRating(), 0);
        assertTrue(testShow.getWatchStatus());
        testShow.rate(4.5);
        assertEquals(4.5, testShow.getRating(), 0);
    }
}
