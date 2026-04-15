//Employee Abstract Class (Abstraction + Encapsulation)
abstract class Employee {
    private int empId;
    private String name;
    private double salary;
    private Department department; // Composition

    // Constructor
    public Employee(int empId, String name, double salary, Department department) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
        this.department = department;
    }

    // Getters
    public int getEmpId() {
        return empId;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public Department getDepartment() {
        return department;
    }

    // Setter (Encapsulation)
    public void setSalary(double salary) {
        this.salary = salary;
    }

    // Abstract method
    public abstract void calculateSalary();

    // Display method
    public void displayEmployee() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        department.displayDepartment();
    }
}