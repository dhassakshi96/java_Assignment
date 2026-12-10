import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private int rollNumber;
    private ArrayList<Double> marks;

    public Student(String name, int rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = new ArrayList<>();
    }

    public void addMark(double mark) {
        marks.add(mark);
    }

    public double calculateAverage() {
        if (marks.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (double mark : marks) {
            sum += mark;
        }
        return sum / marks.size();
    }

    public String getName() {
        return name;
    }

    public int getRollNumber() {
        return rollNumber;
    }
}
public class q21_Student_arrayList {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int numStudents = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        for (int i = 0; i < numStudents; i++) {
            System.out.print("Enter name of student " + (i + 1) + ": ");
            String name = scanner.nextLine();
            System.out.print("Enter roll number of student " + (i + 1) + ": ");
            int rollNumber = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            Student student = new Student(name, rollNumber);

            System.out.print("Enter number of marks for " + name + ": ");
            int numMarks = scanner.nextInt();
            for (int j = 0; j < numMarks; j++) {
                System.out.print("Enter mark " + (j + 1) + ": ");
                double mark = scanner.nextDouble();
                student.addMark(mark);
            }
            scanner.nextLine(); // Consume newline
            students.add(student);
        }

        System.out.println("\nStudent Averages:");
        for (Student student : students) {
            System.out.println("Name: " + student.getName() +
                               ", Roll Number: " + student.getRollNumber() +
                               ", Average Marks: " + student.calculateAverage());
        }

        scanner.close();
    }
}
