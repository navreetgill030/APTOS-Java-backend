

package lib;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AuthHandler auth = new AuthHandler(sc);
        OpportunityHandler opportunityHandler =
                new OpportunityHandler(sc);

        ApplicationDAO applicationDAO = new ApplicationDAO();
        CreditDAO creditDAO = new CreditDAO();
        CreditHistory creditHistory = new CreditHistory();
        NotificationHandler notificationHandler =
                new NotificationHandler();
        StudentAnalytics analytics = new StudentAnalytics();

        User loggedInUser = null;

        while (true) {

            System.out.println("\n===== APTOS STUDENT SKILL EXCHANGE =====");
            System.out.println("1. View All Students");
            System.out.println("2. Register");
            System.out.println("3. Login");
            System.out.println("4. View Opportunities");
            System.out.println("5. Add Opportunity");
            System.out.println("6. Apply for Opportunity");
            System.out.println("7. Student Analytics");
            System.out.println("8. Manage Credits");
            System.out.println("9. Credit Transaction History");
            System.out.println("10. Notifications");
            System.out.println("11. Logout");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:
                    UserDAO userDAO = new UserDAO();

                    for (User user : userDAO.getAllUsers()) {
                        System.out.println(
                            user.getId() + " | " +
                            user.getName() + " | " +
                            user.getEmail() + " | " +
                            user.getRollNo()
                        );
                    }
                    break;

                case 2:
                    auth.register();
                    break;

                case 3:
                    if (loggedInUser == null) {
                        loggedInUser = auth.login();
                    } else {
                        System.out.println("Already logged in!");
                    }
                    break;

                case 4:
                    opportunityHandler.viewOpportunities();
                    break;

                case 5:
                    if (loggedInUser != null) {
                        opportunityHandler.addOpportunity(loggedInUser);
                    } else {
                        System.out.println("Please login first.");
                    }
                    break;

                case 6:
                    if (loggedInUser != null) {

                        System.out.print("Enter opportunity ID: ");

                        try {
                            int opportunityId =
                                    Integer.parseInt(sc.nextLine());

                            boolean applied =
                                applicationDAO.applyForOpportunity(
                                    opportunityId,
                                    loggedInUser.getId()
                                );

                            if (applied) {
                                System.out.println("Application submitted!");

                                notificationHandler.sendNotification(
                                    loggedInUser.getId(),
                                    "Your application was submitted successfully."
                                );
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Invalid opportunity ID.");
                        }

                    } else {
                        System.out.println("Please login first.");
                    }
                    break;

                case 7:
                    analytics.showAnalytics();
                    break;

                case 8:
                    if (loggedInUser != null) {

                        System.out.println("1. Add Credits");
                        System.out.println("2. Spend Credits");
                        System.out.print("Enter choice: ");

                        try {
                            int creditChoice =
                                    Integer.parseInt(sc.nextLine());

                            System.out.print("Enter amount: ");
                            int amount =
                                    Integer.parseInt(sc.nextLine());

                            boolean success = false;

                            if (creditChoice == 1) {
                                success = creditDAO.addCredits(
                                    loggedInUser.getId(), amount
                                );
                            } else if (creditChoice == 2) {
                                success = creditDAO.spendCredits(
                                    loggedInUser.getId(), amount
                                );
                            } else {
                                System.out.println("Invalid choice.");
                                break;
                            }

                            if (success) {
                                System.out.println("Credits updated successfully!");
                                loggedInUser.setCredits(
                                    loggedInUser.getCredits()
                                    + (creditChoice == 1 ? amount : -amount)
                                );
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a valid amount.");
                        }

                    } else {
                        System.out.println("Please login first.");
                    }
                    break;

                case 9:
                    if (loggedInUser != null) {
                        creditHistory.showHistory(loggedInUser.getId());
                    } else {
                        System.out.println("Please login first.");
                    }
                    break;

                case 10:
                    if (loggedInUser != null) {
                        notificationHandler.showNotifications(loggedInUser);
                    } else {
                        System.out.println("Please login first.");
                    }
                    break;

                case 11:
                    if (loggedInUser != null) {
                        loggedInUser = null;
                        System.out.println("Logged out successfully!");
                    } else {
                        System.out.println("No student is logged in.");
                    }
                    break;

                case 0:
                    System.out.println("Thank you for using APTOS!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
