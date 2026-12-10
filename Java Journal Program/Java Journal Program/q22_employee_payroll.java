interface Payroll {
    double calculateSalary();

    double calculateTax();

    double calculateNetSalary();
}

class PermanentEmployee implements Payroll {
    private String name;
    private double basicSalary;
    private double taxRate;

    public PermanentEmployee(String name, double basicSalary, double taxRate) {
        this.name = name;
        this.basicSalary = basicSalary;
        this.taxRate = taxRate;
    }

    @Override
    public double calculateSalary() {
        return basicSalary;
    }

    @Override
    public double calculateTax() {
        return basicSalary * taxRate;
    }

    @Override
    public double calculateNetSalary() {
        return calculateSalary() - calculateTax();
    }
}

class ContractEmployee implements Payroll {
    private String name;
    private double hourlyRate;
    private int hoursWorked;

    public ContractEmployee(String name, double hourlyRate, int hoursWorked) {
        this.name = name;
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public double calculateTax() {
        return 0; // No tax for contract employees
    }

    @Override
    public double calculateNetSalary() {
        return calculateSalary();
    }
}

public class q22_employee_payroll {
    public static void main(String[] args) {
        PermanentEmployee permEmp = new PermanentEmployee("Alice", 50000, 0.2);
        ContractEmployee contractEmp = new ContractEmployee("Bob", 1000, 40);
        Payroll partimeEmp = new ContractEmployee("Charlie", 800, 30);
        System.out.println("Permanent Employee: " + permEmp.calculateNetSalary());
        System.out.println("Contract Employee: " + contractEmp.calculateNetSalary());
    }
}
