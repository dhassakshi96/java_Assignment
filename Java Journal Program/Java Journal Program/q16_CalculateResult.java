interface CalculateResult {
    double calculateTotal();

    double calculatePercentage();

    String calculateGrade();
}

class Student implements CalculateResult {
    String name;
    private double[] marks;

    public Student(String name, double[] marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public double calculateTotal() {
        double total = 0;
        for (double mark : marks) {
            total += mark;
        }
        return total;
    }

    @Override
    public double calculatePercentage() {
        return calculateTotal() / marks.length;
    }

    @Override
    public String calculateGrade() {
        double percentage = calculatePercentage();
        if (percentage >= 90) {
            return "A";
        } else if (percentage >= 80) {
            return "B";
        } else if (percentage >= 70) {
            return "C";
        } else {
            return "D";
        }
    }
}

public class q16_CalculateResult {
    public static void main(String[] args) {
        double[] marks = { 85, 92, 78, 90, 88 };
        Student student = new Student("John Doe", marks);

        System.out.println("Student Name: " + student.name);
        System.out.println("Total Marks: " + student.calculateTotal());
        System.out.println("Percentage: " + student.calculatePercentage() + "%");
        System.out.println("Grade: " + student.calculateGrade());
    }
}
