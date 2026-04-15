//Main Class
public class EmployeeMain {
    public static void main(String[] args) {

        // Create Department (Composition)
        Department dept1 = new Department("IT", "Chennai");
        Department dept2 = new Department("HR", "Bangalore");

        // Create Employees
        Employee emp1 = new FullTimeEmployee(101, "Arun", 30000, 5000, dept1);
        Employee emp2 = new PartTimeEmployee(102, "Priya", 0, 20, 500, dept2);

        // Calculate Salary
        emp1.calculateSalary();
        emp2.calculateSalary();

        // Display Details
        System.out.println("---- Full Time Employee ----");
        emp1.displayEmployee();

        System.out.println("\n---- Part Time Employee ----");
        emp2.displayEmployee();
    }
}