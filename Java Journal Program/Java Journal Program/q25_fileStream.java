import java.io.*;

class employee implements Serializable {
    private String name;
    private int id;
    private double salary;
    private String department;

    public employee(String name, int id, double salary, String department) {
        this.name = name;
        this.id = id;
        this.salary = salary;
        this.department = department;
    }

    @Override
    public String toString() {
        return "employee{name='" + name + "', id=" + id + ", salary=" + salary + ", department='" + department + "'}";
    }
}

public class q25_fileStream {
 private static final String FILE_NAME = "employees.dat";

    public static void main(String[] args) {
        // Create an array of employee objects
        employee[] employees = {
            new employee("John Doe", 1, 50000.0, "HR"),
            new employee("Jane Smith", 2, 60000.0, "Finance"),
            new employee("Alice Johnson", 3, 55000.0, "IT")
        };

        // Serialize the employee objects to a file
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(employees);
            System.out.println("Employee data has been serialized to " + FILE_NAME);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialize the employee objects from the file
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            employee[] deserializedEmployees = (employee[]) ois.readObject();
            System.out.println("Deserialized Employee Data:");
            for (employee emp : deserializedEmployees) {
                System.out.println(emp);
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }   
}
