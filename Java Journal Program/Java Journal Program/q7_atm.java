import java.util.Scanner;

class Atm {
    Scanner sc = new Scanner(System.in);
    double balance, deposit, withdraw;
    int option;

    boolean n = true;

    void display() {
        while (n == true) {
            System.out.println("Total Balance: 1");
            System.out.println("Amount to be Deposit: 2");
            System.out.println("Amount to withdraw: 3");
            System.out.println("Exit: 4");
            System.out.println("Enter Your Option: ");
            option = sc.nextInt();
            switch (option) {
                case 1:
                    System.out.println("Your Balance is $" + balance);
                    break;
                case 2:
                    System.out.println("Deposit Amount: ");
                    deposit = sc.nextDouble();
                    balance += deposit;
                    System.out.println("Amount Deposited Successfully...");
                    break;
                case 3:
                    System.out.println("Amount to be Withdrawn: ");
                    withdraw = sc.nextDouble();
                    balance -= withdraw;
                    System.out.println("Amount Deposited Successfully...");
                    break;
                case 4:
                    System.out.println("Visit Us Again...Thank You");
                    n = false;
                    break;
                default:
                    break;
            }
        }
    }
    public static void main(String[] args) {
        Atm a = new Atm();
        a.display();
    }
}