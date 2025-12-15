package Task1;

public abstract class Employee {
    private int id;
    private String name;
    private double baseSalary;

    // Static counter (Bonus)
    private static int employeeCount = 0;

    public Employee(int id, String name, double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
        employeeCount++;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public double getBaseSalary() { return baseSalary; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setBaseSalary(double baseSalary) { this.baseSalary = baseSalary; }

    // Abstract Method
    public abstract double calculateSalary();

    // Concrete Method
    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Base Salary: " + baseSalary);
    }

    public static int getEmployeeCount() {
        return employeeCount;
    }
}
