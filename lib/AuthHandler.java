
package lib;

import java.util.Scanner;

public class AuthHandler {

    private UserDAO userDAO = new UserDAO();
    private Scanner sc;

    public AuthHandler(Scanner sc) {
        this.sc = sc;
    }

    // Student registration
    public void register() {

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.print("Enter roll number: ");
        String rollNo = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        User user = new User(name, email, rollNo, password);

        if (userDAO.registerUser(user)) {
            System.out.println("Registration successful!");
        } else {
            System.out.println("Registration failed!");
        }
    }

    // Student login
    public User login() {

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        User user = userDAO.getUserByEmail(email);

        if (user != null && user.getPassword().equals(password)) {
            System.out.println("Login successful. Welcome " + user.getName());
            return user;
        }

        System.out.println("Invalid email or password.");
        return null;
    }
}
