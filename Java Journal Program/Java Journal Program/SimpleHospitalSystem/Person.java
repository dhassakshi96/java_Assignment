// Abstract parent class for Doctor and Patient (INHERITANCE).
// 'abstract' means you cannot create a plain Person object directly.
public abstract class Person {
    // Private fields (ENCAPSULATION): only accessible via getters below.
    private final int id; // 'final' means ID cannot be changed after creation
    private String name;
    private int age;
    private String phone;

    // Constructor: runs when a Doctor or Patient is created and validates inputs.
    public Person(int id, String name, int age, String phone) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("Age must be between 0 and 120.");
        }
        // \\d{10} checks that the phone string has exactly 10 digits
        if (phone == null || !phone.trim().matches("\\d{10}")) {
            throw new IllegalArgumentException("Phone must be 10 digits.");
        }
        this.id = id;
        this.name = name.trim();
        this.age = age;
        this.phone = phone.trim();
    }

    // Abstract method: every child class must say its own role (POLYMORPHISM).
    public abstract String getRole();

    // Read-only getters for the private fields
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getPhone() { return phone; }

    // Formats how a Person prints when passed to System.out.println()
    @Override
    public String toString() {
        return getRole() + " ID:" + id + " | " + name + " | Age:" + age + " | Ph:" + phone;
    }
}
