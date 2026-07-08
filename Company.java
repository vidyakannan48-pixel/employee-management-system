import java.util.ArrayList;
import java.util.List;

public class Company {
    private List<Employee> employees;

    public Company() {
        this.employees = new ArrayList<>();
        loadSampleData();
    }

    // Pre-load sample data for demonstration
    private void loadSampleData() {
        employees.add(new Employee(1001, "Arjun Sharma",    "Engineering",  "Senior Developer", 95000));
        employees.add(new Employee(1002, "Priya Menon",     "HR",           "HR Manager",        72000));
        employees.add(new Employee(1003, "Ravi Kumar",      "Finance",      "Accountant",        68000));
        employees.add(new Employee(1004, "Sneha Pillai",    "Engineering",  "QA Engineer",       78000));
        employees.add(new Employee(1005, "Vikram Nair",     "Marketing",    "Marketing Lead",    85000));
    }

    // ── ADD ──────────────────────────────────────────────────────────────────
    public boolean addEmployee(Employee emp) {
        if (findById(emp.getEmployeeId()) != null) return false;
        employees.add(emp);
        return true;
    }

    // ── VIEW ALL ─────────────────────────────────────────────────────────────
    public List<Employee> getAllEmployees() {
        return employees;
    }

    // ── SEARCH ───────────────────────────────────────────────────────────────
    public Employee findById(int id) {
        for (Employee e : employees)
            if (e.getEmployeeId() == id) return e;
        return null;
    }

    // ── UPDATE SALARY ────────────────────────────────────────────────────────
    public boolean updateSalary(int id, double newSalary) {
        Employee e = findById(id);
        if (e == null) return false;
        e.setSalary(newSalary);
        return true;
    }

    // ── UPDATE DESIGNATION ───────────────────────────────────────────────────
    public boolean updateDesignation(int id, String newDesignation) {
        Employee e = findById(id);
        if (e == null) return false;
        e.setDesignation(newDesignation);
        return true;
    }

    // ── DELETE ───────────────────────────────────────────────────────────────
    public boolean deleteEmployee(int id) {
        Employee e = findById(id);
        if (e == null) return false;
        employees.remove(e);
        return true;
    }

    // ── HIGHEST SALARY ───────────────────────────────────────────────────────
    public Employee getHighestPaidEmployee() {
        if (employees.isEmpty()) return null;
        Employee top = employees.get(0);
        for (Employee e : employees)
            if (e.getSalary() > top.getSalary()) top = e;
        return top;
    }

    // ── COUNT ────────────────────────────────────────────────────────────────
    public int getTotalEmployees() {
        return employees.size();
    }
}
