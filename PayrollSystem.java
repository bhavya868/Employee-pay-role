import java.util.*;

// Custom Exception
class EmployeeNotFoundException extends Exception {
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}

// Employee Class
class Employee {
    int empId;
    String name;
    String department;
    String designation;
    double basicSalary;

    public Employee(int empId, String name, String department, String designation, double basicSalary) {
        this.empId = empId;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.basicSalary = basicSalary;
    }

    public void display() {
        System.out.println("----------------------------------");
        System.out.println("ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Designation: " + designation);
        System.out.println("Basic Salary: " + basicSalary);
    }
}

public class PayrollSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Employee> employees = new ArrayList<>();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== EMPLOYEE PAYROLL SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee Salary");
            System.out.println("4. Delete Employee");
            System.out.println("5. Generate Payroll");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1: addEmployee(); break;
                    case 2: viewEmployees(); break;
                    case 3: updateEmployee(); break;
                    case 4: deleteEmployee(); break;
                    case 5: generatePayroll(); break;
                    case 6: System.out.println("Exiting..."); return;
                    default: System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    static void addEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Designation: ");
        String desig = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double basic = sc.nextDouble();

        employees.add(new Employee(id, name, dept, desig, basic));
        System.out.println("Employee Added Successfully!");
    }

    static void viewEmployees() throws EmployeeNotFoundException {
        if (employees.isEmpty())
            throw new EmployeeNotFoundException("No Employees Found!");

        for (Employee emp : employees) {
            emp.display();
        }
    }

    static void updateEmployee() throws EmployeeNotFoundException {
        System.out.print("Enter Employee ID to Update: ");
        int id = sc.nextInt();

        Employee emp = findEmployee(id);

        System.out.print("Enter New Basic Salary: ");
        emp.basicSalary = sc.nextDouble();

        System.out.println("Salary Updated Successfully!");
    }

    static void deleteEmployee() throws EmployeeNotFoundException {
        System.out.print("Enter Employee ID to Delete: ");
        int id = sc.nextInt();

        Employee emp = findEmployee(id);
        employees.remove(emp);

        System.out.println("Employee Deleted Successfully!");
    }

    static void generatePayroll() throws EmployeeNotFoundException {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Employee emp = findEmployee(id);

        System.out.print("Enter Month: ");
        String month = sc.nextLine();

        System.out.print("Enter Working Days: ");
        int workingDays = sc.nextInt();

        System.out.print("Enter Present Days: ");
        int presentDays = sc.nextInt();

        double perDaySalary = emp.basicSalary / workingDays;
        double earnedBasic = perDaySalary * presentDays;

        double hra = earnedBasic * 0.20;
        double da = earnedBasic * 0.10;
        double bonus = earnedBasic * 0.05;

        double pf = earnedBasic * 0.12;
        double tax = earnedBasic * 0.05;

        double gross = earnedBasic + hra + da + bonus;
        double deductions = pf + tax;
        double net = gross - deductions;

        System.out.println("\n========= PAYSLIP =========");
        System.out.println("Employee ID: " + emp.empId);
        System.out.println("Name: " + emp.name);
        System.out.println("Department: " + emp.department);
        System.out.println("Month: " + month);
        System.out.println("----------------------------");
        System.out.println("Earned Basic: " + earnedBasic);
        System.out.println("HRA (20%): " + hra);
        System.out.println("DA (10%): " + da);
        System.out.println("Bonus (5%): " + bonus);
        System.out.println("Gross Salary: " + gross);
        System.out.println("----------------------------");
        System.out.println("PF (12%): " + pf);
        System.out.println("Tax (5%): " + tax);
        System.out.println("Total Deductions: " + deductions);
        System.out.println("----------------------------");
        System.out.println("Net Salary: " + net);
        System.out.println("============================");
    }

    static Employee findEmployee(int id) throws EmployeeNotFoundException {
        for (Employee emp : employees) {
            if (emp.empId == id) {
                return emp;
            }
        }
        throw new EmployeeNotFoundException("Employee Not Found!");
    }
}
