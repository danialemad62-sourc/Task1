package Task1;


import java.util.ArrayList;
import java.util.Scanner;

    public class Main {

        static ArrayList<Employee> employees = new ArrayList<>();

        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            // Adding default employees
            employees.add(new Manager(1, "Ahmed", 5000, 1500));
            employees.add(new SalesPerson(2, "Mona", 4000, 1200));
            employees.add(new Intern(3, "Omar", 2000));

            int choice;

            do {
                System.out.println("\n=== Business Management System ===");
                System.out.println("1. Add Employee");
                System.out.println("2. View All Employees");
                System.out.println("3. View Total Payroll");
                System.out.println("4. View Employee Count");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                choice = input.nextInt();

                switch (choice) {

                    case 1:
                        addEmployee(input);
                        break;

                    case 2:
                        viewEmployees();
                        break;

                    case 3:
                        viewTotalPayroll();
                        break;

                    case 4:
                        System.out.println("Total Employees: " + Employee.getEmployeeCount());
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } while (choice != 5);
        }

        // Add Employee
        public static void addEmployee(Scanner input) {
            System.out.println("Choose Employee Type:");
            System.out.println("1. Manager");
            System.out.println("2. SalesPerson");
            System.out.println("3. Intern");
            int type = input.nextInt();

            System.out.print("Enter ID: ");
            int id = input.nextInt();
            input.nextLine();

            System.out.print("Enter Name: ");
            String name = input.nextLine();

            System.out.print("Enter Base Salary: ");
            double baseSalary = input.nextDouble();

            switch (type) {
                case 1:
                    System.out.print("Enter Bonus: ");
                    double bonus = input.nextDouble();
                    employees.add(new Manager(id, name, baseSalary, bonus));
                    break;

                case 2:
                    System.out.print("Enter Commission: ");
                    double commission = input.nextDouble();
                    employees.add(new SalesPerson(id, name, baseSalary, commission));
                    break;

                case 3:
                    employees.add(new Intern(id, name, baseSalary));
                    break;
            }

            System.out.println("Employee Added Successfully!");
        }

        // View Employees
        public static void viewEmployees() {
            System.out.println("\n=== Employee List ===");

            for (Employee e : employees) {

                e.displayInfo();
                System.out.println("Final Salary: " + e.calculateSalary());

                // Bonus: print role using instanceof
                if (e instanceof Manager) System.out.println("Role: Manager");
                else if (e instanceof SalesPerson) System.out.println("Role: SalesPerson");
                else if (e instanceof Intern) System.out.println("Role: Intern");

                System.out.println("------------------------");
            }
        }

        // Total payroll
        public static void viewTotalPayroll() {
            double total = 0;
            for (Employee e : employees) {
                total += e.calculateSalary();
            }
            System.out.println("Total Payroll: " + total);
        }
    }

