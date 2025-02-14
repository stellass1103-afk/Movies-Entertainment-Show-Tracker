package model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ShowTest {
    private static final String NAME = "A";
    private Show testShow;
    
    @BeforeEach
    void runBefore() {
        testShow = new Show(NAME);
    }

    @Test
    void testConstructor() {
        assertEquals(NAME, testShow.getName());
        assertNull(testShow.getGenre());
        assertEquals(0, testShow.getYear());
        assertNull(testShow.getCountry());
        assertFalse(testShow.getWatchStatus());
        assertEquals(0, testShow.getRating(), 0);
    }

    @Test
    void testGetName() {
        assertEquals(NAME, testShow.getName());
    }

    @Test
    void testGetGenre() {
        assertNull(testShow.getGenre()); 
        testShow.setGenre("Horror");
        assertEquals("Horror", testShow.getGenre());  
    }

    @Test
    void testGetYear() {
        testShow.setYear(2020);
        assertEquals(2020, testShow.getYear());
    }

    @Test
    void testGetCountry() {
        assertNull(testShow.getCountry());
        testShow.setCountry("Japan");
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
    void testSetName() {
        testShow.setName("B");
        assertEquals("B", testShow.getName());
    }

    @Test
    void testSetGenre() {
        testShow.setGenre("Horror");
        assertEquals("Horror", testShow.getGenre());
    }

    @Test
    void testSetYear() {
        testShow.setYear(2025);
        assertEquals(2025, testShow.getYear());
    }

    @Test
    void testSetCountry() {
        testShow.setCountry("Japan");
        assertEquals("Japan", testShow.getCountry());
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
