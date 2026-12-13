package application;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class LoginManager {
    private String correctPassword;
// Step 1: Store the correct password.
    //   private = other classes cannot see or reach it (encapsulation).
     public LoginManager() {
        this("password.txt");
     }
    
    public LoginManager(String fileName) {
         //   Users sometimes type a space by mistake, like " 1234" or "1234 ".
        //   trim() removes spaces at the start and end, so the correct
        //   password is not rejected because of a small typing mistake.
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

