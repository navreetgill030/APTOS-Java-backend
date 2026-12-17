

package lib;

import java.util.ArrayList;
import java.util.Scanner;

public class OpportunityHandler {

    private Scanner sc;
    private OpportunityDAO dao = new OpportunityDAO();

    public OpportunityHandler(Scanner sc) {
        this.sc = sc;
    }

    // Create opportunity
    public void addOpportunity(User user) {

        System.out.print("Enter category: ");
        String category = sc.nextLine();

        System.out.print("Enter title: ");
        String title = sc.nextLine();

        System.out.print("Enter description: ");
        String description = sc.nextLine();

        System.out.print("Enter required skills: ");
        String skills = sc.nextLine();

        System.out.print("Enter credit reward: ");
        int reward = Integer.parseInt(sc.nextLine());

        System.out.print("Enter maximum members: ");
        int members = Integer.parseInt(sc.nextLine());

        Opportunity opportunity = new Opportunity(
            user.getId(), category, title,
            description, skills, reward, members
        );

        if (dao.addOpportunity(opportunity)) {
            System.out.println("Opportunity added successfully!");
        } else {
            System.out.println("Failed to add opportunity.");
        }
    }

    // View opportunities
    public void viewOpportunities() {

        ArrayList<Opportunity> opportunities =
                dao.getOpenOpportunities();

        if (opportunities.isEmpty()) {
            System.out.println("No open opportunities found.");
            return;
        }

        for (Opportunity o : opportunities) {

            System.out.println("\nID: " + o.getId());
            System.out.println("Title: " + o.getTitle());
            System.out.println("Category: " + o.getCategory());
            System.out.println("Description: " + o.getDescription());
            System.out.println("Skills: " + o.getRequiredSkills());
            System.out.println("Reward: " + o.getCreditReward());
            System.out.println("Maximum Members: " + o.getMaxMembers());
            System.out.println("--------------------------");
        }
    }
}
