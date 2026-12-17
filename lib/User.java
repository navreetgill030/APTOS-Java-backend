
package lib;

public class User {

    private int id;
    private String name;
    private String email;
    private String rollNo;
    private String password;
    private int credits;

    public User(int id, String name, String email,
                String rollNo, String password, int credits) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.rollNo = rollNo;
        this.password = password;
        this.credits = credits;
    }

    public User(String name, String email,
                String rollNo, String password) {

        this.name = name;
        this.email = email;
        this.rollNo = rollNo;
        this.password = password;
        this.credits = 0;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getRollNo() {
        return rollNo;
    }

    public String getPassword() {
        return password;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }
}
