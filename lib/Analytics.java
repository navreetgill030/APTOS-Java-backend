

package lib;

public class Analytics {

    private int totalStudents;
    private int totalOpportunities;
    private int totalApplications;
    private int totalCredits;

    public Analytics(int totalStudents, int totalOpportunities,
                     int totalApplications, int totalCredits) {

        this.totalStudents = totalStudents;
        this.totalOpportunities = totalOpportunities;
        this.totalApplications = totalApplications;
        this.totalCredits = totalCredits;
    }

    public int getTotalStudents() {
        return totalStudents;
    }

    public int getTotalOpportunities() {
        return totalOpportunities;
    }

    public int getTotalApplications() {
        return totalApplications;
    }

    public int getTotalCredits() {
        return totalCredits;
    }

    public void display() {

        System.out.println("\n--- STUDENT ANALYTICS ---");
        System.out.println("Total Students: " + totalStudents);
        System.out.println("Total Opportunities: " + totalOpportunities);
        System.out.println("Total Applications: " + totalApplications);
        System.out.println("Total Credits: " + totalCredits);
    }
}
