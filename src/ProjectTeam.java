import java.util.ArrayList;

public class ProjectTeam {
    private String projectName;
    private ArrayList<Employee> employees;

    public ProjectTeam(String projectName) {
        this.projectName = projectName;
        this.employees = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void printTeamMembers() {
        System.out.println("\n--- Team Members: " + projectName + " ---");
        for (Employee e : employees) {
            System.out.println(e.toString());
        }
        System.out.println("--------------------------------");
    }

    public double calculateTotalCost() {
        double total = 0;
        for (Employee e : employees) {
            total += e.calculateMonthlyCost();
        }
        return total;
    }

    public Employee findById(String employeeId) {
        for (Employee e : employees) {
            if (e.getEmployeeId().equals(employeeId)) {
                return e;
            }
        }
        return null;
    }

    public void printDevelopers() {
        System.out.println("\n--- Developers Only ---");
        for (Employee e : employees) {
            if (e instanceof Developer) {
                Developer dev = (Developer) e;
                System.out.println(dev.getFirstName() + " " + dev.getLastName() + ":");
                dev.printTechnologies();
            }
        }
    }
}
