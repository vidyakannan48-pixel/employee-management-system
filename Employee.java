public class Employee {
    private int employeeId;
    private String name;
    private String department;
    private String designation;
    private double salary;

    public Employee(int employeeId, String name, String department, String designation, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
    }

    // Getters
    public int getEmployeeId()      { return employeeId; }
    public String getName()         { return name; }
    public String getDepartment()   { return department; }
    public String getDesignation()  { return designation; }
    public double getSalary()       { return salary; }

    // Setters
    public void setSalary(double salary)          { this.salary = salary; }
    public void setDesignation(String designation){ this.designation = designation; }

    @Override
    public String toString() {
        return String.format(
            "│  %-6d │  %-20s │  %-15s │  %-18s │  ₹%-12.2f │",
            employeeId, name, department, designation, salary
        );
    }
}
