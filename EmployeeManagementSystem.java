import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

/* ---------------- EMPLOYEE ---------------- */
class Employee implements Serializable {
    private int id;
    private String name;
    private String department;
    private String designation;
    private double salary;

    public Employee(int id, String name, String department, String designation, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getDesignation() { return designation; }
    public double getSalary() { return salary; }

    public void setSalary(double salary) { this.salary = salary; }
    public void setDesignation(String designation) { this.designation = designation; }
}

/* ---------------- COMPANY ---------------- */
class Company {
    private ArrayList<Employee> employees = new ArrayList<>();
    private final String FILE_NAME = "employees.txt";

    public Company() { loadEmployees(); }

    public ArrayList<Employee> getEmployees() { return employees; }

    public void addEmployee(Employee e) {
        employees.add(e);
        saveEmployees();
    }

    public Employee searchEmployee(int id) {
        for (Employee e : employees)
            if (e.getId() == id) return e;
        return null;
    }

    public boolean updateSalary(int id, double salary) {
        Employee e = searchEmployee(id);
        if (e != null) {
            e.setSalary(salary);
            saveEmployees();
            return true;
        }
        return false;
    }

    public boolean updateDesignation(int id, String d) {
        Employee e = searchEmployee(id);
        if (e != null) {
            e.setDesignation(d);
            saveEmployees();
            return true;
        }
        return false;
    }

    public boolean deleteEmployee(int id) {
        Employee e = searchEmployee(id);
        if (e != null) {
            employees.remove(e);
            saveEmployees();
            return true;
        }
        return false;
    }

    public Employee highestSalaryEmployee() {
        if (employees.isEmpty()) return null;
        Employee h = employees.get(0);
        for (Employee e : employees)
            if (e.getSalary() > h.getSalary()) h = e;
        return h;
    }

    public int totalEmployees() {
        return employees.size();
    }

