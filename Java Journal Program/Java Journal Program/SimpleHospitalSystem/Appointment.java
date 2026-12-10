import java.time.LocalDate; // Built-in Java class for calendar dates (yyyy-MM-dd)

// Represents one booking linking a Doctor and a Patient (COMPOSITION).
public class Appointment {
    // 'static' = one shared counter for the whole class so every booking gets a unique ID
    private static int counter = 1000;

    private final String appointmentId; // e.g., APT1001 (never changes)
    private final Doctor doctor;
    private final Patient patient;
    private LocalDate date;             // Not final because reschedule() can update it
    private String slot;                // Not final because reschedule() can update it
    private String status;              // "BOOKED" or "CANCELLED"

    public Appointment(Doctor doctor, Patient patient, LocalDate date, String slot) {
        counter++;
        this.appointmentId = "APT" + counter; // Auto-generate unique ID
        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
        this.slot = slot;
        this.status = "BOOKED";               // New appointments always start as BOOKED
    }

    // Getters
    public String getAppointmentId() { return appointmentId; }
    public Doctor getDoctor() { return doctor; }
    public Patient getPatient() { return patient; }
    public LocalDate getDate() { return date; }
    public String getSlot() { return slot; }
    public String getStatus() { return status; }

    // Helper check so other classes can read: if (a.isBooked())
    public boolean isBooked() { return status.equals("BOOKED"); }

    // Updates the date and time slot (validation happens in Hospital first)
    public void reschedule(LocalDate newDate, String newSlot) {
        this.date = newDate;
        this.slot = newSlot;
    }

    // Marks the appointment cancelled instead of deleting it (keeps history)
    public void cancel() {
        this.status = "CANCELLED";
    }

    @Override
    public String toString() {
        return appointmentId + " | " + date + " | " + slot
                + " | Dr." + doctor.getName() + " (" + doctor.getSpecialization() + ")"
                + " | Patient:" + patient.getName() + " | " + status;
    }
}
