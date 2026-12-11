package application;

public class LoginManager {

    private final String correctPassword = "1234";

    public boolean checkPassword(String input) {
        if (input == null) {
            return false;
        }
        return input.equals(correctPassword);
    }
}
