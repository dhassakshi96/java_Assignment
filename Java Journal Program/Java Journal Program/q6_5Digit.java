import java.util.Scanner;
class Digit {
    Scanner sc = new Scanner(System.in);
    int num;
    int first_digit , last_digit;
    void input(){
        System.out.println("Enter You 5 Digit Number: ");
        num = sc.nextInt();
    }
    void cal(){
        last_digit = num % 10;
        first_digit = num / 10000;
    }
    void display(){
        System.out.println("Your first Digit: "+first_digit);
        System.out.println("Your last Digit: "+last_digit);
    }
    public static void main(String[] args) {
        Digit d = new Digit();
        d.input();
        d.cal();
        d.display();
    }
}
