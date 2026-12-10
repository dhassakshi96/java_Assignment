import java.util.Scanner;

class Addition {
    Scanner sc = new Scanner(System.in);
    int a, b;
    int sum;

    void input() {
        System.out.println("Enter First Number: ");
        a = sc.nextInt();
        System.out.println("Enter Second Number: ");
        b = sc.nextInt();
        sum = a + b;
    }

    void display() {
        System.out.println("Addition: "+sum);
    }

    public static void main(String[] args) {
        Addition a = new Addition();
        a.input();
        a.display();
    }
}