class Employee {
    String name;
    double basicSalary;

    public Employee(String name, double basicSalary) {
        this.name = name;
        this.basicSalary = basicSalary;
    }
}

class Manager extends Employee {
    double bonus;

    public Manager(String name, double basicSalary, double bonus) {
        super(name, basicSalary);
        this.bonus = bonus;
    }

    public void displayTotalSalary() {
        double totalSalary = basicSalary + bonus;
        System.out.println("Manager Name: " + name);
        System.out.println("Basic Salary: ₹" + basicSalary);
        System.out.println("Bonus: ₹" + bonus);
        System.out.println("Total Salary: ₹" + totalSalary);
    }
}

public class q14_Employee {
    public static void main(String[] args) {
        Manager mgr = new Manager("Anish Shinde", 65000.0, 15000.0);
        mgr.displayTotalSalary();
    }
}
