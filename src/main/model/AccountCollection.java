package model;

import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// A class represents a list of all accounts created
public class AccountCollection implements Writable {

    // EFFECTS: construct an account collection with 0 account added
    public AccountCollection() {

    }

    // EFFECTS: return a list of accounts in the collection
    public List<Account> getAccounts() {
        return null;
    }

    // MODIFIES: this
    // EFFECTS: add a given account to the account collection
    public void addAnAccount(Account acc) {

    }

    // EFFECTS: converts accounts to JSONObject and returns it
    @Override
    public JSONObject toJson() {
        return null;
    }

    // EFFECTS: converts accounts in account collection to JSONArray and returns it
    private JSONArray accountsToJson() {
        return null;
    }
}
