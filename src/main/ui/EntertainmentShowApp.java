package ui;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import exceptions.EmptyCollectionException;
import exceptions.RatingException;
import model.Account;
import model.Show;


/* An application that allows user to store different 
 * entertainment shows and sort them by genre, year realeased,
 * country of origin and watch status. If the user the has watched
 * the show, they will be able to rate it.
 */
public class EntertainmentShowApp {
    private Scanner scanner;
    private List<Account> accounts;
    private boolean programStatus;

    // EFFECTS: creates an instance of the EntertainmentShowApp console  
    //          ui application
    public EntertainmentShowApp() {
        init();

        System.out.println("Welcome to the Entertainment Show App!");
        
        while (this.programStatus) {
            handleSignUpMenu();
        }
    }

    // MODIFIES: this
    // EFFECTS: initializes the application
    public void init() {
        this.scanner = new Scanner(System.in);
        this.accounts = new ArrayList<>();
        this.programStatus = true;
    }

    // EFFECTS: displays and processes input for sign up menu 
    public void handleSignUpMenu() {
        System.out.println("\nHave you got an account? (y/n)");
        String input = this.scanner.nextLine();
        processSignUpMenu(input);
    }

    // EFFECTS: process user's input of sign for menu
    public void processSignUpMenu(String input) {
        switch (input) {
            case "y":
                handleMainMenu();
                break;
            
            case "n":
                System.out.println("Please sign up for an account before using!");
                addNewAccount();
                handleMainMenu();
                break;
        
            default:
                System.out.println("Invalid option. Please try again!");
                break;
        }
    }

    // EFFECTS: displays and processes inputs of main menu
    public void handleMainMenu() {
        displayMainMenu();

        String input = this.scanner.nextLine();

        processMainMenu(input);
    }

    // EFFECTS: display the main menu of the application
    public void displayMainMenu() {
        System.out.println("\nPlease select an option:");
        System.out.println("n: add a new show to your account");
        System.out.println("v: view your collection");
        System.out.println("f: filter your collection");
        System.out.println("q: exit");
    }

    // EFFECTS: process the menu based on user's input
    public void processMainMenu(String input) {
        switch (input) {
            case "n":
                addNewShow();
                break;

            case "v":
                displayCollection();
                break;

            case "f":
                handleFilterMenu();
                break;

            case "q":
                quitApplication();
                break;
        
            default:
                System.out.println("Invalid option. Please try again!");
                break;
        }
    }

    // EFFECTS: display and process user's input for filter menu
    public void handleFilterMenu() {
        displayFilterMenu();

        String input = this.scanner.nextLine();

        processFilterMenu(input);
    }

    // EFFECTS: display filter menu
    public void displayFilterMenu() {
        System.out.println("\nPlease select an option:");
        System.out.println("g: filter by genre");
        System.out.println("y: filter by year realeased");
        System.out.println("c: filter by country of origin");
        System.out.println("w: filter by watchstatus");
        System.out.println("q: back to main menu");
    }

    // EFFECTS: process input for filter menu
    public void processFilterMenu(String input) {
        switch (input) {
            case "g":
                listByGenre();
                break;

            case "y":
                listByYear();
                break;

            case "c":
                listByCountry();
                break;

            case "w":
                listByWatchStatus();
                break;

            case "q":
                handleMainMenu();
                break;
        
            default:
                break;
        }
    }

    // REQUIRES: user id must be different from existing accounts
    // MODIFIES: this
    // EFFECTS: create a new account and add it to a list of accounts
    //          if the user name already exists, let the user change user name
    public void addNewAccount() {
        System.out.println("Please enter your user ID:");
        String id = this.scanner.nextLine();

        if (accounts.isEmpty()) {
            accounts.add(new Account(id));
            System.out.println("Account succesfully added!");
        } else {
            List<String> idList = new ArrayList<>();

            for (Account a : accounts) {
                idList.add(a.getId());
            }
    
            if (!idList.contains(id)) {
                accounts.add(new Account(id));
                System.out.println("Account succesfully created!");
            } else {
                System.out.print("User ID has already existed.\n");
            }
        }
    }

    // REQUIRES: user != null
    // MODIFIES: this, user, show
    // EFFECTS: creates a new show and add it to the show collection
    public void addNewShow() {
        System.out.println("\nPlease enter your user ID:");
        String id = this.scanner.nextLine();

        Account user = findAccountById(id);

        System.out.println("Please enter the show name:");
        String name = this.scanner.nextLine();

        System.out.println("Please enter the show genre:");
        String genre = this.scanner.nextLine();

        System.out.println("Please enter the year this show is realeased:");
        int year = Integer.parseInt(this.scanner.nextLine());

        System.out.println("Please enter the show country of origin:");
        String country = this.scanner.nextLine();

        Show show = new Show(name, genre, year, country);

        System.out.println("Have you watched this show? (y/n)");
        String watched = this.scanner.nextLine();
        
        processRating(show, watched);

        if (user != null) {
            user.addAShow(show);
            System.out.println("You have successfully added " + name); 
        }
    }

