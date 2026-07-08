import java.util.List;
import java.util.Scanner;

public class Main {

    // ANSI COLOUR CODES
    static final String RESET   = "\u001B[0m";
    static final String BOLD    = "\u001B[1m";
    static final String CYAN    = "\u001B[36m";
    static final String YELLOW  = "\u001B[33m";
    static final String GREEN   = "\u001B[32m";
    static final String RED     = "\u001B[31m";
    static final String MAGENTA = "\u001B[35m";
    static final String BLUE    = "\u001B[34m";
    static final String WHITE   = "\u001B[37m";

    static final Company company = new Company();
    static final Scanner sc      = new Scanner(System.in);

    public static void main(String[] args) {
        showBanner();
        pause(500);

        int choice;
        do {
            showMenu();
            choice = readInt("  >> Enter your choice");
            handleChoice(choice);
        } while (choice != 9);
    }

    static void handleChoice(int choice) {
        System.out.println();
        switch (choice) {
            case 1 -> addEmployee();
            case 2 -> viewAllEmployees();
            case 3 -> searchEmployee();
            case 4 -> updateSalary();
            case 5 -> updateDesignation();
            case 6 -> deleteEmployee();
            case 7 -> showHighestPaid();
            case 8 -> showTotalCount();
            case 9 -> exitApp();
            default -> printError("  [!] Invalid option! Please choose between 1 - 9.");
        }
    }

    // FEATURE 1 - ADD EMPLOYEE
    static void addEmployee() {
        sectionHeader("[1] ADD NEW EMPLOYEE");
        int id = readInt("  Employee ID");
        if (company.findById(id) != null) {
            printError("  [!] Employee ID " + id + " already exists!");
            return;
        }
        String name  = readString("  Employee Name");
        String dept  = readString("  Department");
        String desig = readString("  Designation");
        double sal   = readDouble("  Salary (Rs.)");

        Employee emp = new Employee(id, name, dept, desig, sal);
        if (company.addEmployee(emp)) {
            printSuccess("  [OK] Employee added successfully!");
            System.out.println();
            printSingleEmployee(emp);
        } else {
            printError("  [!] Failed to add employee.");
        }
    }

    // FEATURE 2 - VIEW ALL EMPLOYEES
    static void viewAllEmployees() {
        sectionHeader("[2] ALL EMPLOYEES");
        List<Employee> list = company.getAllEmployees();
        if (list.isEmpty()) {
            printWarning("  [!] No employees found.");
            return;
        }
        printTable(list);
        System.out.println(GREEN + "  Total: " + list.size() + " employee(s)" + RESET);
    }

    // FEATURE 3 - SEARCH EMPLOYEE
    static void searchEmployee() {
        sectionHeader("[3] SEARCH EMPLOYEE");
        int id = readInt("  Enter Employee ID to search");
        Employee emp = company.findById(id);
        if (emp == null) {
            printError("  [!] Employee with ID " + id + " not found.");
        } else {
            printSuccess("  [OK] Employee found!");
            System.out.println();
            printSingleEmployee(emp);
        }
    }

    // FEATURE 4 - UPDATE SALARY
    static void updateSalary() {
        sectionHeader("[4] UPDATE SALARY");
        int id = readInt("  Enter Employee ID");
        Employee emp = company.findById(id);
        if (emp == null) { printError("  [!] Employee not found."); return; }
        System.out.println(CYAN + "  Current Salary : Rs." + String.format("%.2f", emp.getSalary()) + RESET);
        double newSal = readDouble("  New Salary (Rs.)");
        if (company.updateSalary(id, newSal))
            printSuccess("  [OK] Salary updated to Rs." + String.format("%.2f", newSal) + " successfully!");
    }

    // FEATURE 5 - UPDATE DESIGNATION
    static void updateDesignation() {
        sectionHeader("[5] UPDATE DESIGNATION");
        int id = readInt("  Enter Employee ID");
        Employee emp = company.findById(id);
        if (emp == null) { printError("  [!] Employee not found."); return; }
        System.out.println(CYAN + "  Current Designation : " + emp.getDesignation() + RESET);
        String newDesig = readString("  New Designation");
        if (company.updateDesignation(id, newDesig))
            printSuccess("  [OK] Designation updated to \"" + newDesig + "\" successfully!");
    }

    // FEATURE 6 - DELETE EMPLOYEE
    static void deleteEmployee() {
        sectionHeader("[6] DELETE EMPLOYEE");
        int id = readInt("  Enter Employee ID to delete");
        Employee emp = company.findById(id);
        if (emp == null) { printError("  [!] Employee not found."); return; }
        System.out.println(YELLOW + "  Found: " + emp.getName() + " | " + emp.getDesignation() + RESET);
        String confirm = readString("  Are you sure? (yes/no)");
        if (confirm.equalsIgnoreCase("yes")) {
            if (company.deleteEmployee(id))
                printSuccess("  [OK] Employee record deleted successfully.");
        } else {
            printWarning("  [--] Deletion cancelled.");
        }
    }

    // FEATURE 7 - HIGHEST PAID
    static void showHighestPaid() {
        sectionHeader("[7] HIGHEST PAID EMPLOYEE");
        Employee emp = company.getHighestPaidEmployee();
        if (emp == null) { printWarning("  [!] No employees found."); return; }
        System.out.println(YELLOW + BOLD + "  *** " + emp.getName() + " earns the highest salary! ***" + RESET);
        System.out.println();
        printSingleEmployee(emp);
    }

