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

    @BeforeEach
    void runBefore() {
        a1 = new Account("A");
        a2 = new Account("B");
        l1 = new ArrayList<>();
        l2 = new ArrayList<>();
        s1 = new Show("1", "Horror", 2020, "Korea");
        s2 = new Show("2", "Comedy", 2020, "Japan");
        s3 = new Show("3", "Comedy", 2014, "Korea");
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
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.addAShow(s3);
        l1.add(s1);
        l1.add(s2);
        l1.add(s3);
        assertEquals(l1, a1.getShows());
    }

    @Test
    void testAddAShowNotInCollection() {
        a1.addAShow(s1);
        a1.addAShow(s2);
        l1.add(s1);
        l1.add(s2);
        assertEquals(l1, a1.getShows());
    }

    @Test
    void testAddAShowAlreadyInCollection() {
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.addAShow(s2);
        l1.add(s1);
        l1.add(s2);
        assertEquals(l1, a1.getShows());
    }

    @Test
    void testRemoveAShowInCollection() {
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.addAShow(s3);
        a1.removeAShow(s2);
        l1.add(s1);
        l1.add(s3);
        assertEquals(l1, a1.getShows());
    }

    @Test
    void testRemoveAShowNotInCollection() {
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.removeAShow(s3);
        l1.add(s1);
        l1.add(s2);
        assertEquals(l1, a1.getShows());
    } 

    @Test
    void testFilterShowByGenre() {
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.addAShow(s3);
        l1.add(s2);
        l1.add(s3);
        assertEquals(l1, a1.filterShowByGenre("Comedy"));
    }

    @Test
    void testFilterShowByYear() {
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.addAShow(s3);
        l1.add(s1);
        l1.add(s2);
        assertEquals(l1, a1.filterShowByYear(2020));
    }

    @Test
    void testFilterShowByCountry() {
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.addAShow(s3);
        l1.add(s1);
        l1.add(s3);
        assertEquals(l1, a1.filterShowByCountry("Korea"));
    }

    @Test
    void testFilterShowByWatchStatus() {
        boolean watched = true;
        
        s1.markAsWatched();;
        s2.markAsWatched();;
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.addAShow(s3);
        l1.add(s1);
        l1.add(s2);
        assertEquals(l1, a1.filterShowByWatchStatus(watched));
    }
}