    private void saveEmployees() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Employee e : employees) {
                pw.println(e.getId() + "," + e.getName() + "," +
                        e.getDepartment() + "," + e.getDesignation() + "," +
                        e.getSalary());
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void loadEmployees() {
        try {
            File f = new File(FILE_NAME);
            if (!f.exists()) return;

            BufferedReader br = new BufferedReader(new FileReader(f));
            String line;

            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                employees.add(new Employee(
                        Integer.parseInt(d[0]),
                        d[1], d[2], d[3],
                        Double.parseDouble(d[4])
                ));
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

/* ---------------- UI ---------------- */
public class EmployeeManagementSystem extends JFrame {

    Company company = new Company();

    JTextField txtId, txtName, txtDept, txtDesig, txtSalary, searchBar;
    JTable table;
    DefaultTableModel model;

    JLabel dateTimeLabel, employeeCountLabel;

    int autoEmployeeId = 1001;
    boolean darkMode = false;

    /* COLORS */
    Color primary = new Color(25, 118, 210);
    Color bg = new Color(245, 247, 250);

    /* BUTTON STYLE */
    private void styleButton(JButton btn, Color color) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public EmployeeManagementSystem() {

        setTitle("🏢 Employee Management System");
        setSize(1300, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(bg);

        /* HEADER */
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(primary);

        JLabel title = new JLabel("🏢 EMPLOYEE MANAGEMENT SYSTEM");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.WEST);

        dateTimeLabel = new JLabel();
        dateTimeLabel.setForeground(Color.WHITE);
        header.add(dateTimeLabel, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        new Timer(1000, e -> {
            DateTimeFormatter f = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
            dateTimeLabel.setText(LocalDateTime.now().format(f) + "   ");
        }).start();

        /* LEFT FORM */
        JPanel left = new JPanel(new GridLayout(12, 1, 8, 8));
        left.setBackground(Color.WHITE);

        txtId = new JTextField(String.valueOf(autoEmployeeId));
        txtId.setEditable(false);
        txtName = new JTextField();
        txtDept = new JTextField();
        txtDesig = new JTextField();
        txtSalary = new JTextField();

        left.add(new JLabel("ID"));
        left.add(txtId);
        left.add(new JLabel("Name"));
        left.add(txtName);
        left.add(new JLabel("Department"));
        left.add(txtDept);
        left.add(new JLabel("Designation"));
        left.add(txtDesig);
        left.add(new JLabel("Salary"));
        left.add(txtSalary);

        JButton addBtn = new JButton("➕ Add Employee");

        styleButton(addBtn, new Color(46, 204, 113));
        left.add(addBtn);

        add(left, BorderLayout.WEST);

        /* TABLE */
        model = new DefaultTableModel(new String[]{
                "ID", "Name", "Department", "Designation", "Salary"
        }, 0);

        table = new JTable(model);
        table.setRowHeight(25);
        add(new JScrollPane(table), BorderLayout.CENTER);

        /* SEARCH */
        JPanel top = new JPanel();
        searchBar = new JTextField(15);

        JButton searchBtn = new JButton("Search");
        styleButton(searchBtn, new Color(52, 152, 219));

        top.add(new JLabel("Search ID"));
        top.add(searchBar);
        top.add(searchBtn);

        add(top, BorderLayout.BEFORE_FIRST_LINE);

        /* BOTTOM BUTTONS */
        JPanel bottom = new JPanel();

        JButton updateSalaryBtn = new JButton("Update Salary");
        JButton updateDesigBtn = new JButton("Update Designation");
        JButton deleteBtn = new JButton("Delete");
        JButton highestBtn = new JButton("Highest Salary");
        JButton countBtn = new JButton("Count");
        JButton darkBtn = new JButton("Dark Mode");

        styleButton(updateSalaryBtn, new Color(155, 89, 182));
        styleButton(updateDesigBtn, new Color(63, 81, 181));
        styleButton(deleteBtn, new Color(231, 76, 60));
        styleButton(highestBtn, new Color(241, 196, 15));
        styleButton(countBtn, new Color(52, 73, 94));
        styleButton(darkBtn, new Color(44, 62, 80));

        bottom.add(updateSalaryBtn);
        bottom.add(updateDesigBtn);
        bottom.add(deleteBtn);
        bottom.add(highestBtn);
        bottom.add(countBtn);
        bottom.add(darkBtn);

        employeeCountLabel = new JLabel("Total: 0");
        bottom.add(employeeCountLabel);

        add(bottom, BorderLayout.SOUTH);

        /* ACTIONS */

        addBtn.addActionListener(e -> {
            try {
                Employee emp = new Employee(
                        Integer.parseInt(txtId.getText()),
                        txtName.getText(),
                        txtDept.getText(),
                        txtDesig.getText(),
                        Double.parseDouble(txtSalary.getText())
                );

                company.addEmployee(emp);
                autoEmployeeId++;
                txtId.setText(String.valueOf(autoEmployeeId));

                clear();
                refresh();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input");
            }
        });

        searchBtn.addActionListener(e -> {
            Employee emp = company.searchEmployee(Integer.parseInt(searchBar.getText()));
            JOptionPane.showMessageDialog(this,
                    emp != null ? emp.getName() : "Not Found");
        });

        updateSalaryBtn.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog("ID"));
            double sal = Double.parseDouble(JOptionPane.showInputDialog("Salary"));
            company.updateSalary(id, sal);
            refresh();
        });

        updateDesigBtn.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog("ID"));
            String d = JOptionPane.showInputDialog("Designation");
            company.updateDesignation(id, d);
            refresh();
        });

        deleteBtn.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog("ID"));
            company.deleteEmployee(id);
            refresh();
        });

        highestBtn.addActionListener(e -> {
            Employee emp = company.highestSalaryEmployee();
            JOptionPane.showMessageDialog(this,
                    emp != null ? emp.getName() + " - " + emp.getSalary() : "Empty");
        });

        countBtn.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Total: " + company.totalEmployees()));

        darkBtn.addActionListener(e -> {
            darkMode = !darkMode;
            getContentPane().setBackground(darkMode ? Color.DARK_GRAY : bg);
        });

        refresh();
        setVisible(true);
    }

    void clear() {
        txtName.setText("");
        txtDept.setText("");
        txtDesig.setText("");
        txtSalary.setText("");
    }

    void refresh() {
        model.setRowCount(0);
        for (Employee e : company.getEmployees()) {
            model.addRow(new Object[]{
                    e.getId(), e.getName(),
                    e.getDepartment(), e.getDesignation(),
                    e.getSalary()
            });
        }
        employeeCountLabel.setText("Total: " + company.totalEmployees());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(EmployeeManagementSystem::new);
    }
}