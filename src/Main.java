public class Main {
    public static void main(String[] args) {
        ProjectTeam team = new ProjectTeam("Campus App");

        Employee e1 = new Developer("E-101", "Anna", "May", 12000.0, "Java", 4);
        Employee e2 = new Tester("E-201", "Peter", "Fox", 9800.0, true, 25);
        Employee e3 = new Developer("E-102", "Charles", "Smith", 11500.0, "Kotlin", 3);

        team.addEmployee(e1);
        team.addEmployee(e2);
        team.addEmployee(e3);

        team.printTeamMembers();

        System.out.println("Total team cost: $" + team.calculateTotalCost() + "\n");

        System.out.println(e1.introduceYourself());
        System.out.println(e2.introduceYourself());
        System.out.println();

        if (e1 instanceof Developer) {
            Developer developer = (Developer) e1;
            System.out.print("Casted Developer Info -> ");
            developer.printTechnologies();
        }

        System.out.println();

        System.out.print("Is e2 the same employee as a new Tester with ID 'E-201'? ");
        System.out.println(e2.equals(new Tester("E-201", "Other", "Data", 9000.0, false, 10)));

        System.out.println("\nTester Details:\n" + e2);
    }
}
