//FullTimeEmployee Class (Inheritance)
class FullTimeEmployee extends Employee {

    private double bonus;

    public FullTimeEmployee(int empId, String name, double salary, double bonus, Department dept) {
        super(empId, name, salary, dept);
        this.bonus = bonus;
    }

    @Override
    public void calculateSalary() {
        double totalSalary = getSalary() + bonus;
        setSalary(totalSalary);
    }
}