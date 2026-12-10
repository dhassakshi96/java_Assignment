// Doctor inherits id, name, age, and phone from Person (INHERITANCE).
public class Doctor extends Person {
    private String specialization; // Field specific to doctors (e.g., Cardiology)

    public Doctor(int id, String name, int age, String phone, String specialization) {
        super(id, name, age, phone); // Call Person's constructor first to set & validate common fields
        if (specialization == null || specialization.trim().isEmpty()) {
            throw new IllegalArgumentException("Specialization cannot be empty.");
        }
        this.specialization = specialization.trim();
    }

    public String getSpecialization() { return specialization; }

    // Provides Doctor's version of getRole() (POLYMORPHISM)
    @Override
    public String getRole() { return "Doctor"; }

    // Adds specialization to the parent's toString() output
    @Override
    public String toString() {
        return super.toString() + " | Spec:" + specialization;
    }
}
