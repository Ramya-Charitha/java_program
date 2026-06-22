import java.util.Scanner;

// User-defined exception class
class InvalidPasswordException extends Exception {
    InvalidPasswordException(String message) {
        super(message);
    }
}

public class PasswordCheck {

    // Method to validate password
    static void validatePassword(String password) throws InvalidPasswordException {
        boolean hasDigit = false;

        // Check minimum length
        if (password.length() < 6) {
            throw new InvalidPasswordException("Password must be at least 6 characters long.");
        }

        // Check if password contains at least one digit
        for (int i = 0; i < password.length(); i++) {
            if (Character.isDigit(password.charAt(i))) {
                hasDigit = true;
                break;
            }
        }

        if (!hasDigit) {
            throw new InvalidPasswordException("Password must contain at least one digit.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        try {
            validatePassword(password);
            System.out.println("Password is valid.");
        } 
        catch (InvalidPasswordException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        sc.close();
    }
}