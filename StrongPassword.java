
 import java.util.Scanner;

public class StrongPassword{

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a password: ");
        String password = input.nextLine();

        boolean hasUppercase = false;
        boolean hasLowercase = false;
        boolean hasSpecial = false;
        boolean hasSpace = false;

        // Check password length
        if (password.length() < 8 || password.length() > 15) {
            System.out.println("Password must be between 8 and 15 characters.");
            return;
        }

        // Loop through every character in the password
        for (int i = 0; i < password.length(); i++) {

            char ch = password.charAt(i);

            // Check uppercase letter
            if (Character.isUpperCase(ch)) {
                hasUppercase = true;
            }

            // Check lowercase letter
            if (Character.isLowerCase(ch)) {
                hasLowercase = true;
            }

            // Check space
            if (ch == ' ') {
                hasSpace = true;
            }

            // Check special character
            if (!Character.isLetterOrDigit(ch) && ch != ' ') {
                hasSpecial = true;
            }
        }

        // Final password check
        if (hasUppercase && hasLowercase && hasSpecial && !hasSpace) {
            System.out.println("Strong password!");
        }
        else {
            System.out.println("Password is not strong.");

            if (!hasUppercase) {
                System.out.println("Missing uppercase letter.");
            }

            if (!hasLowercase) {
                System.out.println("Missing lowercase letter.");
            }

            if (!hasSpecial) {
                System.out.println("Missing special character.");
            }

            if (hasSpace) {
                System.out.println("Password cannot contain spaces.");
            }
        }

        
    }
}