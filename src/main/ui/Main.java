package ui;

import java.io.FileNotFoundException;

// EFFECTS: run the application
// Citation: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
public class Main {
    public static void main(String[] args) {
        try {
            new EntertainmentShowApp();
        } catch (FileNotFoundException e) {
            System.out.println("Unable to run application");
        }
    }
}
