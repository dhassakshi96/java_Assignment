class BankAccount {
    private double balance = 1000.0;
    public synchronized void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + ", New Balance: " + balance);
    }

    public synchronized void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrew: " + amount + ", New Balance: " + balance);
        } else {
            System.out.println("Insufficient funds for withdrawal of: " + amount);
        }
    }
}
public class q19_bank {
public static void main(String[] args) {
        BankAccount account = new BankAccount();

        Thread t1 = new Thread();
        account.deposit(500);
        account.withdraw(200);  

        Thread t2 = new Thread();
        account.withdraw(300);  
        account.deposit(400);

        t1.start();
        t2.start();
}  
}
