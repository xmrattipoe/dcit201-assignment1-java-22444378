// Name: Attipoe Edmond Kojo
// Student ID: 22444378
// Question 3

public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200); // fixed stipend
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
