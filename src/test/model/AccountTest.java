package model;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AccountTest {
    private Account a1;
    private Account a2;
    private List<Show> l1;
    private List<Show> l2;
    private Show s1;
    private Show s2;
    private Show s3;
    private Show s4;

    @BeforeEach
    void runBefore() {
        a1 = new Account("A");
        a2 = new Account("B");
        l1 = new ArrayList<>();
        l2 = new ArrayList<>();
        s1 = new Show("1");
        s2 = new Show("2");
        s3 = new Show("3");
        s4 = new Show("4");
    }

    @Test
    void testConstructor() {
        assertEquals("A", a1.getId());
        assertEquals("B", a2.getId());
        assertEquals(l1, a1.getShows());
        assertEquals(l2, a2.getShows());
    }

    @Test
    void testGetShows() {
        a1.addAShow("A", s1);
        a1.addAShow("A", s2);
        a1.addAShow("A", s3);
        l1.add(s1);
        l1.add(s2);
        l1.add(s3);
        assertEquals(l1, a1.getShows());
    }

    @Test
    void testAddAShowNotInCollection() {
        a1.addAShow("A", s1);
        a1.addAShow("B", s2);
        a1.addAShow("A", s3);
        l1.add(s1);
        l1.add(s3);
        assertEquals(l1, a1.getShows());
    }

    @Test
    void testAddAShowAlreadyInCollection() {
        a1.addAShow("A", s1);
        a1.addAShow("A", s2);
        a1.addAShow("A", s2);
        l1.add(s1);
        l1.add(s2);
        assertEquals(l1, a1.getShows());
    }

    @Test
    void testRemoveAShowInCollection() {
        a1.addAShow("A", s1);
        a1.addAShow("B", s2);
        a1.addAShow("A", s3);
        a1.addAShow("A", s4);
        a1.removeAShow("A", s3);
        l1.add(s1);
        l1.add(s4);
        assertEquals(l1, a1.getShows());
        a1.removeAShow("A", s2);
        assertEquals(l1, a1.getShows());
    }

    @Test
    void testRemoveAShowNotInCollection() {
        a1.addAShow("A", s1);
        a1.addAShow("B", s2);
        a1.addAShow("A", s3);
        a1.addAShow("A", s4);
        a1.removeAShow("A", s2);
        l1.add(s1);
        l1.add(s3);
        l1.add(s4);
        assertEquals(l1, a1.getShows());
    } 

    @Test
    void testRemoveAShowWrongAccount() {
        a1.addAShow("A", s1);
        a1.addAShow("A", s2);
        a1.addAShow("A", s3);
        a1.removeAShow("B", s2);
        l1.add(s1);
        l1.add(s2);
        l1.add(s3);
        assertEquals(l1, a1.getShows());  
    }

    @Test
    void testFilterShowByYear() {
        s1.setYear(2020);
        s2.setYear(2015);
        s3.setYear(2015);
        a1.addAShow("A", s1);
        a1.addAShow("A", s2);
        a1.addAShow("A", s3);
        l1.add(s2);
        l1.add(s3);
        assertEquals(l1, a1.filterShowByYear(2015));
    }

    @Test
    void testFilterShowByGenre() {
        s1.setGenre("Romance");
        s2.setGenre("Romance");
        s3.setGenre("Comedy");
        a1.addAShow("A", s1);
        a1.addAShow("A", s2);
        a1.addAShow("A", s3);
        l1.add(s3);
        assertEquals(l1, a1.filterShowByGenre("Comedy"));
    }

    @Test
    void testFilterShowByCountry() {
        s1.setCountry("China");
        s2.setCountry("Korea");
        s3.setCountry("China");
        a1.addAShow("A", s1);
        a1.addAShow("A", s2);
        a1.addAShow("A", s3);
        l1.add(s1);
        l1.add(s3);
        assertEquals(l1, a1.filterShowByCountry("China"));
    }

    @Test
    void testFilterShowByWatchStatus() {
        boolean watched = true;
        
        s1.markAsWatched();;
        s2.markAsWatched();;
        a1.addAShow("A", s1);
        a1.addAShow("A", s2);
        a1.addAShow("A", s3);
        l1.add(s1);
        l1.add(s2);
        assertEquals(l1, a1.filterShowByWatchStatus(watched));
    }
}
