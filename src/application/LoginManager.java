package application;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * LoginManager (Backend)
 * Business problem: only staff should be able to open the inventory system.
 * How it works: like the chip inside a lock. It reads the correct password
 * from a file and only answers "yes" or "no".
 * Concepts used: Encapsulation, File I/O, Exception handling
 */
public class LoginManager {

    // The correct password.
    // private = other classes cannot see or reach it (encapsulation).
    private String correctPassword;

    // Default constructor: reads the password from "password.txt".
    public LoginManager() {
        this("password.txt");
    }

    // Constructor: reads the password from the given file.
    public LoginManager(String fileName) {
        String loaded = null;

        // Step 1: Read the password from the file (File I/O).
        //   try-catch handles the error if the file is missing or cannot be read.
        try {
            // trim() removes extra spaces and the line break at the end of the file.
            loaded = Files.readString(Path.of(fileName)).trim();

            // Step 2: If the file is empty, there is no valid password.
            if (loaded.isEmpty()) {
                System.out.println("DEBUG: password file is empty");
                loaded = null;
            }
        } catch (IOException e) {
            System.out.println("DEBUG: could not read " + fileName);
        }

        // Step 3: Save the result. If reading failed, it stays null.
        correctPassword = loaded;
    }

    // checkPassword: takes the password the user typed.
    // Returns true (correct) or false (wrong).
    public boolean checkPassword(String input) {

        // Step 4: Safety check. If the input is null, or no password was
        //   loaded from the file, the answer is false.
        if (input == null || correctPassword == null) {
            return false;
        }

        // Step 5: Remove extra spaces from what the user typed.
        //   Users sometimes type a space by mistake, like " 1234" or "1234 ".
        //   trim() removes spaces at the start and end, so the correct
        //   password is not rejected because of a small typing mistake.
        String cleanInput = input.trim();

        // Step 6: Compare the text with .equals(), not ==.
        return cleanInput.equals(correctPassword);
    }
}