    // MODIFIES: show
    // EFFECTS: mark show as watched if show is watched and alow rating
    //          else mark show as unwatched
    public void processRating(Show show, String input) {
        switch (input) {
            case "y":
                show.markAsWatched();

                System.out.println("You are now able to rate! Please rate this show out of 10!");
            
                try {
                    show.rate(Double.parseDouble(this.scanner.nextLine()));
                } catch (RatingException e) {
                    System.out.println("Invalid rating. Please try again.");
                }

                break;

            case "n":
                show.markAsUnwatched();
                break;
        
            default:
                break;
        }
    }

    // REQUIRES: user != null
    // MODIFIES: this
    // EFFECTS: display all the show in the user's collection
    public void displayCollection() {
        System.out.println("\nPlease enter your user ID");
        String id = this.scanner.nextLine();

        Account user = findAccountById(id);

        if (user != null) {
            for (Show s : user.getShows()) {
                System.out.println(s.getName() + " (" + s.getYear() + "), " + s.getGenre() + ", " + s.getCountry());
            }
        }
    }

    // REQUIRES: user != null
    // EFFECTS: display all the show in the user's collection 
    //          with given genre
    public void listByGenre() {
        System.out.println("\nPlease enter your user ID");
        String id = this.scanner.nextLine();

        System.out.println("Please enter the genre you want to filter");
        String genre = this.scanner.nextLine();

        Account user = findAccountById(id);

        if (user != null) {
            try {
                for (Show s : user.filterShowByGenre(genre)) {
                    System.out.println(s.getName() + " (" + s.getYear() + "), " + s.getGenre() + ", " + s.getCountry());
                }
            } catch (EmptyCollectionException e) {
                System.out.println("No shows have been added to the collection");
            }
        }
    }

    // REQUIRES: user != null
    // EFFECTS: display all the show in the user's collection 
    //          with given year realeased
    public void listByYear() {
        System.out.println("\nPlease enter your user ID");
        String id = this.scanner.nextLine();

        System.out.println("Please enter the year you want to filter");
        int year = Integer.parseInt(this.scanner.nextLine());

        Account user = findAccountById(id);

        if (user != null) {
            try {
                for (Show s : user.filterShowByYear(year)) {
                    System.out.println(s.getName() + " (" + s.getYear() + "), " + s.getGenre() + ", " + s.getCountry());
                }
            } catch (EmptyCollectionException e) {
                System.out.println("No shows have been added to the collection");
            }
        }
    }

    // REQUIRES: user != null
    // EFFECTS: display all the show in the user's collection 
    //          with given country of origin
    public void listByCountry() {
        System.out.println("\nPlease enter your user ID");
        String id = this.scanner.nextLine();

        System.out.println("Please enter the country you want to filter");
        String country = this.scanner.nextLine();

        Account user = findAccountById(id);

        if (user != null) {
            try {
                for (Show s : user.filterShowByCountry(country)) {
                    System.out.println(s.getName() + " (" + s.getYear() + "), " + s.getGenre() + ", " + s.getCountry());
                }
            } catch (EmptyCollectionException e) {
                System.out.println("No shows have been added to the collection");
            }
        }
    }

    // REQUIRES: user != null
    // EFFECTS: display all the show in the user's collection 
    //          with given watch status
    public void listByWatchStatus() {
        System.out.println("\nPlease enter your user ID");
        String id = this.scanner.nextLine();

        System.out.println("Would you like to sort by watched or unwatched?");
        String watchStatus = this.scanner.nextLine();

        Account user = findAccountById(id);
        boolean watched = false;

        if (watchStatus.equals("watched")) {
            watched = true;
        } else if (watchStatus.equals("unwatched")) {
            watched = false;
        } else {
            System.out.print("Invalid option. Please try again.");
        }

        if (user != null) {
            try {
                for (Show s : user.filterShowByWatchStatus(watched)) {
                    System.out.println(s.getName() + " (" + s.getYear() + "), " + s.getGenre() + ", " + s.getCountry()
                                        + ", Ratings: " + s.getRating() + "/10");  
                }
            } catch (EmptyCollectionException e) {
                System.out.println("No shows have been added to the collection");
            }
        }
    }

    // EFFECTS: return the account with given id from the list of account
    //          return null if there are no account with that id
    public Account findAccountById(String id) {
        Account account = null;

        for (Account a : accounts) {
            if (a.getId().equals(id)) {
                account = a;
                break;
            }
        }

        return account;
    }

    // MODIFIES: this
    // EFFECTS: prints the closing message and stop the program by changing status to false 
    public void quitApplication() {
        System.out.println("Thank you for using Entertainment Show App!");
        programStatus = false;
    }
}
