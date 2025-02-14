package model;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ShowCollectionTest {
    private ShowCollection c1;
    private ShowCollection c2;
    private List<Show> l1;
    private List<Show> l2;
    private Show s1;
    private Show s2;
    private Show s3;
    private Show s4;

    @BeforeEach
    void runBefore() {
        c1 = new ShowCollection("A");
        c2 = new ShowCollection("B");
        l1 = new ArrayList<>();
        l2 = new ArrayList<>();
        s1 = new Show("1");
        s2 = new Show("2");
        s3 = new Show("3");
        s4 = new Show("4");
    }

    @Test
    void testConstructor() {
        assertEquals("A", c1.getId());
        assertEquals("B", c2.getId());
        assertEquals(l1, c1.getShows());
        assertEquals(l2, c2.getShows());
    }

    @Test
    void testGetShows() {
        c1.addAShow("A", s1);
        c1.addAShow("A", s2);
        c1.addAShow("A", s3);
        l1.add(s1);
        l1.add(s2);
        l1.add(s3);
        assertEquals(l1, c1.getShows());
    }

    @Test
    void testAddAShowNotInCollection() {
        c1.addAShow("A", s1);
        c1.addAShow("B", s2);
        c1.addAShow("A", s3);
        l1.add(s1);
        l1.add(s3);
        assertEquals(l1, c1.getShows());
    }

    @Test
    void testAddAShowAlreadyInCollection() {
        c1.addAShow("A", s1);
        c1.addAShow("A", s2);
        c1.addAShow("A", s2);
        l1.add(s1);
        l1.add(s2);
        assertEquals(l1, c1.getShows());
    }

    @Test
    void testRemoveAShowInCollection() {
        c1.addAShow("A", s1);
        c1.addAShow("B", s2);
        c1.addAShow("A", s3);
        c1.addAShow("A", s4);
        c1.removeAShow("A", s3);
        l1.add(s1);
        l1.add(s4);
        assertEquals(l1, c1.getShows());
        c1.removeAShow("A", s2);
        assertEquals(l1, c1.getShows());
    }

    @Test
    void testRemoveAShowNotInCollection() {
        c1.addAShow("A", s1);
        c1.addAShow("B", s2);
        c1.addAShow("A", s3);
        c1.addAShow("A", s4);
        c1.removeAShow("A", s2);
        l1.add(s1);
        l1.add(s3);
        l1.add(s4);
        assertEquals(l1, c1.getShows());
    } 

    @Test
    void testRemoveAShowWrongAccount() {
        c1.addAShow("A", s1);
        c1.addAShow("A", s2);
        c1.addAShow("A", s3);
        c1.removeAShow("B", s2);
        l1.add(s1);
        l1.add(s2);
        l1.add(s3);
        assertEquals(l1, c1.getShows());  
    }

    @Test
    void testFilterShowByYear() {
        s1.setYear(2020);
        s2.setYear(2015);
        s3.setYear(2015);
        c1.addAShow("A", s1);
        c1.addAShow("A", s2);
        c1.addAShow("A", s3);
        l1.add(s2);
        l1.add(s3);
        assertEquals(l1, c1.filterShowByYear(2015));
    }

    @Test
    void testFilterShowByGenre() {
        s1.setGenre("Romance");
        s2.setGenre("Romance");
        s3.setGenre("Comedy");
        c1.addAShow("A", s1);
        c1.addAShow("A", s2);
        c1.addAShow("A", s3);
        l1.add(s3);
        assertEquals(l1, c1.filterShowByGenre("Comedy"));
    }

    @Test
    void testFilterShowByCountry() {
        s1.setCountry("China");
        s2.setCountry("Korea");
        s3.setCountry("China");
        c1.addAShow("A", s1);
        c1.addAShow("A", s2);
        c1.addAShow("A", s3);
        l1.add(s1);
        l1.add(s3);
        assertEquals(l1, c1.filterShowByCountry("China"));
    }

    @Test
    void testFilterShowByWatchStatus() {
        boolean watched = true;
        
        s1.markAsWatched();;
        s2.markAsWatched();;
        c1.addAShow("A", s1);
        c1.addAShow("A", s2);
        c1.addAShow("A", s3);
        l1.add(s1);
        l1.add(s2);
        assertEquals(l1, c1.filterShowByWatchStatus(watched));
    }
}
