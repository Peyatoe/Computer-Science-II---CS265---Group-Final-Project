package application;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class LoginManager {

private final String correctPassword;
     public LoginManager() {
        this("password.txt");
     }
    
    public LoginManager(String fileName) {
        String loaded = null;
        try {
            loaded = Files.readString(Path.of(fileName)).trim();
            if (loaded.isEmpty()) {
                System.out.println("DEBUG: password file is empty");
                loaded = null;
            }
        } catch (IOException e) {
            System.out.println("DEBUG: could not read " + fileName);
        }
        correctPassword = loaded; 
    }
    
    public boolean checkPassword(String input) {
        if (input == null || correctPassword == null) {
            return false;
        }
        return input.equals(correctPassword);
    }
}

