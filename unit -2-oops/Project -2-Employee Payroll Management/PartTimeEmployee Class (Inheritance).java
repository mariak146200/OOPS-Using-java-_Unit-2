//PartTimeEmployee Class (Inheritance)
class PartTimeEmployee extends Employee {

    private int hoursWorked;
    private double ratePerHour;

    public PartTimeEmployee(int empId, String name, double salary,
                            int hoursWorked, double ratePerHour, Department dept) {
        super(empId, name, salary, dept);
        this.hoursWorked = hoursWorked;
        this.ratePerHour = ratePerHour;
    }

    @Override
    public void calculateSalary() {
        double totalSalary = hoursWorked * ratePerHour;
        setSalary(totalSalary);
    }
}