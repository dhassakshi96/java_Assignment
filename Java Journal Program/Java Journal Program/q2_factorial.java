import java.util.Scanner;

class fact {
    Scanner sc = new Scanner(System.in);

    int n, fact = 1;

    void input() {
        System.out.println("Enter Number for Factorial: ");
        n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
    }
    void display(){
        System.out.println("Factorial: "+fact);
    }
    public static void main(String[] args) {
        fact f = new fact();
        f.input();
        f.display();
    }
}
