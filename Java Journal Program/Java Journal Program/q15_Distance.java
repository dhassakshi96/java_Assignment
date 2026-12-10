class Distance {
    private int feet;
    private double inches;

    public Distance(int feet, double inches) {
        this.feet = feet;
        this.inches = inches;
    }

    public void getValue(int feet, double inches) {
        this.feet = feet;
        this.inches = inches;
    }

    public double convertCenti() {
        double totalInches = (feet * 12) + inches;
        return totalInches * 2.54;
    }

    public void showDistance() {
        System.out.println("Distance: " + feet + " feet " + inches + " inches");
    }

    public void display() {
        showDistance();
        System.out.println("Distance in Centimeters: " + convertCenti() + " cm\n");
    }
}

public class q15_Distance {
    public static void main(String[] args) {
        Distance d1 = new Distance(5, 8.0);
        Distance d2 = new Distance(10, 2.5);

        System.out.println("--- Object 1 ---");
        d1.display();

        System.out.println("--- Object 2 ---");
        d2.display();
    }
}