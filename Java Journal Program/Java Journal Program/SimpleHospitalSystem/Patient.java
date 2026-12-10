// Patient inherits id, name, age, and phone from Person (INHERITANCE).
public class Patient extends Person {
    private String problem; // Field specific to patients (their medical complaint)

    public Patient(int id, String name, int age, String phone, String problem) {
        super(id, name, age, phone); // Call Person's constructor first to set & validate common fields
        if (problem == null || problem.trim().isEmpty()) {
            throw new IllegalArgumentException("Problem cannot be empty.");
        }
        this.problem = problem.trim();
    }

    public String getProblem() { return problem; }

    // Provides Patient's version of getRole() (POLYMORPHISM)
    @Override
    public String getRole() { return "Patient"; }

    // Adds problem to the parent's toString() output
    @Override
    public String toString() {
        return super.toString() + " | Problem:" + problem;
    }
}
