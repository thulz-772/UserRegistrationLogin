package userregistrationlogin;

import java.util.Scanner;

public class UserRegistrationLogin {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // 0. Capture first name and last name for welcome message
        System.out.print("Enter your first name: ");
        String firstName = input.nextLine();
        System.out.print("Enter your last name: ");
        String lastName = input.nextLine();
        
        // 1. Username validation
        String userName = "";
        boolean validUsername = false;
        while (!validUsername) {
            System.out.println("Enter Your Username :");
            userName = input.nextLine();
            validUsername = userName.contains("_") && userName.length() <= 5;
            if (validUsername) {
                System.out.println("Username Successfully captured");
            } else {
                System.out.println("Your Username must contain an underscore and be no longer than 5 characters in length. Try again.");
            }
        }

        // 2. Password validation
        String password = "";
        boolean validPassword = false;
        while (!validPassword) {
            System.out.print("Enter Your Password: ");
            password = input.nextLine();

            boolean hasUpper = false, hasDigit = false, hasSpecial = false;
            for (int i = 0; i < password.length(); i++) {
                char c = password.charAt(i);
                if (Character.isUpperCase(c)) hasUpper = true;
                else if (Character.isDigit(c)) hasDigit = true;
                else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
            }
            validPassword = (password.length() >= 8) && hasUpper && hasDigit && hasSpecial;

            if (validPassword) {
                System.out.println("Password successfully captured.");
            } else {
                System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
            }
        }
        
        // 3. Cell phone validation
        String cellNumber = "";
        boolean validCell = false;
        while (!validCell) {
            System.out.print("Enter your cell phone number with international code: ");
            cellNumber = input.nextLine();
            validCell = true; 

            if (cellNumber.length() == 0 || cellNumber.charAt(0) != '+') {
                validCell = false;
            } else {
                for (int i = 1; i < cellNumber.length(); i++) {
                    if (!Character.isDigit(cellNumber.charAt(i))) {
                        validCell = false;
                        break;
                    }
                }
                if (cellNumber.length() < 3 || cellNumber.length() > 14) {
                    validCell = false;
                }
            }

            if (validCell) {
                System.out.println("Cell phone number successfully added.");
            } else {
                System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
            }
        }
        
        System.out.println("\nRegistration complete. Please log in.\n");
        
        // 4. Login Portal
        boolean loggedIn = false;
        while (!loggedIn) {
            System.out.print("Enter username to login: ");
            String loginUser = input.nextLine();
            System.out.print("Enter password to login: ");
            String loginPass = input.nextLine();
            
            if (loginUser.equals(userName) && loginPass.equals(password)) {
                System.out.println("Welcome " + firstName + ", " + lastName + " it is great to see you again.");
                loggedIn = true;
            } else {
                System.out.println("Username or password incorrect, please try again.");
            }
        }
        
        input.close();
    }
}