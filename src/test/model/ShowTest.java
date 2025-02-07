package model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ShowTest {
    private static final String NAME = "A";
    private static final String GENRE = "Romance";
    private static final String COUNTRY = "America";
    private Show testShow;
    
    @BeforeEach
    void runBefore() {
        testShow = new Show(NAME, GENRE, COUNTRY);
    }

    @Test
    void testConstructor() {
        assertEquals(NAME, testShow.getName());
        assertEquals(GENRE, testShow.getGenre());
        assertEquals(0, testShow.getYear());
        assertEquals(COUNTRY, testShow.getCountry());
        assertFalse(testShow.getWatchStatus());
    }

    @Test
    void testGetName() {
        assertEquals(NAME, testShow.getName());
    }

    @Test
    void testGetGenre() {
        assertEquals(GENRE, testShow.getGenre());   
    }

    @Test
    void testGetYear() {
        testShow.setYear(2020);
        assertEquals(2020, testShow.getYear());
    }

    @Test
    void testGetCountry() {
        assertEquals(COUNTRY, testShow.getCountry());
    }

    @Test
    void testGetWatchStatus() {
        assertFalse(testShow.getWatchStatus());
        testShow.markAsWatched();
        assertTrue(testShow.getWatchStatus());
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


    // add, remove method in showlist
    // main only for user interaction
    // fields: have to think about!!!
    // filter method in showlist
}
