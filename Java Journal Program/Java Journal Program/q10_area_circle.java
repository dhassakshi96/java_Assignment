import java.util.Scanner;

class Circle {

    final double pi = 3.14;  // Constant variable
    double r, a;

    void cal_area() {
        a = pi * r * r;
    }

    void display() {
        System.out.println("Area of Circle: " + a);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Circle c = new Circle();

        System.out.print("Enter Radius: ");
        c.r = sc.nextDouble();

        c.cal_area();
        c.display();

        sc.close();
    }
}