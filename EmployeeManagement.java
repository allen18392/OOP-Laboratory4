class Employee {
    protected String name;
    protected int employeeId;
    
    public Employee(String name, int employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }
    
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);
    }
}

class Manager extends Employee {
    private String department;
  
    public Manager(String name, int employeeId, String department) {
        super(name, employeeId);
        this.department = department;
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); 
        System.out.println("Department: " + department);
        System.out.println("Position: Manager");
        System.out.println("------------------------");
    }
}

class Worker extends Employee {
    private double hourlyRate;
    
    // Constructor
    public Worker(String name, int employeeId, double hourlyRate) {
        super(name, employeeId);
        this.hourlyRate = hourlyRate;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Hourly Rate: $" + hourlyRate);
        System.out.println("Position: Worker");
        System.out.println("------------------------");
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {

        Manager manager = new Manager("John Smith", 1001, "Sales");

        Worker worker = new Worker("Alice Johnson", 2001, 25.50);

        System.out.println("=== MANAGER INFORMATION ===");
        manager.displayInfo();
        
        System.out.println("=== WORKER INFORMATION ===");
        worker.displayInfo();
    }
}