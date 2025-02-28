package ui;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import exceptions.EmptyCollectionException;
import exceptions.RatingException;
import model.Account;
import model.Show;
import persistence.JsonReader;
import persistence.JsonWriter;


/* An application that allows user to store different 
* entertainment shows and sort them by genre, year realeased,
* country of origin and watch status. If the user the has watched
* the show, they will be able to rate it.
*/
public class EntertainmentShowApp {
    private Scanner scanner;
    private Account acc; 
    private boolean programStatus;
    private JsonWriter writer;
    private JsonReader reader;
    
    // EFFECTS: creates an instance of the EntertainmentShowApp console  
    //          ui application
    public EntertainmentShowApp() throws FileNotFoundException {
        init();
        
        System.out.println("Welcome to the Entertainment Show App!");

        handleLogInMenu();
        
        while (this.programStatus) {
            handleMainMenu();
        }
    }
    
    // MODIFIES: this
    // EFFECTS: initializes the application
    public void init() {
        this.scanner = new Scanner(System.in);
        this.programStatus = true;
    }
    
    // EFFECTS: display and process input of log in menu
    public void handleLogInMenu() {
        System.out.println("Please enter your user id:");
        String id = this.scanner.nextLine();
        acc = new Account(id);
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
        System.out.println("s: save account data");
        System.out.println("l: load account data");
        System.out.println("q: exit\n");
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
            
            case "s":
                saveAccount();
                break;
            
            case "l":
                loadAccount();
                break;

            case "q":
                quitApplication();
                break;
            
            default:
                System.out.println("Invalid option. Please try again!");
                break;
        }
    }

    // REQUIRES: user != null
    // MODIFIES: this, user, show
    // EFFECTS: creates a new show and add it to the show collection
    public void addNewShow() {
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
        
        acc.addAShow(show);
        
        System.out.println("\nShow added!");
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
        for (Show s : acc.getShows()) {
            System.out.println(s.getName() + " (" + s.getYear() + "), " + s.getGenre() + ", " + s.getCountry());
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
                System.out.println("Invalid options. Please try again!");
                handleFilterMenu();
                break;
        }
    }
    
    // REQUIRES: user != null
    // EFFECTS: display all the show in the user's collection 
    //          with given genre
    public void listByGenre() {
        System.out.println("Please enter the genre you want to filter");
        String genre = this.scanner.nextLine();

        try {
            for (Show s : acc.filterShowByGenre(genre)) {
                System.out.println(s.getName() + " (" + s.getYear() + "), " + s.getGenre() + ", " + s.getCountry());
            }
        } catch (EmptyCollectionException e) {
            System.out.println("No shows have been added to the collection");
        }
    }
    
    // REQUIRES: user != null
    // EFFECTS: display all the show in the user's collection 
    //          with given year realeased
    public void listByYear() {
        System.out.println("Please enter the year you want to filter");
        int year = Integer.parseInt(this.scanner.nextLine());

        try {
            for (Show s : acc.filterShowByYear(year)) {
                System.out.println(s.getName() + " (" + s.getYear() + "), " + s.getGenre() + ", " + s.getCountry());
            }
        } catch (EmptyCollectionException e) {
            System.out.println("No shows have been added to the collection");
        }
    }
    
    // REQUIRES: user != null
    // EFFECTS: display all the show in the user's collection 
    //          with given country of origin
    public void listByCountry() {
        System.out.println("Please enter the country you want to filter");
        String country = this.scanner.nextLine();

        try {
            for (Show s : acc.filterShowByCountry(country)) {
                System.out.println(s.getName() + " (" + s.getYear() + "), " + s.getGenre() + ", " + s.getCountry());
            }
        } catch (EmptyCollectionException e) {
            System.out.println("No shows have been added to the collection");
        }
    }
    
    // REQUIRES: user != null
    // EFFECTS: display all the show in the user's collection 
    //          with given watch status
    public void listByWatchStatus() {
        System.out.println("Would you like to sort by watched or unwatched?");
        String watchStatus = this.scanner.nextLine();
        boolean watched = false;
        
        if (watchStatus.equals("watched")) {
            watched = true;
        } else if (watchStatus.equals("unwatched")) {
            watched = false;
        } else {
            System.out.print("Invalid option. Please try again.");
        }

        try {
            for (Show s : acc.filterShowByWatchStatus(watched)) {
                System.out.println(s.getName() + " (" + s.getYear() + "), " + s.getGenre() + ", " + s.getCountry()
                                    + ", Ratings: " + s.getRating() + "/10");  
            }
        } catch (EmptyCollectionException e) {
            System.out.println("No shows have been added to the collection");
        }
    }
    
    // EFFECTS: save account data to file
    public void saveAccount() {
        try {
            File file = new File("./data/" + acc.getId() + ".json");
            writer = new JsonWriter(file);
            writer.open();
            writer.write(acc);
            writer.close();
            System.out.println("Account id: " + acc.getId() + " saved!");
        } catch (FileNotFoundException e) {
            System.out.println("Error occured. Unable to save account data.");
        }
    }
    
    // MODIFIES: this
    // EFFECTS: load account data from file
    public void loadAccount() {

        try {
            reader = new JsonReader("./data/" + acc.getId() + ".json");
            try {
                acc = reader.read();
            } catch (RatingException e) {
                System.out.println("Invalid rating. Please try again.");
            } 

            System.out.println("Loaded account id: " + acc.getId() + " from file.");
        } catch (IOException e) {
            System.out.println("Unable to read from file: ./data/" + acc.getId() + ".json");
        }
    }
    
    // MODIFIES: this
    // EFFECTS: prints the closing message and stop the program by changing status to false 
    public void quitApplication() {
        System.out.println("Thank you for using Entertainment Show App!");
        programStatus = false;
    }
}
