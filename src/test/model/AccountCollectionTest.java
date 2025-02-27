package model;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONObject;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

public class AccountCollectionTest {
    private AccountCollection accounts;
    private Account a1;
    private Account a2;
    private List<Account> l1;

    @BeforeEach
    void runBefore() {
        accounts = new AccountCollection();
        a1 = new Account("A");
        a2 = new Account("B");
        l1 = new ArrayList<>();
    }

    @Test
    void testConstructor() {
        List<Account> testList = accounts.getAccounts();
        assertEquals(0, testList.size());
        assertEquals(l1, testList);
    }

    @Test
    void testGetAccounts() {
        assertEquals(l1, accounts.getAccounts());
        accounts.addAnAccount(a1);
        accounts.addAnAccount(a2);
        assertEquals(2, accounts.getAccounts().size());
        assertEquals(a1, accounts.getAccounts().get(0));
        assertEquals(a2, accounts.getAccounts().get(1));
    }

    @Test
    void testAddAnAccount() {
        assertEquals(l1, accounts.getAccounts());
        accounts.addAnAccount(a1);
        accounts.addAnAccount(a2);
        assertEquals(2, accounts.getAccounts().size());
        assertEquals(a1, accounts.getAccounts().get(0));
        assertEquals(a2, accounts.getAccounts().get(1));
    }

    @Test
    void testToJSonEmptyCollection() {
        JSONObject json = accounts.toJson();
        assertEquals(0, accounts.getJSONArray("accounts").length());
    }

    @Test
    void testToJsonGeneralCollection() {
        accounts.addAnAccount(a1);
        accounts.addAnAccount(a2);
        JSONObject json = accounts.toJson();
        assertEquals(2, accounts.getJSONArray("accounts").length());
    }
}