    // FEATURE 8 - TOTAL COUNT
    static void showTotalCount() {
        sectionHeader("[8] EMPLOYEE COUNT");
        int count = company.getTotalEmployees();
        System.out.println(CYAN + BOLD);
        System.out.println("  +-----------------------------------+");
        System.out.println("  |    Total Employees in Company     |");
        System.out.printf ("  |              %-3d                  |%n", count);
        System.out.println("  +-----------------------------------+" + RESET);
    }

    // FEATURE 9 - EXIT
    static void exitApp() {
        System.out.println();
        System.out.println(MAGENTA + BOLD);
        System.out.println("  +==================================================+");
        System.out.println("  |   Thank you for using Employee Manager!          |");
        System.out.println("  |   Goodbye! Have a productive day!                |");
        System.out.println("  +==================================================+");
        System.out.println(RESET);
        sc.close();
    }

    // UI HELPERS
    static void showBanner() {
        System.out.println();
        System.out.println(CYAN + BOLD);
        System.out.println("  +============================================================+");
        System.out.println("  |                                                            |");
        System.out.println("  |    ███████╗███╗   ███╗███████╗                            |");
        System.out.println("  |    ██╔════╝████╗ ████║██╔════╝                            |");
        System.out.println("  |    █████╗  ██╔████╔██║███████╗                            |");
        System.out.println("  |    ██╔══╝  ██║╚██╔╝██║╚════██║                            |");
        System.out.println("  |    ███████╗██║ ╚═╝ ██║███████║                            |");
        System.out.println("  |    ╚══════╝╚═╝     ╚═╝╚══════╝                            |");
        System.out.println("  |                                                            |");
        System.out.println("  |       EMPLOYEE MANAGEMENT SYSTEM  v1.0                    |");
        System.out.println("  |       Powered by Java  |  Console Edition                 |");
        System.out.println("  |                                                            |");
        System.out.println("  +============================================================+");
        System.out.println(RESET);
        System.out.println(GREEN + "  >> Initialising system..." + RESET);
    }

    static void showMenu() {
        System.out.println();
        System.out.println(BLUE + BOLD);
        System.out.println("  +---------------------------------------------------+");
        System.out.println("  |                   MAIN  MENU                      |");
        System.out.println("  +---------------------------------------------------+");
        System.out.println(WHITE);
        System.out.println("  |  [1]  (+)  Add New Employee                       |");
        System.out.println("  |  [2]  (*)  View All Employees                     |");
        System.out.println("  |  [3]  (?)  Search Employee by ID                  |");
        System.out.println("  |  [4]  ($)  Update Employee Salary                 |");
        System.out.println("  |  [5]  (%)  Update Employee Designation            |");
        System.out.println("  |  [6]  (X)  Delete Employee Record                 |");
        System.out.println("  |  [7]  (#)  Highest Paid Employee                  |");
        System.out.println("  |  [8]  (=)  Total Employee Count                   |");
        System.out.println("  |  [9]  (Q)  Exit                                   |");
        System.out.println(BLUE + BOLD);
        System.out.println("  +---------------------------------------------------+" + RESET);
    }

    static void sectionHeader(String title) {
        System.out.println();
        System.out.println(MAGENTA + BOLD);
        System.out.println("  +--------------------------------------------------------+");
        System.out.printf ("  |  %-54s|%n", " " + title);
        System.out.println("  +--------------------------------------------------------+" + RESET);
    }

    static void printTable(List<Employee> list) {
        String line = "  +---------+----------------------+-----------------+--------------------+----------------+";
        System.out.println(CYAN);
        System.out.println(line);
        System.out.printf("  | %-7s | %-20s | %-15s | %-18s | %-14s |%n",
            "EMP ID","NAME","DEPARTMENT","DESIGNATION","SALARY (Rs.)");
        System.out.println(line);
        for (Employee e : list) {
            System.out.printf(WHITE + "  | %-7d | %-20s | %-15s | %-18s | %-14.2f |%n",
                e.getEmployeeId(), e.getName(), e.getDepartment(), e.getDesignation(), e.getSalary());
            System.out.println(CYAN + line);
        }
        System.out.println(RESET);
    }

    static void printSingleEmployee(Employee e) {
        System.out.println(CYAN + BOLD);
        System.out.println("  +============================================+");
        System.out.printf ("  |  %-10s : %-29d |%n", "Emp  ID",  e.getEmployeeId());
        System.out.printf ("  |  %-10s : %-29s |%n", "Name",     e.getName());
        System.out.printf ("  |  %-10s : %-29s |%n", "Dept",     e.getDepartment());
        System.out.printf ("  |  %-10s : %-29s |%n", "Desig",    e.getDesignation());
        System.out.printf ("  |  %-10s : Rs.%-27.2f |%n","Salary",   e.getSalary());
        System.out.println("  +============================================+" + RESET);
    }

    static void printSuccess(String msg) { System.out.println(GREEN + BOLD + msg + RESET); }
    static void printError(String msg)   { System.out.println(RED   + BOLD + msg + RESET); }
    static void printWarning(String msg) { System.out.println(YELLOW + msg + RESET); }

    // INPUT HELPERS
    static int readInt(String prompt) {
        while (true) {
            System.out.print(YELLOW + prompt + " : " + RESET);
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { printError("  [!] Please enter a valid integer."); }
        }
    }

    static double readDouble(String prompt) {
        while (true) {
            System.out.print(YELLOW + prompt + " : " + RESET);
            try { return Double.parseDouble(sc.nextLine().trim()); }
            catch (NumberFormatException e) { printError("  [!] Please enter a valid number."); }
        }
    }

    static String readString(String prompt) {
        while (true) {
            System.out.print(YELLOW + prompt + " : " + RESET);
            String val = sc.nextLine().trim();
            if (!val.isEmpty()) return val;
            printError("  [!] This field cannot be empty.");
        }
    }

    static void pause(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }
}
