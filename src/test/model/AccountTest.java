package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import exceptions.RatingException;
import persistence.JsonTest;

// Unit tests for Account class
public class AccountTest extends JsonTest{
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
    void testNumShows() {
        assertEquals(0, a1.numShows());
        assertEquals(0, a2.numShows());
        a1.addAShow(s1);
        a1.addAShow(s2);
        a2.addAShow(s3);
        assertEquals(2, a1.numShows());
        assertEquals(1, a2.numShows());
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
    void testRemoveShowNotInCollection() {
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.removeAShow(s3);
        l1.add(s1);
        l1.add(s2);
        assertEquals(l1, a1.getShows());
    }
    
    @Test
    void testRemoveShowInCollection() {
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.removeAShow(new Show("2", "Comedy", 2020, "Japan"));
        l1.add(s1);
        assertEquals(l1, a1.getShows());
    }
    
    @Test 
    void testRemoveShowSameNameOnly() {
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.removeAShow(new Show("2", "Horror", 2021, "United States"));
        l1.add(s1);
        l1.add(s2);
        assertEquals(l1, a1.getShows());
    }
    
    @Test
    void testRemoveShowNoName() {
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.removeAShow(new Show(null, "Comedy", 2020, "Japan"));
        l1.add(s1);
        l1.add(s2);
        assertEquals(l1, a1.getShows());
    }
    
    @Test
    void testRemoveShowNoGenre() {
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.removeAShow(new Show("2", null, 2020, "Japan"));
        l1.add(s1);
        l1.add(s2);
        assertEquals(l1, a1.getShows());
    }
    
    @Test
    void testRemoveShowDifferentName() {
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.removeAShow(new Show("A", "Comedy", 2020, "Japan"));
        l1.add(s1);
        l1.add(s2);
        assertEquals(l1, a1.getShows());
    }
    
    @Test
    void testRemoveShowDifferentGenre() {
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.removeAShow(new Show("2", "Romance", 2020, "Japan"));
        l1.add(s1);
        l1.add(s2);
        assertEquals(l1, a1.getShows());
    }
    
    @Test
    void testRemoveShowDifferentYear() {
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.removeAShow(new Show("2", "Comedy", 2012, "Japan"));
        l1.add(s1);
        l1.add(s2);
        assertEquals(l1, a1.getShows());
    }
    
    @Test
    void testRemoveShowDifferentCountry() {
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.removeAShow(new Show("2", "Comedy", 2020, "China"));
        l1.add(s1);
        l1.add(s2);
        assertEquals(l1, a1.getShows());
    }
    
    @Test
    void testRemoveShowNoCountry() {
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.removeAShow(new Show("2", "Comedy", 2020, null));
        l1.add(s1);
        l1.add(s2);
        assertEquals(l1, a1.getShows());
    }
    
    @Test
    void testFilterShowNoMatched() {
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.addAShow(s3);
        
        List<Show> filtered = a1.filterShow("Comedy", "2014", "Japan", "All");
        
        assertEquals(l1, filtered);
    }
    
    @Test
    void testFilterShowOneMatched() {
        s1.markAsWatched();
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.addAShow(s3);
        
        List<Show> filtered = a1.filterShow("All", "All", "All", "Watched");
        
        l1.add(s1);
        
        assertEquals(l1, filtered);
    }
    
    @Test
    void testFilterShowAllMatched() {
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.addAShow(s3);
        
        List<Show> filtered = a1.filterShow("All", "All", "All", "All");
        
        l1.add(s1);
        l1.add(s2);
        l1.add(s3);
        
        assertEquals(l1, filtered);
    }
    
    @Test
    void testFilterShowMatched() {
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.addAShow(s3);
        
        List<Show> filtered = a1.filterShow("Comedy", "All", "All", "All");
        
        l1.add(s2);
        l1.add(s3);
        
        assertEquals(l1, filtered);
    }
    
    @Test
    void testToJsonEmptyAccount() {
        JSONObject json = a1.toJson();
        assertEquals("A", json.get("id"));
        JSONArray testArray = json.getJSONArray("shows");
        assertEquals(0, testArray.length());
        
    }
    
    @Test
    void testToJsonGeneralAccount() {
        a1.addAShow(s1);
        s2.markAsWatched();
        try {
            s2.rate(4.5);
        } catch (RatingException e) {
            fail("RatingException should not be caught");
        }
        a1.addAShow(s2);
        
        JSONObject json = a1.toJson();
        assertEquals("A", json.get("id"));
        JSONArray testArray = json.getJSONArray("shows");
        assertEquals(2, testArray.length());
        
        JSONObject j1 = testArray.getJSONObject(0);
        assertEquals("1", j1.get("name"));
        assertEquals("Horror", j1.get("genre"));
        assertEquals(2020, j1.getInt("year"));
        assertEquals("Korea", j1.get("country"));
        assertEquals("Unwatched", j1.get("watchStatus"));
        assertEquals(0.0, j1.get("rating"));
        
        JSONObject j2 = testArray.getJSONObject(1);
        assertEquals("2", j2.get("name"));
        assertEquals("Comedy", j2.get("genre"));
        assertEquals(2020, j2.get("year"));
        assertEquals("Japan", j2.get("country"));
        assertEquals("Watched", j2.get("watchStatus"));
        assertEquals(4.5, j2.get("rating"));
    }
    
    @Test
    void testLoadEmptyAccount() {
        a1.saveAccount();
        Account loaded = a1.loadAccount();
        assertEquals(a1.getId(), loaded.getId());
        assertEquals(a1.getShows(), loaded.getShows());
    }
    
    @Test
    void testLoadAccount() {
        a1.addAShow(s1);
        a1.addAShow(s2);
        a1.addAShow(s3);
        
        a1.saveAccount();
        Account loaded = a1.loadAccount();
        
        assertEquals(a1.getId(), loaded.getId());
        assertEquals(a1.getShows(), loaded.getShows());
    }
}
