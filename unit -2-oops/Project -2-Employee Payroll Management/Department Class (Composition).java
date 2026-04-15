//Department Class (Composition)
class Department {
    private String deptName;
    private String location;

    // Constructor
    public Department(String deptName, String location) {
        this.deptName = deptName;
        this.location = location;
    }

    // Getters
    public String getDeptName() {
        return deptName;
    }

    public String getLocation() {
        return location;
    }

    // Display method
    public void displayDepartment() {
        System.out.println("Department: " + deptName);
        System.out.println("Location: " + location);
    }
}